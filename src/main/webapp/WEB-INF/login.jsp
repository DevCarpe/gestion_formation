<%-- 
    Document   : login.jsp
    Created on : 1 déc. 2026, 09:40:16
    Author     : coulon
--%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %> 
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Inscription</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"rel="stylesheet">
    </head>
    <body>
        
        
    <c:if test="${not empty messageSucces}">
        <c:out value="${messageSucces}" />   
    </c:if>
    
        <h2>Créer un compte</h2>
        
    <form action="${pageContext.request.contextPath}/accueil" method="post">
        <input type="hidden" name="csrfToken" value="${csrfToken}">
        <input type ="hidden" name="action" value="inscription">
        
        Nom :
        <input type="text" name="nom" required>
        <br><br>
        Prenom :
        <input type="text" name="prenom" required>
        <br><br>
        Email :
        <input type="email" name="email" required>
        <br><br>
        Téléphone :
        <input type="tel" name="telephone">
        <br><br>

        
        <label for="role">Qui êtes vous ?</label>
        <select id="role" name ="role">
            <option value="FORMATEUR">FORMATEUR</option>
            <option value="STAGIAIRE">STAGIAIRE</option>
        </select>

        <br><br>
        Mot de passe :
        <input type="password" name="mdp" required>
        
        <button type ="submit" class="btn btn-primary">S'inscrire</button>
    </form>
    
        
    <br><br>
    <h2>Se connecterrr</h2>
    
    <form action="${pageContext.request.contextPath}/accueil" method="post">
        <input type="hidden" name="csrfToken" value="${csrfToken}">
        <input type ="hidden" name="action" value="connexion">

        Nom :
        <input type="email" name="emailconnexion" required>
        <br><br>
        Mot de passe :
        <input type="password" name="mdpconnexion" required>
        
        <button type ="submit"  class="btn btn-primary">Se connecter</button>
    </form>
    </body>
</html>
