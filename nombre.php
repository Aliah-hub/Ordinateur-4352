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
    <form id="formStats" onsubmit="chargerStats(event)">
        <label for="date">Selectionnez une date :</label>
        <input type="date" id="date" name="date" required>
        <button type="submit">Afficher</button>
    </form>

    <div id="resultats" style="display: none;">
        <div class="stat-box">
            <h2>Resume de l'etat</h2>
            <p><strong>Fonctionnel :</strong> <span id="val_fonctionnel">0</span></p>
            <p><strong>Non-fonctionnel :</strong> <span id="val_non_fonctionnel">0</span></p>
        </div>

        <div class="stat-box">
            <h2>Detail des pannes</h2>
            <ul id="liste_pannes"></ul>
            <p id="msg_aucune_panne" style="display: none;">Aucune panne enregistree a cette date.</p>
        </div>
    </div>

    <br>
    <a href="http://localhost:8080/ordinateurServlet/ordi">Retour a la liste</a>

    <script>
        function chargerStats(event) {
            event.preventDefault();
            var date = document.getElementById("date").value;

            fetch("http://localhost:8080/ordinateurServlet/nombre?json=true&date=" + date, {
                credentials: 'include'
            })
                .then(function(response) {
                    if (response.status === 401) {
                        window.location.href = "http://localhost:8080/ordinateurServlet/login.jsp";
                        return null;
                    }
                    if (!response.ok) {
                        throw new Error("Erreur serveur : " + response.status);
                    }
                    return response.json();
                })
                .then(function(data) {
                    if (!data) return; 

                    document.getElementById("resultats").style.display = "block";

                    var f = (data.counts && data.counts['fonctionnel']) ? data.counts['fonctionnel'] : 0;
                    var nf = (data.counts && data.counts['non-fonctionnel']) ? data.counts['non-fonctionnel'] : 0;

                    document.getElementById("val_fonctionnel").innerText = f;
                    document.getElementById("val_non_fonctionnel").innerText = nf;

                    var liste = document.getElementById("liste_pannes");
                    var msg = document.getElementById("msg_aucune_panne");
                    liste.innerHTML = "";

                    if (data.pannes && Object.keys(data.pannes).length > 0) {
                        liste.style.display = "block";
                        msg.style.display = "none";
                        for (var key in data.pannes) {
                            var li = document.createElement("li");
                            li.className = "panne-item";
                            li.innerHTML = "<strong>" + key + " :</strong> " + data.pannes[key];
                            liste.appendChild(li);
                        }
                    } else {
                        liste.style.display = "none";
                        msg.style.display = "block";
                    }
                })
                .catch(function(err) {
                    console.error("Erreur de chargement:", err);
                    alert("Impossible de charger les données. Vérifiez que vous êtes connecté.");
                });
        }
    </script>
</body>
</html>
