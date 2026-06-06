<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="UTF-8">
        <title>Zajuna - Bienvenida</title>
    </head>
    <body>

        <%-- Elemento JSP 1: Comentario JSP
             Procesamiento del acceso del aprendiz a la plataforma Zajuna --%>

        <%
            // Elemento JSP 2: Scriptlet - codigo Java ejecutado en el servidor

            // Recuperacion del correo enviado como parametro desde el servlet
            String correoAprendiz = request.getParameter("correo");
            String mensajeBienvenida = "Bienvenido a Zajuna";

            // Personalizacion del mensaje si el correo fue recibido
            if (correoAprendiz != null && !correoAprendiz.isEmpty()) {
                mensajeBienvenida = "Bienvenido a Zajuna, " + correoAprendiz;
            }
        %>

        <h1>Zajuna LMS</h1>

        <%-- Elemento JSP 3: Expresion JSP - inserta el valor en el HTML --%>
        <h2><%= mensajeBienvenida %></h2>

        <p>Sesion activa en la plataforma.</p>
        <a href="index.html">Cerrar sesion</a>

    </body>
</html>