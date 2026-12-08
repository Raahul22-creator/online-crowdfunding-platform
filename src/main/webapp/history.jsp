<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html><head><title>My Contributions - FundForward</title><link rel="stylesheet" href="css/style.css"></head><body>
<header><a class="brand" href="index.jsp">FundForward</a><nav><a href="campaigns">Campaigns</a><a href="index.jsp">Home</a></nav></header>
<main class="container"><h1>My contribution history</h1>
<table><tr><th>Campaign</th><th>Amount</th><th>Date</th></tr>
<c:forEach var="r" items="${rows}"><tr><td><c:out value="${r.title}"/></td><td>₹<c:out value="${r.amount}"/></td><td><c:out value="${r.date}"/></td></tr></c:forEach></table>
<c:if test="${empty rows}"><p>You have not made any demo contributions yet.</p></c:if></main></body></html>
