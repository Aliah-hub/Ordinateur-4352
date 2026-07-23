package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Vector;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.fasterxml.jackson.databind.ObjectMapper;

import model.Ordinateur;

public class OrdinateurServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("authentifie") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }
     
        String id_str = req.getParameter("id");
        String id_model_str = req.getParameter("model");
        String ram = req.getParameter("ram");
        String processeur = req.getParameter("processeur");
        String disque_dur = req.getParameter("disque_dur");

        Ordinateur ordinateur = new Ordinateur();
        if (id_str != null && !id_str.isEmpty()) {
            ordinateur.setId_ordinateur(Integer.parseInt(id_str));
        }
        ordinateur.setId_modele(Integer.parseInt(id_model_str));
        ordinateur.setRam(Integer.parseInt(ram));
        ordinateur.setProcesseur(processeur);
        ordinateur.setDisque_dur(Integer.parseInt(disque_dur));

        try {
            if (id_str != null && !id_str.isEmpty()) {
                ordinateur.update();
            } else {
                ordinateur.save();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        resp.sendRedirect("ordi");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String pathInfo = req.getPathInfo();

        if ("/liste".equals(pathInfo)) {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        resp.setHeader("Access-Control-Allow-Origin", "*");
        PrintWriter out = resp.getWriter();

            try {
                Ordinateur ordinateur = new Ordinateur();
                Vector liste = ordinateur.findAll();

                ObjectMapper mapper = new ObjectMapper();
                String json = mapper.writeValueAsString(liste);
                out.print(json);

            } catch (Exception e) {
                e.printStackTrace();
                out.print("[]");
            }
            return;
        }

        String idStr = req.getParameter("id");
        if (idStr != null && !idStr.isEmpty()) {

            HttpSession session = req.getSession(false);
            if (session == null || session.getAttribute("authentifie") == null) {
                resp.sendRedirect("login.jsp");
                return;
            }

            try {
                Ordinateur ordinateur = new Ordinateur();
                ordinateur.setId_ordinateur(Integer.parseInt(idStr));
                ordinateur.delete();
            } catch (Exception e) {
                e.printStackTrace();
            }
            resp.sendRedirect("ordi");
            return;
        }

        Ordinateur ordinateur = new Ordinateur();
        Vector ordinateurs = new Vector();
        try {
            ordinateurs = ordinateur.findAll();
        } catch (Exception e) {
            e.printStackTrace();
        }

        req.setAttribute("ordinateurs", ordinateurs);
        RequestDispatcher dispatcher = req.getRequestDispatcher("liste.jsp");
        dispatcher.forward(req, resp);
    }
}
