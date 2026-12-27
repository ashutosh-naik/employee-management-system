package com.ashutosh.employee.dto;

import com.ashutosh.employee.entity.Employee;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class RegistrationForm {

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name is too long")
    private String name;

    @NotNull(message = "Date of birth is required")
    @Past(message = "Date of birth must be in the past")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dateOfBirth;

    @NotNull(message = "Select a gender")
    @Pattern(regexp = "Male|Female|Other", message = "Select a valid gender")
    private String gender;

    @NotBlank(message = "Address is required")
    @Size(max = 500, message = "Address is too long")
    private String address;

    @NotBlank(message = "City is required")
    @Size(max = 100, message = "City is too long")
    private String city;

    @NotBlank(message = "State is required")
    @Size(max = 100, message = "State is too long")
    private String state;

    @NotNull(message = "Login ID is required")
    @Pattern(regexp = "[A-Za-z0-9._]{4,30}",
            message = "Use 4-30 letters, numbers, dots or underscores")
    private String loginId;

    @NotNull(message = "Password is required")
    @Pattern(regexp = "[\\x21-\\x7E]{8,64}",
            message = "Use 8-64 letters, numbers or symbols, without spaces")
    private String password;

    public Employee toEmployee() {
        Employee employee = new Employee();
        employee.setName(name.trim());
        employee.setDateOfBirth(dateOfBirth);
        employee.setGender(gender);
        employee.setAddress(address.trim());
        employee.setCity(city.trim());
        employee.setState(state.trim());
        employee.setLoginId(loginId);
        return employee;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getLoginId() {
        return loginId;
    }

    public void setLoginId(String loginId) {
        this.loginId = loginId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}