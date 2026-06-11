package com.stylix.model;

public class Session {
    private static Utilisateur utilisateurConnecte;

    public static void connecter(Utilisateur u) { utilisateurConnecte = u; }
    public static void deconnecter() { utilisateurConnecte = null; }
    public static Utilisateur getUtilisateur() { return utilisateurConnecte; }
    public static boolean estConnecte() { return utilisateurConnecte != null; }
    public static boolean estGerant() {
        return estConnecte() && utilisateurConnecte.getRole() == Utilisateur.Role.GERANT;
    }
}
