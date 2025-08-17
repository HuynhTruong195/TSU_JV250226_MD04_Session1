<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Book List</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
<div class="container">
    <h2>📚 Danh sách sách</h2>


    <c:if test="${empty books}">
        <p class="empty">Không có dữ liệu</p>
    </c:if>

    <table class="book-table">
        <thead>
        <tr>
            <th>#</th>
            <th>ID</th>
            <th>Tiêu đề</th>
            <th>Tác giả</th>
            <th>Giá</th>
            <th>Thao tác</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="b" items="${books}" varStatus="loop">
            <tr>
                <td>${loop.index+1}</td>
                <td>${b.id}</td>
                <td>${b.title}</td>
                <td>${b.author}</td>
                <td>${b.price}</td>
                <td>
                    <a href="/initUpdate?id=${b.id}" class="btn btn-update">Sửa</a>
                    <a href="/delete?id=${b.id}" class="btn btn-delete">Xoá</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
    <!-- Thanh công cụ -->
    <div class="toolbar">
        <form action="/searchByName" method="get" class="search-form">
            <input type="text" name="name" placeholder="🔍 Tìm theo tên sách..." value="${name}">
            <button type="submit" class="btn btn-search">Tìm kiếm</button>
        </form>
        <a href="/initCreate" class="btn btn-create">➕ Thêm sách</a>
    </div>

</div>
</body>
</html>
