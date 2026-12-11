<%-- 
    Document   : index
    Created on : 4 déc. 2026, 15:40:05
    Author     : coulon
--%>

<!DOCTYPE html>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>CaCodePourMoi - Institut de formation</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>
<!-- ${pageContext.request.contextPath} -->
<header>
    <div class="logo">CCM</div>

    <div>
        <h1>CaCodePourMoi</h1>
        <p>Institut de formation</p>
    </div>
    
</header>

<main>

    <h2>Gestion de l'institut</h2>

    <div class="modules">

        <section class="module">
            <h3> Gestion des stages</h3>

            <a href="${pageContext.request.contextPath}/stage">
                Saisir un stage
            </a>

            <a href="${pageContext.request.contextPath}/stage/afficher">
                Afficher les stages
            </a>
        </section>

        <section class="module">
            <h3> Gestion des formateurs</h3>

            <a href="${pageContext.request.contextPath}/formateur">
                Saisir un formateur
            </a>

            <a href="${pageContext.request.contextPath}/formateur/afficher">
                Afficher les formateurs
            </a>
        </section>

        <section class="module">
            <h3> Gestion des stagiaires</h3>

            <a href="${pageContext.request.contextPath}/stagiaire">
                Saisir un stagiaire
            </a>

            <a href="${pageContext.request.contextPath}/stagiaire/afficher">
                Afficher les stagiaires
            </a>
        </section>

        <section class="module">
            <h3> Gestion des inscriptions</h3>

            <a href="${pageContext.request.contextPath}/inscription">
                Nouvelle inscription
            </a>

            <a href="${pageContext.request.contextPath}/inscription/afficher">
                Afficher les inscriptions
            </a>
        </section>

    </div>

</main>

<footer>
    CaCodePourMoi © 2026 - Institut de formation
</footer>

</body>
</html>
