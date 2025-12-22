package cursojava;

import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class HolaHtmlServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, java.io.IOException {
        String nombre = req.getParameter("nombre");
        String color = req.getParameter("color");
        if (nombre == null || nombre.isEmpty()) {
            nombre = "usuario genérico";
        }
        resp.setContentType("text/html;charset=UTF-8");

        RequestDispatcher dispatcher = req.getRequestDispatcher("saludo.jsp");
        req.setAttribute("nombre", nombre);
        req.setAttribute("color", color);
        
        dispatcher.forward(req, resp);
    }
}