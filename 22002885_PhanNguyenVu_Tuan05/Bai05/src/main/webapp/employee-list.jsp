<%--
  Created by IntelliJ IDEA.
  User: MY HP
  Date: 22/09/2025
  Time: 11:11 SA
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
    <title>emp list</title>
</head>
<body>
<div class="container">
    <img src="${pageContext.request.contextPath}/images/banner.jpg" height="200px"
         width="100%">
    <h2>Employees List</h2>
    <a href="${pageContext.request.contextPath}/employees?action=new">Add Employee</a>
    <br/>
    <table class="table table-primary">
        <tr>
            <th>ID</th>
            <th>Name Employee</th>
            <th>Salary</th>
            <th>Dept</th>
            <th>Action</th>
        </tr>

        <c:forEach var="emp" items="${employees}">
            <tr>
                <td>${emp.id}</td>
                <td>${emp.name}</td>
                <td>${emp.salary}</td>
                <td>${emp.departmentId}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/employees?action=edit&id=${emp.id}">Edit</a> |
                    <a href="${pageContext.request.contextPath}/employees?action=delete&id=${emp.id}">Delete</a>
                </td>

            </tr>
        </c:forEach>
    </table>
    <a href="${pageContext.request.contextPath}/departments"> Department</a>
</div>

</body>
</html>
