<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html><head><title>Campaigns - FundForward</title><link rel="stylesheet" href="css/style.css"></head><body>
<header><a class="brand" href="index.jsp">FundForward</a><nav><a href="index.jsp">Home</a><a href="create-campaign.jsp">Start Campaign</a></nav></header>
<main class="container"><h1>Explore campaigns</h1><c:if test="${param.contributed eq '1'}"><p class="success">Your demo contribution was recorded.</p></c:if>
<div class="grid"><c:forEach var="c" items="${campaigns}"><article class="card"><span class="tag">APPROVED</span>
<h2><c:out value="${c.title}"/></h2><p><c:out value="${c.description}"/></p><small>Created by <c:out value="${c.creatorName}"/></small>
<p><strong>₹<c:out value="${c.raisedAmount}"/></strong> raised of ₹<c:out value="${c.targetAmount}"/></p>
<div class="bar"><span style="width:${c.progress}%"></span></div><small>${c.progress}% funded</small>
<c:if test="${not empty sessionScope.user}"><form action="contribute" method="post" class="contribute">
<input type="hidden" name="campaignId" value="${c.id}"><label>Demo contribution (₹)</label>
<input type="number" name="amount" min="0.01" step="0.01" required><button class="button">Contribute</button></form></c:if>
</article></c:forEach></div>
<c:if test="${empty campaigns}"><p>No approved campaigns yet. Check back soon.</p></c:if></main></body></html>
