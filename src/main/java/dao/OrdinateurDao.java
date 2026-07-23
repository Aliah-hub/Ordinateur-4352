package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Vector;

import model.Ordinateur;

public class OrdinateurDao {

    public void saveOrdinateur(Ordinateur ordinateur) throws Exception{

        String sql = """
                    INSERT INTO ordinateur(id_modele, ram, processeur, disque_dur)
                    VALUES(?,?,?,?)
                """;
        try(Connection connection = Connexion.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql)
        ){
            ps.setInt(1, ordinateur.getId_modele());
            ps.setInt(2, ordinateur.getRam());
            ps.setString(3,ordinateur.getProcesseur());
            ps.setInt(4, ordinateur.getDisque_dur());
            ps.executeUpdate();
        }
    }

    public void update(Ordinateur ordinateur) throws Exception{
        String sql = "UPDATE ordinateur SET id_modele=?, ram=?, processeur=?, disque_dur=? WHERE id_ordinateur=?";
        try(Connection connection = Connexion.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql)
        ){
            ps.setInt(1, ordinateur.getId_modele());
            ps.setInt(2, ordinateur.getRam());
            ps.setString(3, ordinateur.getProcesseur());
            ps.setInt(4, ordinateur.getDisque_dur());
            ps.setInt(5, ordinateur.getId_ordinateur());
            ps.executeUpdate();
        }
    }

    public Ordinateur findById(int id) throws Exception{
        Ordinateur ordinateur = null;
        String sql = "SELECT * FROM ordinateur WHERE id_ordinateur = ?";
        try( Connection connection = Connexion.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql)
        ){
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    ordinateur = new Ordinateur();
                    ordinateur.setId_ordinateur(rs.getInt("id_ordinateur"));
                    ordinateur.setId_modele(rs.getInt("id_modele"));
                    ordinateur.setRam(rs.getInt("ram"));
                    ordinateur.setProcesseur(rs.getString("processeur"));
                    ordinateur.setDisque_dur(rs.getInt("disque_dur"));
                }
            }
        }
        return ordinateur;
    }

    public Vector findAll() throws Exception{
        Vector resultat = new Vector();

        String sql ="""
                SELECT * FROM ordinateur
                """;
        try( Connection connection = Connexion.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ){
            while (rs.next()) {
                Ordinateur ordinateur = new Ordinateur();
                ordinateur.setId_ordinateur(rs.getInt("id_ordinateur"));
                ordinateur.setId_modele(rs.getInt("id_modele"));
                ordinateur.setRam(rs.getInt("ram"));
                ordinateur.setProcesseur(rs.getString("processeur"));
                ordinateur.setDisque_dur(rs.getInt("disque_dur"));
                resultat.add(ordinateur);
            }
        }

        return resultat;
    }

    public void delete(int id) throws Exception {
        String sql = "DELETE FROM ordinateur WHERE id_ordinateur = ?";
        try (Connection connection = Connexion.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)
        ) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
