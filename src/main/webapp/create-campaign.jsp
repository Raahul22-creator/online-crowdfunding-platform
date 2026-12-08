<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html><head><title>Create Campaign - FundForward</title><link rel="stylesheet" href="css/style.css"></head><body>
<header><a class="brand" href="index.jsp">FundForward</a><nav><a href="campaigns">Campaigns</a><a href="index.jsp">Home</a></nav></header>
<main class="form-wrap"><h1>Start a campaign</h1><p>Your campaign will be reviewed by an administrator before appearing publicly.</p>
<c:if test="${empty sessionScope.user}"><p class="error">Please <a href="login.jsp">login</a> first.</p></c:if>
<c:if test="${not empty error}"><p class="error"><c:out value="${error}"/></p></c:if>
<form action="create-campaign" method="post"><label>Campaign title</label><input name="title" maxlength="150" required>
<label>Target amount (₹)</label><input type="number" name="targetAmount" min="0.01" step="0.01" required>
<label>Description</label><textarea name="description" rows="6" required></textarea>
<button class="button">Submit for Review</button></form></main></body></html>
