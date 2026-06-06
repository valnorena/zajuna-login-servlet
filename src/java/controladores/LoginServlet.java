package controladores;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Controlador principal para la autenticación de aprendices en Zajuna.
 * Procesa las peticiones de inicio de sesión del formulario principal.
 *
 * En producción, este módulo se conectaría al servicio SSO de SOFIA Plus
 * mediante OAuth 2.0 para la validación de identidades institucionales.
 * Para fines académicos se validan credenciales locales de prueba.
 *
 * @author Valentina Noreña Gomez
 * @version 1.0
 */
public class LoginServlet extends HttpServlet {

    // Credenciales de prueba — estándar UPPER_SNAKE_CASE según EV02
    private static final String CORREO_VALIDO = "aprendiz@sena.edu.co";
    private static final String CLAVE_VALIDA = "zajuna2026";

    /**
     * Genera la respuesta HTML enviada al navegador del aprendiz.
     *
     * @param request   petición HTTP del cliente
     * @param response  respuesta HTTP a enviar
     * @param mensaje   resultado de la validación de credenciales
     * @throws ServletException si ocurre un error en el servlet
     * @throws IOException      si ocurre un error de entrada/salida
     */
    protected void procesarRespuesta(HttpServletRequest request,
            HttpServletResponse response, String mensaje)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang='es'>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>Zajuna - Resultado</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Zajuna LMS</h1>");
            out.println("<h2>" + mensaje + "</h2>");
            out.println("<a href='" + request.getContextPath() + "/index.html'>Volver al inicio</a>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    /**
     * Maneja las peticiones GET desde el formulario de acceso.
     * Extrae y valida las credenciales del aprendiz.
     *
     * @param request  petición HTTP con los parámetros del formulario
     * @param response respuesta HTTP al navegador del cliente
     * @throws ServletException si ocurre un error en el servlet
     * @throws IOException      si ocurre un error de entrada/salida
     */
    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Extracción de parámetros — nombres idénticos a los del formulario HTML
        String correoIngresado = request.getParameter("correoInstitucional");
        String contrasenaIngresada = request.getParameter("contrasena");

        // Validación de credenciales contra los valores de prueba
        if (CORREO_VALIDO.equals(correoIngresado)
                && CLAVE_VALIDA.equals(contrasenaIngresada)) {
            response.sendRedirect(
                "bienvenida.jsp?correo=" + correoIngresado);
        } else {
            procesarRespuesta(request, response,
                "Credenciales incorrectas. Verifica tu correo y contraseña.");
        }
    }

    /**
     * Maneja peticiones POST redirigiendo al comportamiento de doGet.
     * Permite que el formulario funcione con cualquier método HTTP.
     *
     * @param request  petición HTTP entrante
     * @param response respuesta HTTP a enviar
     * @throws ServletException si ocurre un error en el servlet
     * @throws IOException      si ocurre un error de entrada/salida
     */
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}