<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Feedback</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
<div class="top-bar">
    <strong>Customer Feedback</strong>
    <span>Welcome, ${user.username}</span>
    <a href="<c:url value='/logout'/>">Log Out</a>
</div>

<div class="page-center">
    <div class="box wide">
        <h2>Feedback</h2>

        <div class="tabs">
            <a class="tab-link ${mode != 'edit' ? 'active' : ''}" href="<c:url value='/feedback?mode=add'/>">Add Feedback</a>
            <a class="tab-link ${mode == 'edit' ? 'active' : ''}" href="<c:url value='/feedback?mode=edit'/>">Edit Feedback</a>
        </div>

        <c:if test="${param.success != null}">
            <p class="message success">Feedback saved successfully.</p>
        </c:if>
        <c:if test="${not empty error}">
            <p class="message error">${error}</p>
        </c:if>

        <c:choose>
            <c:when test="${mode == 'edit'}">
                <c:choose>
                    <c:when test="${empty feedbacks}">
                        <p class="empty">No feedback available to edit.</p>
                    </c:when>
                    <c:otherwise>
                        <form action="<c:url value='/feedback'/>" method="get">
                            <input type="hidden" name="mode" value="edit">
                            <label for="feedbackId">Select Feedback:</label>
                            <select id="feedbackId" name="feedbackId" onchange="this.form.submit()" required>
                                <option value="">Choose feedback</option>
                                <c:forEach items="${feedbacks}" var="feedback" varStatus="status">
                                    <option value="${feedback.id}" ${selectedFeedback.id == feedback.id ? 'selected' : ''}>
                                        ${status.count}
                                    </option>
                                </c:forEach>
                            </select>
                        </form>

                        <c:if test="${not empty selectedFeedback}">
                            <form action="<c:url value='/feedback/edit'/>" method="post">
                                <input type="hidden" name="feedbackId" value="${selectedFeedback.id}">
                                <label for="message">Edit Feedback:</label>
                                <textarea id="message" name="message" required>${selectedFeedback.message}</textarea>
                                <button type="submit">Update</button>
                            </form>
                        </c:if>
                    </c:otherwise>
                </c:choose>
            </c:when>
            <c:otherwise>
                <form action="<c:url value='/feedback/add'/>" method="post">
                    <label for="message">Your Feedback:</label>
                    <textarea id="message" name="message" placeholder="Write your feedback here..." required></textarea>
                    <button type="submit">Submit</button>
                </form>
            </c:otherwise>
        </c:choose>

        <c:if test="${not empty feedbacks}">
            <h3>Your Feedback List</h3>
            <table>
                <thead>
                <tr>
                    <th>No.</th>
                    <th>Feedback</th>
                    <th>Date</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach items="${feedbacks}" var="feedback" varStatus="status">
                    <tr>
                        <td>${status.count}</td>
                        <td>${feedback.message}</td>
                        <td>${feedback.createdDate}</td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:if>

    </div>
</div>
</body>
</html>
