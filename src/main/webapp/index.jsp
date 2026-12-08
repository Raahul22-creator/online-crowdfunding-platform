<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html><head><title>FundForward</title><link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"></head>
<body><header><a class="brand" href="index.jsp">FundForward</a><nav>
<a href="campaigns">Campaigns</a>
<c:choose><c:when test="${not empty sessionScope.user}">
<a href="create-campaign.jsp">Start a Campaign</a><a href="history">My Contributions</a>
<c:if test="${sessionScope.user.admin}"><a href="admin">Admin</a></c:if>
<form class="inline" action="logout" method="post"><button>Logout</button></form>
</c:when><c:otherwise><a href="login.jsp">Login</a><a href="register.jsp">Register</a></c:otherwise></c:choose>
</nav></header>
<main class="hero"><p class="eyebrow">IDEAS INTO IMPACT</p><h1>Small contributions.<br>Meaningful change.</h1>
<p>Discover community projects, support ideas and create campaigns that matter.</p>
<a class="button" href="campaigns">Explore Campaigns</a>
<c:if test="${empty sessionScope.user}"><a class="button secondary" href="register.jsp">Join FundForward</a></c:if>
</main><footer>FundForward · Academic project demonstration</footer></body></html>
