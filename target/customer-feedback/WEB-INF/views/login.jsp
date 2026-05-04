<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login - Customer Feedback</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
<div class="page-center">
    <div class="box">
        <h2>Login</h2>

        <c:if test="${not empty error}">
            <p class="message error">${error}</p>
        </c:if>
        <c:if test="${not empty success}">
            <p class="message success">${success}</p>
        </c:if>

        <form action="<c:url value='/login'/>" method="post">
            <input type="text" name="username" placeholder="Username" required>
            <input type="password" name="password" placeholder="Password" required>
            <button type="submit">Log In</button>
        </form>

        <p class="small-text">Don't have an account? <a href="<c:url value='/register'/>">Sign Up</a></p>
        <p class="hint">Admin: admin / admin123<br>User: user / user123</p>
    </div>
</div>
</body>
</html>
