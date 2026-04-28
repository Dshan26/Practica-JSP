<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Inicio de Sesión - Sistema de Autenticación</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
    <main>
        <section class="login-container">
            <h1>Inicio de Sesión</h1>
            <form id="loginForm" method="POST" action="${pageContext.request.contextPath}/login" novalidate>
                <div class="campo">
                    <label for="usuario">Usuario</label>
                    <input type="text" id="usuario" name="usuario" required
                           placeholder="Ingrese su usuario">
                </div>
                <div class="campo">
                    <label for="contrasena">Contraseña</label>
                    <input type="password" id="contrasena" name="contrasena" required
                           placeholder="Ingrese su contraseña">
                </div>
                <div id="mensajeError" class="mensaje-error" style="display:none;"></div>
                <button type="submit">Iniciar Sesión</button>
            </form>
        </section>
    </main>
    <script>
        document.getElementById('loginForm').addEventListener('submit', function(event) {
            var usuario = document.getElementById('usuario').value.trim();
            var contrasena = document.getElementById('contrasena').value.trim();
            var mensajeError = document.getElementById('mensajeError');

            if (usuario === '' || contrasena === '') {
                event.preventDefault();
                mensajeError.textContent = 'Todos los campos son obligatorios.';
                mensajeError.style.display = 'block';
            } else {
                mensajeError.style.display = 'none';
            }
        });
    </script>
</body>
</html>
