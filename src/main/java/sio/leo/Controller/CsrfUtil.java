/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sio.leo.Controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.security.SecureRandom;
import java.util.Base64;

/**
 *
 * @author coulon
 */
public final class CsrfUtil {
    private static final String CSRF_TOKEN =
            "CSRF_TOKEN";
    private static final SecureRandom RANDOM =
            new SecureRandom();
    private CsrfUtil() {
        // Classe utilitaire : pas d'instanciation
    }
    // Génère un token CSRF et le stocke dans la session.
    public static String generateToken(HttpSession session) {
        byte[] bytes = new byte[32];
        RANDOM.nextBytes(bytes);
        String token = Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(bytes);
        session.setAttribute(CSRF_TOKEN, token);
        return token;
    }
    // Récupère le token stocké dans la session.
    public static String getToken(HttpSession session) {
        return (String) session.getAttribute(CSRF_TOKEN);
    }

// Vérifie le token envoyé par le client.
    public static boolean verifyToken(
            HttpServletRequest request,
            HttpSession session) {
        if (session == null) {
            return false;
        }
        String expectedToken = getToken(session);
        // Token envoyé dans le formulaire
        String receivedToken =
                request.getParameter("csrfToken");
        if (receivedToken == null || expectedToken == null) {
            return false;
        }
        // Comparaison sécurisée
        byte[] expected = expectedToken.getBytes(
                java.nio.charset.StandardCharsets.UTF_8);
        byte[] received = receivedToken.getBytes(
                java.nio.charset.StandardCharsets.UTF_8);
        return java.security.MessageDigest.isEqual(
                expected, received);
    }
}
