<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Register | Employee Management System</title>
    <link rel="stylesheet" href="<c:url value='/resources/css/style.css'/>">
</head>
<body class="split">
<aside class="brand">
    <p class="brand-name">Employee <br>Management <br>System</p>
</aside>
<main class="panel">
    <div class="form-width">
        <h1>Employee registration</h1>
        <c:url var="registerUrl" value="/register"/>
        <form:form action="${registerUrl}" method="post" modelAttribute="form">
            <fieldset>
                <legend>Personal details</legend>
                <div class="field whole">
                    <label for="name">Name</label>
                    <form:input path="name" cssErrorClass="invalid" autocomplete="name"/>
                    <form:errors path="name" cssClass="error"/>
                </div>
                <div class="field">
                    <label for="dateOfBirth">Date of birth</label>
                    <form:input path="dateOfBirth" type="date" min="1900-01-01" max="9999-12-31" cssErrorClass="invalid"/>
                    <form:errors path="dateOfBirth" cssClass="error"/>
                </div>
                <div class="field">
                    <label for="gender">Gender</label>
                    <form:select path="gender" cssErrorClass="invalid">
                        <form:option value="" label="Select"/>
                        <form:option value="Male" label="Male"/>
                        <form:option value="Female" label="Female"/>
                        <form:option value="Other" label="Other"/>
                    </form:select>
                    <form:errors path="gender" cssClass="error"/>
                </div>
            </fieldset>

            <fieldset>
                <legend>Address</legend>
                <div class="field whole">
                    <label for="address">Address</label>
                    <form:input path="address" cssErrorClass="invalid"/>
                    <form:errors path="address" cssClass="error"/>
                </div>
                <div class="field">
                    <label for="city">City</label>
                    <form:input path="city" cssErrorClass="invalid"/>
                    <form:errors path="city" cssClass="error"/>
                </div>
                <div class="field">
                    <label for="state">State</label>
                    <form:input path="state" cssErrorClass="invalid"/>
                    <form:errors path="state" cssClass="error"/>
                </div>
            </fieldset>

            <fieldset>
                <legend>Login details</legend>
                <div class="field">
                    <label for="loginId">Login ID</label>
                    <form:input path="loginId" cssErrorClass="invalid" autocomplete="username"/>
                    <span class="hint">Email or any username, 3-100 characters, no spaces</span>
                    <form:errors path="loginId" cssClass="error"/>
                </div>
                <div class="field">
                    <label for="password">Password</label>
                    <form:password path="password" cssErrorClass="invalid" autocomplete="new-password"/>
                    <span class="hint">8-64 characters, no spaces</span>
                    <form:errors path="password" cssClass="error"/>
                </div>
            </fieldset>

            <button type="submit">Register</button>
        </form:form>
        <p class="switch">Already registered? <a href="<c:url value='/login'/>">Log in</a></p>
    </div>
</main>
</body>
</html>
