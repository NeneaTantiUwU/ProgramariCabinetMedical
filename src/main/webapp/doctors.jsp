<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ro">
  <head>
    <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Medici - Programări Cabinet Medical</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
  </head>
  <body>
        <%@ include file="/WEB-INF/jspf/header.jspf" %>
        <main class="continut">
            <h1>Medici</h1>
            <c:choose>
                <c:when test="${empty doctors}">
                    <p>Nu am găsit medici.</p>
                </c:when>
                <c:otherwise>
                    <ul>
                        <c:forEach var="doctor" items="${doctors}">
                            <li>
                                <strong><c:out value="${doctor.firstName} ${doctor.lastName}"/></strong>,
                                <c:out value="${doctor.specializationName}"/>
                            </li>
                        </c:forEach>
                    </ul>
                </c:otherwise>
            </c:choose>
        </main>
  </body>
</html>
