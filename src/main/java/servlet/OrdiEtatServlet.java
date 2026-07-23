package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.Connexion;

public class OrdiEtatServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idOrdiStr = req.getParameter("id");
        String idEtatStr = req.getParameter("etat");
        String idTypePanneStr = req.getParameter("id_type_panne");
        String observations = req.getParameter("observations");
        String date = req.getParameter("date");

        try {
            String sql = "INSERT INTO ordinateur_etat(id_ordinateur, id_etat, id_type_panne, observations, date) VALUES(?, ?, ?, ?, ?)";
            try (Connection connection = Connexion.getConnection();
                 PreparedStatement ps = connection.prepareStatement(sql)
            ) {
                ps.setInt(1, Integer.parseInt(idOrdiStr));
                ps.setInt(2, Integer.parseInt(idEtatStr));
                if (idTypePanneStr != null && !idTypePanneStr.isEmpty()) {
                    ps.setInt(3, Integer.parseInt(idTypePanneStr));
                } else {
                    ps.setNull(3, java.sql.Types.INTEGER);
                }
                ps.setString(4, observations != null ? observations : "");
                ps.setDate(5, java.sql.Date.valueOf(date));
                ps.executeUpdate();
            }
            resp.sendRedirect("http://localhost/ordinateur/etat_form.php?success=1");
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect("http://localhost/ordinateur/etat_form.php?error=1");
        }
    }
}