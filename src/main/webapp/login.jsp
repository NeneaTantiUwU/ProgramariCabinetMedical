<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="ro">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Autentificare - Programări Cabinet Medical</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="/WEB-INF/jspf/header.jspf" %>
<main class="continut continut-ingust">
    <h1>Autentificare</h1>

    <c:if test="${not empty error}">
        <p class="eroare" role="alert"><c:out value="${error}"/></p>
    </c:if>

    <form class="formular" method="post" action="${pageContext.request.contextPath}/login">
        <div class="camp">
            <label for="email">Email</label>
            <input type="email" id="email" name="email" autocomplete="username" required
                   value="${fn:escapeXml(param.email)}">
        </div>
        <div class="camp">
            <label for="password">Parolă</label>
            <input type="password" id="password" name="password" autocomplete="current-password" required>
        </div>
        <button class="buton" type="submit">Autentifică-te</button>
    </form>

    <p>Nu ai cont? <a href="${pageContext.request.contextPath}/signup">Creează unul</a></p>
</main>
</body>
</html>
