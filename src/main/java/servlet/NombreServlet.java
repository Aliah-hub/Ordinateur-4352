package servlet;

import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Map;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.fasterxml.jackson.databind.ObjectMapper;

import dao.StatistiquesDao;

public class NombreServlet extends HttpServlet {

    @Override
    protected void doOptions(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        setCorsHeaders(req, resp);
        resp.setStatus(HttpServletResponse.SC_OK);
    }

    private void setCorsHeaders(HttpServletRequest req, HttpServletResponse resp) {
        String origin = req.getHeader("Origin");
        if (origin != null) {
            resp.setHeader("Access-Control-Allow-Origin", origin);
        } else {
            resp.setHeader("Access-Control-Allow-Origin", "*");
        }
        resp.setHeader("Access-Control-Allow-Methods", "GET, OPTIONS");
        resp.setHeader("Access-Control-Allow-Headers", "Content-Type");
        resp.setHeader("Access-Control-Allow-Credentials", "true");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        setCorsHeaders(req, resp);

        boolean isJson = "true".equals(req.getParameter("json"));

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("authentifie") == null || !(boolean) session.getAttribute("authentifie")) {
            if (isJson) {
                resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                resp.setContentType("application/json");
                resp.setCharacterEncoding("UTF-8");
                resp.getWriter().print("{\"error\":\"Non authentifie\"}");
            } else {
                resp.sendRedirect("login.jsp");
            }
            return;
        }

        String dateStr = req.getParameter("date");
        if (dateStr != null && !dateStr.isEmpty()) {
            try {
                Date date = Date.valueOf(dateStr);

                StatistiquesDao dao = new StatistiquesDao();
                java.util.HashMap counts = dao.getCountsByDate(date);
                java.util.HashMap pannes = dao.getPanneDetailsByDate(date);

                req.setAttribute("counts", counts);
                req.setAttribute("pannes", pannes);
                req.setAttribute("date_recherche", dateStr);

                if (isJson) {
                    resp.setContentType("application/json");
                    resp.setCharacterEncoding("UTF-8");
                    java.util.HashMap result = new java.util.HashMap();
                    result.put("counts", counts);
                    result.put("pannes", pannes);
                    ObjectMapper mapper = new ObjectMapper();
                    resp.getWriter().print(mapper.writeValueAsString(result));
                    return;
                }
            } catch (Exception e) {
                e.printStackTrace();
                req.setAttribute("error", "Erreur lors du calcul des statistiques.");
            }
        }

        RequestDispatcher dispatcher = req.getRequestDispatcher("Nombre.jsp");
        dispatcher.forward(req, resp);
    }
}
