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
    <title>emp form</title>
</head>
<body>
<div class="container">
    <img src="${pageContext.request.contextPath}/images/banner.jpg" height="200px" width="100%">

    <form action="${pageContext.request.contextPath}/employees" method="post">
        <input type="hidden" name="id" value="${employees.id}"/>
        Name: <input type="text" name="name" value="${employees.name}"/><br/>
        Salary: <input type="text" name="salary" value="${employees.salary}"/><br/>
        Department:
        <select name="departmentId">
            <c:forEach var="dep" items="${departments}">
                <option value="${dep.id}">
                    <c:if test="${employee.departmentId == dep.id}">selected</c:if> ${dep.name}
                </option>
            </c:forEach>
        </select>

        <br/>
        <input type="submit" value="Save"/>
    </form>
</div>


</body>
</html>
