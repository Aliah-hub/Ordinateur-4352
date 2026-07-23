<%@ page import="java.util.Vector" %>
<%@ page import="model.*" %>
<%
    Vector models = (Vector) request.getAttribute("models");
    Vector marques = (Vector) request.getAttribute("marques");
    Ordinateur ordinateur = (Ordinateur) request.getAttribute("ordinateur");
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Formulaire ordinateur</title>
    <link rel="stylesheet" href="http://localhost/ordinateur/css/style.css">
</head>
<body>
    <h1>ETU004352</h1>

    <form action="ordi" method="post">

        <% if (ordinateur != null) { %>
            <input type="hidden" name="id" value="<%= ordinateur.getId_ordinateur() %>">
        <% } %>

        <label>model :</label>
        <select name="model" required>
            <option value="">selectionner un model</option>
            <% for (int i = 0; i < models.size(); i++) {
                Model modele = (Model) models.get(i);
                String selected = (ordinateur != null && ordinateur.getId_modele() == modele.getId_model()) ? "selected" : "";
            %>
                <option value="<%= modele.getId_model() %>" <%= selected %>><%= modele.getLibelle() %></option>
            <% } %>
        </select>

        <label>marque :</label>
        <select name="marque" required>
            <option value="">selectionner une marque</option>
            <% for (int i = 0; i < marques.size(); i++) {
                Marque marque = (Marque) marques.get(i);
            %>
                <option value="<%= marque.getId_marque() %>"><%= marque.getLibelle() %></option>
            <% } %>
        </select>

        <label>ram :</label>
        <input type="number" name="ram" required value="<%= ordinateur != null ? ordinateur.getRam() : "" %>">

        <label>processeur :</label>
        <input type="text" name="processeur" required value="<%= ordinateur != null ? ordinateur.getProcesseur() : "" %>">

        <label>disque dur :</label>
        <input type="number" name="disque_dur" required value="<%= ordinateur != null ? ordinateur.getDisque_dur() : "" %>">

        <input type="submit" value="soumettre">
        <a href="ordi"><button type="button">Voir la liste</button></a>
    </form>
</body>
</html>
