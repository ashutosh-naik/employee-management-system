package com.ashutosh.employee.controller;

import com.ashutosh.employee.dto.RegistrationForm;
import com.ashutosh.employee.entity.Employee;
import com.ashutosh.employee.service.EmployeeService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
public class EmployeeController {

    private static final String EMPLOYEE_NAME = "employeeName";

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    @GetMapping("/register")
    public String showRegister(Model model) {
        model.addAttribute("form", new RegistrationForm());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("form") RegistrationForm form,
                           BindingResult result,
                           RedirectAttributes redirectAttributes) {
        if (!result.hasErrors()
                && employeeService.isLoginIdTaken(form.getLoginId())) {
            result.rejectValue("loginId", "duplicate",
                    "This login ID is already taken");
        }
        if (result.hasErrors()) {
            return "register";
        }
        employeeService.registerEmployee(form.toEmployee(), form.getPassword());
        redirectAttributes.addFlashAttribute("message",
                "Registration successful. Please log in.");
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String showLogin() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String loginId,
                        @RequestParam String password,
                        HttpServletRequest request, Model model) {
        Optional<Employee> employee =
                employeeService.authenticate(loginId, password);
        if (employee.isEmpty()) {
            model.addAttribute("error", "Invalid login ID or password");
            return "login";
        }
        HttpSession session = request.getSession();
        request.changeSessionId(); // stops reuse of an old session ID
        session.setAttribute(EMPLOYEE_NAME, employee.get().getName());
        return "redirect:/welcome";
    }

    @GetMapping("/welcome")
    public String welcome(HttpSession session, Model model) {
        if (session.getAttribute(EMPLOYEE_NAME) == null) {
            return "redirect:/login";
        }
        model.addAttribute("employees", employeeService.getAllEmployees());
        return "welcome";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}