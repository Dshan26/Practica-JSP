<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Resultado - Sistema de Autenticación</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
    <main>
        <section class="resultado-container">
            <% if (request.getAttribute("mensaje") != null) { %>
                <div class="mensaje-exito">
                    <h1>Autenticación Exitosa</h1>
                    <p><%= request.getAttribute("mensaje") %></p>
                </div>
            <% } %>

            <% if (request.getAttribute("error") != null) { %>
                <div class="mensaje-error">
                    <h1>Error de Autenticación</h1>
                    <p><%= request.getAttribute("error") %></p>
                </div>
            <% } %>

            <a class="btn-regresar" href="${pageContext.request.contextPath}/vista/login.jsp">
                Regresar al inicio de sesión
            </a>
        </section>
    </main>
</body>
</html>
