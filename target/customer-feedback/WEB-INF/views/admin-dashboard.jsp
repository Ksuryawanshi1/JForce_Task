<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
<div class="top-bar">
    <strong>Admin Feedback Dashboard</strong>
    <a href="<c:url value='/logout'/>">Log Out</a>
</div>

<div class="page-center">
    <div class="box dashboard">
        <h2>Admin Feedback Dashboard</h2>

        <c:choose>
            <c:when test="${empty feedbacks}">
                <p class="empty">No feedback submitted yet.</p>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                    <tr>
                        <th>No.</th>
                        <th>User</th>
                        <th>Feedback</th>
                        <th>Date</th>
                        <th>Actions</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach items="${feedbacks}" var="feedback" varStatus="status">
                        <tr>
                            <td>${status.count}</td>
                            <td>${feedback.user.username}</td>
                            <td>${feedback.message}</td>
                            <td>${feedback.createdDate}</td>
                            <td class="actions">
                                <a class="button-link" href="<c:url value='/admin/feedback/${feedback.id}?serial=${status.count}'/>">View</a>
                                <a class="button-link" href="<c:url value='/admin/feedback/${feedback.id}/edit'/>">Edit</a>
                                <form action="<c:url value='/admin/feedback/${feedback.id}/delete'/>" method="post">
                                    <button type="submit" onclick="return confirm('Delete this feedback?')">Delete</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>
    </div>
</div>
</body>
</html>
