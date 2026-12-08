<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html><head><title>Login - FundForward</title><link rel="stylesheet" href="css/style.css"></head><body>
<header><a class="brand" href="index.jsp">FundForward</a><nav><a href="index.jsp">Home</a><a href="register.jsp">Register</a></nav></header>
<main class="form-wrap"><h1>Welcome back</h1><p>Login to continue.</p>
<c:if test="${param.registered eq '1'}"><p class="success">Account created. You can now login.</p></c:if>
<c:if test="${not empty error}"><p class="error"><c:out value="${error}"/></p></c:if>
<form action="login" method="post"><label>Email</label><input type="email" name="email" required>
<label>Password</label><input type="password" name="password" required><button class="button">Login</button></form></main></body></html>
