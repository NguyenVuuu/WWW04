<%--
  Created by IntelliJ IDEA.
  User: MY HP
  Date: 22/09/2025
  Time: 7:44 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>danh sach tin tuc</title>
    <script src="https://cdn.jsdelivr.net/npm/@tailwindcss/browser@4"></script>
</head>
<body class="bg-gray-100 min-h-screen">
<div class="container mx-auto p-6">
    <h1 class="text-2xl font-bold text-blue-600 mb-6">Danh sách tin tức</h1>

    <div class="mb-4">
        <a href="${pageContext.request.contextPath}/tin-form"
           class="px-4 py-2 bg-green-500 text-white rounded hover:bg-green-600">
            Thêm tin tức
        </a>
    </div>

    <table class="min-w-full bg-white border border-gray-300 rounded-lg shadow">
        <thead class="bg-blue-500 text-white">
        <tr>
            <th class="px-4 py-2 border">Mã TT</th>
            <th class="px-4 py-2 border">Tiêu đề</th>
            <th class="px-4 py-2 border">Nội dung</th>
            <th class="px-4 py-2 border">Liên kết</th>
            <th class="px-4 py-2 border">Danh mục</th>
            <th class="px-4 py-2 border">Thao tác</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="tin" items="${tinList}">
            <tr class="hover:bg-gray-100">
                <td class="px-4 py-2 border">${tin.matt}</td>
                <td class="px-4 py-2 border">${tin.tieude}</td>
                <td class="px-4 py-2 border">${tin.noidungtt}</td>
                <td class="px-4 py-2 border">
                    <a href="${tin.lienket}" target="_blank" class="text-blue-500 underline">Xem</a>
                </td>
                <td class="px-4 py-2 border">${tin.madm}</td>
                <td class="px-4 py-2 border text-center ">
                    <a href="${pageContext.request.contextPath}/quan-ly?matt=${tin.matt}"
                       class="px-3 py-1 bg-yellow-500 text-white rounded hover:bg-yellow-600">
                        Quản lý
                    </a>

                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>
