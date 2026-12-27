<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Log in | Employee Management System</title>
    <link rel="stylesheet" href="<c:url value='/resources/css/style.css'/>">
</head>
<body class="split">
<aside class="brand">
    <p class="brand-name">Employee <br>Management <br>System</p>
</aside>
<main class="panel">
    <div class="narrow">
        <h1>Log in</h1>
        <c:if test="${not empty message}">
            <p class="notice success" role="status"><c:out value="${message}"/></p>
        </c:if>
        <c:if test="${not empty error}">
            <p class="notice failure" role="alert"><c:out value="${error}"/></p>
        </c:if>
        <form action="<c:url value='/login'/>" method="post">
            <div class="field">
                <label for="loginId">Login ID</label>
                <input id="loginId" name="loginId" value="<c:out value='${param.loginId}'/>"
                       autocomplete="username" required autofocus>
            </div>
            <div class="field">
                <label for="password">Password</label>
                <input id="password" name="password" type="password"
                       autocomplete="current-password" required>
            </div>
            <button type="submit" class="full">Log in</button>
        </form>
        <p class="switch">New employee? <a href="<c:url value='/register'/>">Create an account</a></p>
    </div>
</main>
</body>
</html>
