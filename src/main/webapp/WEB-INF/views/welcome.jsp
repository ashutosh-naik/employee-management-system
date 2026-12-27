<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Welcome | Employee Management System</title>
    <link rel="stylesheet" href="<c:url value='/resources/css/style.css'/>">
</head>
<body>
<header class="topbar">
    <span class="topbar-name">Employee Management System</span>
    <form action="<c:url value='/logout'/>" method="post">
        <button type="submit" class="quiet">Log out</button>
    </form>
</header>
<main class="page">
    <h1 class="greeting">Hello, <c:out value="${sessionScope.employeeName}"/>!</h1>
    <div class="list-head">
        <h2>Registered employees</h2>
        <span class="count">${employees.size()} total</span>
    </div>
    <div class="table-wrap">
        <table>
            <thead>
            <tr>
                <th>ID</th><th>Name</th><th>Login ID</th><th>Date of birth</th>
                <th>Gender</th><th>Address</th><th>City</th><th>State</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="employee" items="${employees}">
                <tr>
                    <td class="muted">${employee.id}</td>
                    <td class="strong"><c:out value="${employee.name}"/></td>
                    <td><c:out value="${employee.loginId}"/></td>
                    <td class="nowrap">${employee.dateOfBirth}</td>
                    <td><c:out value="${employee.gender}"/></td>
                    <td><c:out value="${employee.address}"/></td>
                    <td><c:out value="${employee.city}"/></td>
                    <td><c:out value="${employee.state}"/></td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</main>
</body>
</html>
