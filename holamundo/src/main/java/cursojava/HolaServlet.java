package cursojava;

import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class HolaServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, java.io.IOException {
        String nombre = req.getParameter("nombre");
        String color = req.getParameter("color");
        if (nombre == null || nombre.isEmpty()) {
            nombre = "usuario genérico";
        }
        resp.setContentType("text/plain;charset=UTF-8");
        PrintWriter output = resp.getWriter();
        output.write("Hola " + nombre + " desde un Servlet!");
        if (color != null && !color.isEmpty()) {
            output.write("Tu color favorito es el " + color);
        }
    }
}