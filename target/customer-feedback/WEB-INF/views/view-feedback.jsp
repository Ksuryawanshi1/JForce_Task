<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>View Feedback</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
<div class="top-bar">
    <strong>View Feedback</strong>
    <a href="<c:url value='/admin/dashboard'/>">Back</a>
</div>

<div class="page-center">
    <div class="box wide">
        <h2>Feedback Details</h2>
        <c:if test="${not empty serial}">
            <p><strong>No.:</strong> ${serial}</p>
        </c:if>
        <p><strong>User:</strong> ${feedback.user.username}</p>
        <p><strong>Date:</strong> ${feedback.createdDate}</p>
        <p><strong>Feedback:</strong></p>
        <p class="feedback-text">${feedback.message}</p>
    </div>
</div>
</body>
</html>
