<%-- 
    Document   : accueil
    Created on : 11 déc. 2026, 14:23:07
    Author     : coulon
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"rel="stylesheet">
        <title>jesuislaccueil</title>
    </head>
    <body>
        <h1>ACCUEIL</h1>
        <button type="button" onclick="window.location.href='${pageContext.request.contextPath}/accueil?action=login'">Se connecter</button>
        
    </body>
</html>
