<%@ page import="model.*" %>
<%@ page import="java.util.Vector" %>
<%
    Vector ordinateurs = (Vector) request.getAttribute("ordinateurs");
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Liste des ordinateurs</title>
    <link rel="stylesheet" href="http://localhost/ordinateur/css/style.css">
</head>
<body>
    <h1>ETU004352</h1>

    <table>
        <tr>
            <th>Marque</th>
            <th>Modele</th>
            <th>Ram</th>
            <th>Processeur</th>
            <th>Disque dur</th>
            <th>Action</th>
        </tr>
        <% for(int i = 0; i < ordinateurs.size(); i++){
            Ordinateur ordinateur = (Ordinateur) ordinateurs.get(i);
            Model model = new Model();
        %>
            <tr>
                <td><%= model.getMarqueLibelle_fromId(ordinateur.getId_modele()) %></td>
                <td><%= model.getModelLibelle_fromId(ordinateur.getId_modele()) %></td>
                <td><%= ordinateur.getRam() %></td>
                <td><%= ordinateur.getProcesseur() %></td>
                <td><%= ordinateur.getDisque_dur() %></td>
                <td>
                    <a href="ShowFormOrdi?id=<%= ordinateur.getId_ordinateur() %>">Modifier</a>
                    &nbsp;|&nbsp;
                    <a href="ordi?id=<%= ordinateur.getId_ordinateur() %>" onclick="return confirm('Supprimer cet ordinateur ?')">Supprimer</a>
                </td>
            </tr>
        <% } %>
    </table>
    <br>
    <a href="ShowFormOrdi">Enregistrer un ordinateur</a>
    &nbsp;|&nbsp;
    <a href="nombre">Voir nb ordi</a>
    &nbsp;|&nbsp;
    <a href="http://localhost/ordinateur/etat_form.php">Enregistrer un etat</a>
</body>
</html>