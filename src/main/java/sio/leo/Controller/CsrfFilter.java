/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sio.leo.Controller;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Set;

/**
 *
 * @author coulon
 */


@WebFilter("/*")
public class CsrfFilter implements Filter {
    //Ensemble (set) des méthodes à flitrer
    private static final Set<String> PROTECTED_METHODS =
            Set.of("POST", "PUT", "PATCH", "DELETE");
    @Override
    public void init(FilterConfig filterConfig)
            throws ServletException {
    }
    @Override
    public void doFilter(
            ServletRequest req,
            ServletResponse res,
            FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request =
                (HttpServletRequest) req;
        HttpServletResponse response =
                (HttpServletResponse) res;
        String method = request.getMethod();
        //vérifie si la méthode HTTP utilisée ne fait pas partie des méthodes qui 
        //nécessitent une protection CSRF soit : GET, HEAD, OPTIONS...
        if (!PROTECTED_METHODS.contains(method)) {
            chain.doFilter(request, response);
            return;
        }
  // Récupérer uniquement une session existante
        HttpSession session = request.getSession(false);
        // Absence de session : rejet
        if (session == null) {
            response.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "Session inexistante"
            );
            return;
        }
        // Vérifie le token CSRF
        boolean valid = CsrfUtil.verifyToken(request, session);
        if (!valid) {
            response.sendError(
                    HttpServletResponse.SC_FORBIDDEN
                    ,"Erreur 403 : Token CSRF invalide"
            );
            return;
        }
        // Token valide : continuer vers la servlet
        chain.doFilter(request, response);
    }
    @Override
    public void destroy() {
    }
}
