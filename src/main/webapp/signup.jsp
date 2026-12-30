<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="ro">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Cont nou - Programări Cabinet Medical</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="/WEB-INF/jspf/header.jspf" %>
<main class="continut continut-ingust">
    <h1>Creează cont</h1>

    <c:if test="${not empty error}">
        <p class="eroare" role="alert"><c:out value="${error}"/></p>
    </c:if>

    <form class="formular" method="post" action="${pageContext.request.contextPath}/signup">
        <div class="camp">
            <label for="firstName">Prenume</label>
            <input type="text" id="firstName" name="firstName" autocomplete="given-name" maxlength="255" required
                   value="${fn:escapeXml(param.firstName)}">
        </div>
        <div class="camp">
            <label for="lastName">Nume</label>
            <input type="text" id="lastName" name="lastName" autocomplete="family-name" maxlength="255" required
                   value="${fn:escapeXml(param.lastName)}">
        </div>
        <div class="camp">
            <label for="email">Email</label>
            <input type="email" id="email" name="email" autocomplete="email" maxlength="255" required
                   value="${fn:escapeXml(param.email)}">
        </div>
        <div class="camp">
            <label for="password">Parolă</label>
            <input type="password" id="password" name="password" autocomplete="new-password" minlength="8" required
                   aria-describedby="password-ajutor">
            <small id="password-ajutor">Minimum 8 caractere</small>
        </div>
        <div class="bifa">
            <input type="checkbox" id="isDoctor" name="isDoctor" ${not empty param.isDoctor ? 'checked' : ''}>
            <label for="isDoctor">Sunt medic</label>
        </div>
        <div class="camp doar-medic">
            <label for="specializationId">Specializare</label>
            <select id="specializationId" name="specializationId">
                <option value="" disabled selected hidden>Alege o specializare</option>
                <c:forEach var="specialization" items="${specializations}">
                    <option value="${specialization.id}" ${param.specializationId eq specialization.id.toString() ? 'selected' : ''}><c:out value="${specialization.name}"/></option>
                </c:forEach>
            </select>
        </div>
        <button class="buton" type="submit">Creează cont</button>
    </form>

    <p>Ai deja cont? <a href="${pageContext.request.contextPath}/login">Autentifică-te</a></p>
</main>
</body>
</html>
