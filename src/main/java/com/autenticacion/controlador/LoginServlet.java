package com.autenticacion.controlador;

import com.autenticacion.modelo.Cliente;
import com.autenticacion.modelo.ClienteDAO;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet que actúa como controlador MVC. Recibe solicitudes del
 * formulario de login, delega la autenticación al DAO, y redirige
 * a la vista correspondiente usando RequestDispatcher.
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String usuario = request.getParameter("usuario");
        String contrasena = request.getParameter("contrasena");

        try {
            ClienteDAO dao = new ClienteDAO();
            Cliente cliente = dao.autenticar(usuario, contrasena);

            if (cliente != null) {
                request.setAttribute("cliente", cliente);
                request.setAttribute("mensaje", "Bienvenido, " + cliente.getNombre()
                        + " " + cliente.getApellido());
            } else {
                request.setAttribute("error", "Usuario o contraseña incorrectos.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error",
                    "Ocurrió un error en el sistema. Intente más tarde.");
        }

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/vista/resultado.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/vista/login.jsp");
        dispatcher.forward(request, response);
    }
}
