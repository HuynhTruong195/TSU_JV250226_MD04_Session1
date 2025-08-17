<%--
  Created by IntelliJ IDEA.
  User: Truong
  Date: 8/17/2025
  Time: 9:24 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Create Book</title>
</head>
<body>
<form action="/create" method="post">
    <lable for="title"/>Title: <br>
    <input type="text" name="title" id="title" required/><br>

    <lable for="author"/>Author: <br>
    <input type="text" name="author" id="author" required/><br>

    <lable for="price"/>Price: <br>
    <input type="number" name="price" id="price" min="0" required/><br>

    <input type="submit" value="Thêm Sách">
</form>
</body>
</html>
