<%--
  Created by IntelliJ IDEA.
  User: Truong
  Date: 8/17/2025
  Time: 9:48 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Update Book</title>
</head>
<body>
<form action="/update?id=${book.id}" method="post">
    <lable for="title"/>Title: <br>
    <input type="text" name="title" id="title" value="${book.title}" required/><br>

    <lable for="author"/>Author: <br>
    <input type="text" name="author" id="author" value="${book.author}" required/><br>

    <lable for="price"/>Price: <br>
    <input type="number" name="price" id="price" min="0" value="${book.price}" required/><br>

    <input type="submit" value="Cập Nhật Sách">
</form>
</body>
</html>
