package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.Utilisateur;

public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String login = req.getParameter("login");
        String motDePasse = req.getParameter("mot_de_passe");

        Utilisateur utilisateur = new Utilisateur();
        try {
            boolean connecte = utilisateur.checkLogin(login, motDePasse);
            if (connecte) {
                HttpSession session = req.getSession();
                session.setAttribute("authentifie", true);
                resp.sendRedirect("ordi");
            } else {
                resp.sendRedirect("login.jsp");
            }
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect("login.jsp");
        }
    }
}
