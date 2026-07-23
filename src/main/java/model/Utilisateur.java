package model;

import dao.UtilisateurDao;

public class Utilisateur extends UtilisateurDao {

    public boolean checkLogin(String login, String motDePasse) throws Exception {
        return super.checkLogin(login, motDePasse);
    }
}
