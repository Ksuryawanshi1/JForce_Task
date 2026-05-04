<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Feedback</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
<div class="top-bar">
    <strong>Edit Feedback</strong>
    <a href="<c:url value='/admin/dashboard'/>">Back</a>
</div>

<div class="page-center">
    <div class="box wide">
        <h2>Edit Feedback</h2>

        <c:if test="${not empty error}">
            <p class="message error">${error}</p>
        </c:if>

        <form action="<c:url value='/admin/feedback/${feedback.id}/edit'/>" method="post">
            <label>User</label>
            <input type="text" value="${feedback.user.username}" readonly>

            <label for="message">Feedback</label>
            <textarea id="message" name="message" required>${feedback.message}</textarea>

            <button type="submit">Update</button>
        </form>
    </div>
</div>
</body>
</html>
