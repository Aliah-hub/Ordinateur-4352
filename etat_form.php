<?php ?>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Etat ordinateur</title>
    <link rel="stylesheet" href="http://localhost/ordinateur/css/style.css">
</head>
<body>
    <h1>ETU004352</h1>
    <h2>Enregistrer l'état d'un ordinateur</h2>

    <?php if (isset($_GET['success'])): ?>
        <p class="msg-succes">Etat enregistré avec succès !</p>
    <?php elseif (isset($_GET['error'])): ?>
        <p class="msg-erreur">Erreur lors de l'enregistrement.</p>
    <?php endif; ?>

    <form id="formEtat" onsubmit="soumettre(event)">

        <label for="select_ordi">Ordinateur :</label>
        <select id="select_ordi" name="id" required>
            <option value="">Chargement...</option>
        </select>

        <label for="select_etat">Etat :</label>
        <select id="select_etat" name="etat" required onchange="gererPanne()">
            <option value="">selectionner un etat</option>
            <option value="1">fonctionnel</option>
            <option value="2">non-fonctionnel</option>
        </select>

        <div id="champ_panne" class="champ-panne">
            <label for="select_panne">Type de panne (liste) :</label>
            <select id="select_panne" name="id_type_panne">
                <option value="">selectionner un type de panne</option>
            </select>

            <label for="observations">Observations :</label>
            <input type="text" id="observations" name="observations" placeholder="ex: ecran fissuré, surchauffe...">
        </div>

        <label for="date">Date :</label>
        <input type="date" id="date" name="date" required>

        <input type="submit" value="Valider">
        <a href="http://localhost:8080/ordinateurServlet/ordi"><button type="button">Voir la liste</button></a>
    </form>

    <script>
        fetch("http://localhost:8080/ordinateurServlet/ordi/liste")
            .then(function(response) {
                return response.json();
            })
            .then(function(data) {
                var select = document.getElementById("select_ordi");
                select.innerHTML = "<option value=''>selectionner un ordinateur</option>";
                for (var i = 0; i < data.length; i++) {
                    var o = data[i];
                    var option = document.createElement("option");
                    option.value = o.id_ordinateur;
                    option.text = "ID " + o.id_ordinateur + " - " + o.processeur + " / " + o.ram + "Go RAM";
                    select.appendChild(option);
                }
            })
            .catch(function(err) {
                console.error("Erreur chargement ordinateurs:", err);
            });

        fetch("http://localhost:8080/ordinateurServlet/type-panne/liste")
            .then(function(response) {
                return response.json();
            })
            .then(function(data) {
                var select = document.getElementById("select_panne");
                for (var i = 0; i < data.length; i++) {
                    var tp = data[i];
                    var option = document.createElement("option");
                    option.value = tp.id;
                    option.text = tp.libelle;
                    select.appendChild(option);
                }
            })
            .catch(function(err) {
                console.error("Erreur chargement types de panne:", err);
            });

        function gererPanne() {
            var etat = document.getElementById("select_etat").value;
            var champPanne = document.getElementById("champ_panne");
            if (etat == "2") {
                champPanne.style.display = "block";
            } else {
                champPanne.style.display = "none";
            }
        }

        function soumettre(event) {
            event.preventDefault();
            var form = document.getElementById("formEtat");
            var data = new FormData(form);
            var params = new URLSearchParams();
            data.forEach(function(value, key) {
                params.append(key, value);
            });
            window.location.href = "http://localhost:8080/ordinateurServlet/ordi-etat?" + params.toString();
        }
    </script>
</body>
</html>
