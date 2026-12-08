<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html><head><title>Register - FundForward</title><link rel="stylesheet" href="css/style.css"></head><body>
<header><a class="brand" href="index.jsp">FundForward</a><nav><a href="index.jsp">Home</a><a href="login.jsp">Login</a></nav></header>
<main class="form-wrap"><h1>Create account</h1><p>Join the FundForward community.</p>
<c:if test="${not empty error}"><p class="error"><c:out value="${error}"/></p></c:if>
<form action="register" method="post"><label>Full name</label><input name="fullName" maxlength="100" required>
<label>Email</label><input type="email" name="email" maxlength="150" required>
<label>Password (minimum 8 characters)</label><input type="password" name="password" minlength="8" required>
<button class="button">Create Account</button></form></main></body></html>
