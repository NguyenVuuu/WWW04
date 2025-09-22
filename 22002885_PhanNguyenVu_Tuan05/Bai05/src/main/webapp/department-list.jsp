<%--
  Created by IntelliJ IDEA.
  User: MY HP
  Date: 22/09/2025
  Time: 4:14 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
    <title>dept-list</title>
</head>
<body>
<div class="container">
    <img src="${pageContext.request.contextPath}/images/banner.jpg" height="200px"
         width="100%">
    <h2>Dept List</h2>
    <a href="${pageContext.request.contextPath}/departments?action=new">Add Dept</a>
    <br/>
    <form action="${pageContext.request.contextPath}/departments" method="get">
        <input type="hidden" name="action" value="search"/>
        <input type="text" name="keywords" placeholder="Search..."/>
        <input type="submit" value="save"/>
        <a href="${pageContext.request.contextPath}/departments" class="btn btn-secondary">reset</a>

    </form>
    <table class="table table-primary">
        <tr>
            <th>Dept ID</th>
            <th>Name Dept</th>
            <th>Action</th>
        </tr>

        <c:forEach var="dept" items="${departments}">
            <tr>
                <td>${dept.id}</td>
                <td>${dept.name}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/departments?action=edit&id=${dept.id}">Edit</a> |
                    <a href="${pageContext.request.contextPath}/departments?action=delete&id=${dept.id}">Delete</a> |
                    <a href="${pageContext.request.contextPath}/departments?action=viewByDeptId&id=${dept.id}">Employees</a>
                </td>

            </tr>
        </c:forEach>
    </table>
</div>


</body>
</html>
