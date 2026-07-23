package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UtilisateurDao {

    public boolean checkLogin(String login, String motDePasse) throws Exception {
        String sql = "SELECT COUNT(*) FROM utilisateurs WHERE login = ? AND mot_de_passe = ?";
        try (Connection connection = Connexion.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)
        ) {
            ps.setString(1, login);
            ps.setString(2, motDePasse);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) == 1;
                }
            }
        }
        return false;
    }
}
