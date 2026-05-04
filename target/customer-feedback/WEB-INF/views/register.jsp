<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Register - Customer Feedback</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
<div class="page-center">
    <div class="box">
        <h2>Register</h2>

        <c:if test="${not empty error}">
            <p class="message error">${error}</p>
        </c:if>

        <form action="<c:url value='/register'/>" method="post">
            <input type="text" name="username" placeholder="Username" required>
            <input type="email" name="email" placeholder="Email" required>
            <input type="password" name="password" placeholder="Password" required>
            <input type="password" name="confirmPassword" placeholder="Confirm Password" required>
            <button type="submit">Sign Up</button>
        </form>

        <p class="small-text">Already have an account? <a href="<c:url value='/login'/>">Log In</a></p>
    </div>
</div>
</body>
</html>
