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
        
        
        String action = request.getParameter("action");
                if (action == null) {
                    action = "accueil"; // Action par défaut
                }
                
        
             

        // Crée la session si elle n'existe pas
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
        
        HttpSession session = request.getSession(false);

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
            }

        
        // Création d'une nouvelle session
        HttpSession ancienneSession = request.getSession(false);
    
        if (ancienneSession != null) {ancienneSession.invalidate();}


        // Stockage des informations utilisateur pour toute la session  

        request.getRequestDispatcher("WEB-INF/index.jsp")
               .forward(request, response);
    }
    
}
