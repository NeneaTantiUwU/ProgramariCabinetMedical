<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ro">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Programări Cabinet Medical</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="/WEB-INF/jspf/header.jspf" %>
<main class="continut">
    <h1>Programează-te online la medic</h1>
    <p>Pacienții își rezervă online o consultație, iar medicii își gestionează programul.</p>
    <c:if test="${empty sessionScope.user}">
        <div class="actiuni">
            <a class="buton" href="${pageContext.request.contextPath}/signup">Creează cont</a>
            <a class="buton buton-secundar" href="${pageContext.request.contextPath}/login">Autentifică-te</a>
        </div>
    </c:if>
</main>
</body>
</html>
