package servlet;

import java.io.IOException;
import java.util.Vector;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.MarqueDao;
import dao.ModelDao;
import model.Ordinateur;

public class ShowFormOrdiServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        MarqueDao daoMarque = new MarqueDao();
        ModelDao daoModel = new ModelDao();
        
        try {
            req.setAttribute("models", daoModel.findAll());
            req.setAttribute("marques", daoMarque.findAll());
            
            String idStr = req.getParameter("id");
            if (idStr != null && !idStr.isEmpty()) {
                int id = Integer.parseInt(idStr);
                Ordinateur ordinateur = new Ordinateur();
                ordinateur = ordinateur.findById(id);
                req.setAttribute("ordinateur", ordinateur);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        RequestDispatcher dispatcher = req.getRequestDispatcher("form.jsp");
        dispatcher.forward(req, resp);
    }
}
