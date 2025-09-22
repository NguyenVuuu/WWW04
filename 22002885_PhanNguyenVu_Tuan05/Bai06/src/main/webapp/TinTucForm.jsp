<%--
  Created by IntelliJ IDEA.
  User: MY HP
  Date: 22/09/2025
  Time: 7:45 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Tin Tuc Form</title>
    <script src="https://cdn.jsdelivr.net/npm/@tailwindcss/browser@4"></script>

</head>
<body class="bg-gray-100 min-h-screen">
<div class="container mx-auto p-6">
    <h1 class="text-2xl font-bold text-green-600 mb-6">Thêm tin tức mới</h1>

    <form action="${pageContext.request.contextPath}/tin-form" method="post"
          class="bg-white p-6 rounded shadow-md space-y-4">
        <div>
            <input type="hidden" name="matt"
                   class="w-full border rounded p-2 focus:ring focus:ring-blue-200"/>
        </div>

        <div>
            <label class="block font-semibold">Tiêu đề:</label>
            <input type="text" name="tieude" required
                   class="w-full border rounded p-2 focus:ring focus:ring-blue-200"/>
        </div>

        <div>
            <label class="block font-semibold">Nội dung (tối đa 255 ký tự):</label>
            <textarea name="noidungtt" maxlength="255" required
                      class="w-full border rounded p-2 focus:ring focus:ring-blue-200"></textarea>
        </div>

        <div>
            <label class="block font-semibold">Liên kết:</label>
            <input type="url" name="lienket" required
                   class="w-full border rounded p-2 focus:ring focus:ring-blue-200"/>
        </div>

        <div>
            <label class="block font-semibold">Danh mục:</label>
            <select name="madm"
                    class="w-full border rounded p-2 focus:ring focus:ring-blue-200">
                <c:forEach var="dm" items="${danhmucList}">
                    <option value="${dm[0]}">${dm[1]}</option>
                </c:forEach>
            </select>
        </div>

        <div class="flex space-x-4">
            <button type="submit"
                    class="px-4 py-2 bg-blue-500 text-white rounded hover:bg-blue-600">
                Thêm
            </button>

            <a href="${pageContext.request.contextPath}/danh-sach"
               class="px-4 py-2 bg-gray-400 text-white rounded hover:bg-gray-500">
                Quay lại
            </a>
        </div>
    </form>
</div>
</body>
</html>
