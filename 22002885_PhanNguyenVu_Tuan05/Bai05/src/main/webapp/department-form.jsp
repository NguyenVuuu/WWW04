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
    <title>dept form</title>
</head>
<body>
<div class="container">
    <img src="${pageContext.request.contextPath}/images/banner.jpg" height="200px" width="100%">

    <form action="${pageContext.request.contextPath}/departments" method="post">
        <input type="hidden" name="id" value="${department.id}"/>
        Name: <input type="text" name="name" value="${department.name}"/><br/>

        <br/>
        <input type="submit" value="Save"/>
    </form>
</div>


</body>
</html>
