package com.stylix.model;

public class Utilisateur {
    public enum Role { GERANT, EMPLOYE }

    private int id;
    private String login;
    private String motDePasseHash;
    private String nom;
    private String prenom;
    private Role role;

    public Utilisateur(int id, String login, String nom, String prenom, Role role) {
        this.id = id;
        this.login = login;
        this.nom = nom;
        this.prenom = prenom;
        this.role = role;
    }

    public int getId() { return id; }
    public String getLogin() { return login; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public Role getRole() { return role; }
    public String getNomComplet() { return prenom + " " + nom; }
    public String getInitiales() {
        return (prenom.isEmpty() ? "?" : String.valueOf(prenom.charAt(0)))
             + (nom.isEmpty()    ? "?" : String.valueOf(nom.charAt(0)));
    }
}
