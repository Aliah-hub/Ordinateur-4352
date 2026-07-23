<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.HashMap" %>
<%@ page import="java.util.Iterator" %>
<%
    if (session.getAttribute("authentifie") == null || !(Boolean) session.getAttribute("authentifie")) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Statistiques des Ordinateurs</title>
    <link rel="stylesheet" href="http://localhost/ordinateur/css/style.css">
</head>
<body>
    <h1>ETU004352</h1>
    <form action="nombre" method="get">
        <label for="date">Selectionnez une date :</label>
        <input type="date" id="date" name="date" required value="<%= request.getAttribute("date_recherche") != null ? request.getAttribute("date_recherche") : "" %>">
        <button type="submit">Afficher</button>
    </form>

    <%
        HashMap counts = (HashMap) request.getAttribute("counts");
        HashMap pannes = (HashMap) request.getAttribute("pannes");

        if (counts != null) {
    %>
        <div class="stat-box">
            <h2>Resume de l'etat</h2>
            <p><strong>Fonctionnel :</strong> <%= counts.get("fonctionnel") != null ? counts.get("fonctionnel") : 0 %></p>
            <p><strong>Non-fonctionnel :</strong> <%= counts.get("non-fonctionnel") != null ? counts.get("non-fonctionnel") : 0 %></p>
        </div>

        <div class="stat-box">
            <h2>Detail des pannes</h2>
            <% if (pannes != null && !pannes.isEmpty()) { %>
                <ul>
                    <%
                        Iterator it = pannes.keySet().iterator();
                        while (it.hasNext()) {
                            String key = (String) it.next();
                            Integer val = (Integer) pannes.get(key);
                    %>
                        <li class="panne-item">
                            <strong><%= key %> :</strong> <%= val %>
                        </li>
                    <% } %>
                </ul>
            <% } else { %>
                <p>Aucune panne enregistree a cette date.</p>
            <% } %>
        </div>
    <% } %>

    <br>
    <a href="ordi">Retour a la liste</a>
</body>
</html>
