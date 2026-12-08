<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html><head><title>Admin - FundForward</title><link rel="stylesheet" href="css/style.css"></head><body>
<header><a class="brand" href="index.jsp">FundForward</a><nav><a href="campaigns">Public Campaigns</a><a href="index.jsp">Home</a></nav></header>
<main class="container"><h1>Campaign review</h1><p>Approve or reject pending campaign submissions.</p>
<div class="grid"><c:forEach var="c" items="${campaigns}"><article class="card"><span class="tag"><c:out value="${c.status}"/></span>
<h2><c:out value="${c.title}"/></h2><p><c:out value="${c.description}"/></p>
<p>Creator: <c:out value="${c.creatorName}"/></p><p>Target: ₹<c:out value="${c.targetAmount}"/></p>
<c:if test="${c.status eq 'PENDING'}"><form action="admin" method="post" class="actions">
<input type="hidden" name="campaignId" value="${c.id}"><button name="status" value="APPROVED" class="button">Approve</button>
<button name="status" value="REJECTED" class="button danger">Reject</button></form></c:if></article></c:forEach></div>
<c:if test="${empty campaigns}"><p>No campaigns submitted.</p></c:if></main></body></html>
