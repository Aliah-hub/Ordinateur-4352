package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;

public class StatistiquesDao {

    public HashMap getCountsByDate(java.sql.Date date) throws Exception {
        HashMap counts = new HashMap();
        counts.put("fonctionnel", Integer.valueOf(0));
        counts.put("non-fonctionnel", Integer.valueOf(0));

        String sql = "SELECT etat.libelle, COUNT(latest_etat.id_ordinateur) as total " +
                     "FROM ( " +
                     "    SELECT id_ordinateur, id_etat, id_type_panne " +
                     "    FROM ordinateur_etat oe1 " +
                     "    WHERE oe1.date = ? " +
                     "    AND oe1.id = ( " +
                     "        SELECT MAX(id) " +
                     "        FROM ordinateur_etat oe2 " +
                     "        WHERE oe2.id_ordinateur = oe1.id_ordinateur " +
                     "          AND oe2.date = ? " +
                     "    ) " +
                     ") latest_etat " +
                     "JOIN etat ON etat.id = latest_etat.id_etat " +
                     "GROUP BY etat.libelle";

        try (Connection connection = Connexion.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDate(1, date);
            ps.setDate(2, date);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    counts.put(rs.getString("libelle"), Integer.valueOf(rs.getInt("total")));
                }
            }
        }
        return counts;
    }

    public HashMap getPanneDetailsByDate(java.sql.Date date) throws Exception {
        HashMap details = new HashMap();

        String sql = "SELECT tp.libelle, COUNT(latest_etat.id_ordinateur) as total " +
                     "FROM ( " +
                     "    SELECT id_ordinateur, id_etat, id_type_panne " +
                     "    FROM ordinateur_etat oe1 " +
                     "    WHERE oe1.date = ? " +
                     "    AND oe1.id = ( " +
                     "        SELECT MAX(id) " +
                     "        FROM ordinateur_etat oe2 " +
                     "        WHERE oe2.id_ordinateur = oe1.id_ordinateur " +
                     "          AND oe2.date = ? " +
                     "    ) " +
                     ") latest_etat " +
                     "JOIN etat ON etat.id = latest_etat.id_etat " +
                     "JOIN type_panne tp ON tp.id = latest_etat.id_type_panne " +
                     "WHERE etat.libelle = 'non-fonctionnel' " +
                     "GROUP BY tp.libelle";

        try (Connection connection = Connexion.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDate(1, date);
            ps.setDate(2, date);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    details.put(rs.getString("libelle"), Integer.valueOf(rs.getInt("total")));
                }
            }
        }
        return details;
    }
}
