/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sio.leo.Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 *
 * @author coulon
 */
@WebServlet(name = "AccueilServlet", urlPatterns = {"/accueil"})
public class AccueilServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        //Force le navigateur à recharger la page depuis WildFly et à récupérer un nouveau token CSRF valide lorsqu'on clique sur Précédent.
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1
        response.setHeader("Pragma", "no-cache"); // HTTP 1.0
        response.setDateHeader("Expires", 0); // Proxies

        String action = request.getParameter("action");
                if (action == null) {
                    action = "accueil"; // Action par défaut
                }
                
        
             

        // Crée la session si elle n'existe pase mon frère a fibi
        HttpSession session = request.getSession(true);

        // Génère le token CSRF et l'enregistre dans la session
        String token = CsrfUtil.generateToken(session);

        // Transmet le token à la JSP pour le champ caché
        request.setAttribute("csrfToken", token);

        // Affiche la page de connexion
        switch (action) {
            case "index":
                request.getRequestDispatcher("/WEB-INF/index.jsp").forward(request, response);
                break;
            case "accueil":
                request.getRequestDispatcher("/WEB-INF/accueil.jsp").forward(request, response);
                break;
            case "login":
                request.getRequestDispatcher("/WEB-INF/login.jsp").forward(request, response);
                break;
            default:
                break;
        }
        
    }
    
    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException, ServletException {
        
        HttpSession session = request.getSession(true);

        // Vérification CSRF avant tout traitement
        //Si le token est modifié dans l'inspecteur, la connexion ou l'inscription ne se fera pas
        if (!CsrfUtil.verifyToken(request, session)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Token CSRF invalide");
            return;
        }
        
        String action = request.getParameter("action");
        if("inscription".equals(action)){
            String nom = request.getParameter("nom");
            String email = request.getParameter("email");
            String role = request.getParameter("role");
            String mdp = request.getParameter("mdp");

            //appeler fonction pôur ajouter utilisateur dans la bdd
        }
        else if("connexion".equals(action)){
            String email = request.getParameter("emailconnexion");
            String mdp = request.getParameter("mdpconnexion");

            //vérifier si présent dans la bdd


            //Après avoir invalidé l'ancienne session, créez une nouvelle session et redirigez vers /accueil
            //  (ce qui forcera le navigateur à exécuter doGet et à générer un nouveau token CSRF valide)
            // Création d'une nouvelle session
            HttpSession ancienneSession = request.getSession(false);
        
            if (ancienneSession != null) {
                ancienneSession.invalidate();
            }
            HttpSession nouvelleSession = request.getSession(true);
            // Stockez ici les infos de l'utilisateur dans nouvelleSession si besoin

            response.sendRedirect(request.getContextPath() + "/accueil?action=index");
        }
            

        
        

        
    }
    
}
