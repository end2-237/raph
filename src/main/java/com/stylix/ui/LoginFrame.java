package com.stylix.ui;

import com.stylix.model.Session;
import com.stylix.model.Utilisateur;
import com.stylix.util.Theme;
import com.stylix.util.UIFactory;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.Ellipse2D;

public class LoginFrame extends JFrame {

    private JTextField loginField;
    private JPasswordField passwordField;
    private JToggleButton roleGerant, roleEmploye;
    private Utilisateur.Role roleSelectionne = Utilisateur.Role.GERANT;

    public LoginFrame() {
        setTitle("Stylix — Connexion");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        setContentPane(buildContent());
    }

    private JPanel buildContent() {
        // Fond aubergine
        JPanel root = new JPanel(new GridBagLayout()) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(Theme.AUBERGINE);
                g2.fillRect(0, 0, getWidth(), getHeight());
                // Cercles décoratifs
                g2.setColor(new Color(201, 150, 58, 30));
                g2.setStroke(new BasicStroke(1));
                g2.drawOval(getWidth()-200, -100, 400, 400);
                g2.drawOval(-80, getHeight()-150, 300, 300);
                g2.dispose();
            }
        };
        root.setOpaque(false);

        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(Theme.AUBERGINE);

        // Carte login
        JPanel card = new JPanel(null) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Theme.BLANC);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
                g2.dispose();
            }
            @Override public boolean isOpaque() { return false; }
        };
        card.setPreferredSize(new Dimension(340, 480));

        // Logo
        JLabel logo = new JLabel("Stylix");
        logo.setFont(Theme.cormorant(Font.BOLD, 40));
        logo.setForeground(Theme.AUBERGINE);
        logo.setHorizontalAlignment(SwingConstants.CENTER);
        logo.setBounds(40, 30, 260, 50);
        card.add(logo);

        JLabel sub = new JLabel("Salon de Coiffure · Douala");
        sub.setFont(Theme.dmSans(Font.PLAIN, 10));
        sub.setForeground(Theme.GRIS);
        sub.setHorizontalAlignment(SwingConstants.CENTER);
        sub.setBounds(40, 78, 260, 16);
        card.add(sub);

        // Séparateur doré
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(0xEDE4D6));
        sep.setBounds(40, 106, 260, 2);
        card.add(sep);

        // Label identifiant
        addLabel(card, "Identifiant", 40, 118, 260);
        loginField = UIFactory.input("");
        loginField.setText("gerant_principal");
        loginField.setBounds(40, 134, 260, 36);
        card.add(loginField);

        // Label mot de passe
        addLabel(card, "Mot de passe", 40, 178, 260);
        passwordField = UIFactory.passwordField();
        passwordField.setBounds(40, 194, 260, 36);
        card.add(passwordField);

        // Sélecteur de rôle
        addLabel(card, "Profil", 40, 238, 260);
        JPanel rolePanel = buildRoleSelector();
        rolePanel.setBounds(40, 254, 260, 38);
        card.add(rolePanel);

        // Bouton connexion
        JButton btnLogin = UIFactory.btnOr("Se connecter");
        btnLogin.setBounds(40, 310, 260, 44);
        card.add(btnLogin);

        // Info offline
        JLabel offline = new JLabel("Application desktop · Fonctionne hors-ligne");
        offline.setFont(Theme.dmSans(Font.PLAIN, 10));
        offline.setForeground(Theme.GRIS);
        offline.setHorizontalAlignment(SwingConstants.CENTER);
        offline.setBounds(40, 364, 260, 16);
        card.add(offline);

        // Message erreur
        JLabel erreur = new JLabel(" ");
        erreur.setFont(Theme.dmSans(Font.PLAIN, 11));
        erreur.setForeground(Theme.DANGER);
        erreur.setHorizontalAlignment(SwingConstants.CENTER);
        erreur.setBounds(40, 388, 260, 16);
        card.add(erreur);

        btnLogin.addActionListener(e -> connecter(erreur));
        passwordField.addActionListener(e -> connecter(erreur));

        wrapper.add(card);
        wrapper.setBackground(Theme.AUBERGINE);
        return wrapper;
    }

    private void addLabel(JPanel parent, String text, int x, int y, int w) {
        JLabel l = new JLabel(text);
        l.setFont(Theme.dmSans(Font.PLAIN, 10));
        l.setForeground(Theme.TEXTE_LIGHT);
        l.setBounds(x, y, w, 14);
        parent.add(l);
    }

    private JPanel buildRoleSelector() {
        JPanel p = new JPanel(new GridLayout(1, 2, 7, 0));
        p.setOpaque(false);

        roleGerant = new JToggleButton("👑  Gérant");
        roleEmploye = new JToggleButton("✂  Employé");

        styleRoleBtn(roleGerant);
        styleRoleBtn(roleEmploye);
        roleGerant.setSelected(true);
        updateRoleBtnColors();

        ButtonGroup bg = new ButtonGroup();
        bg.add(roleGerant);
        bg.add(roleEmploye);

        roleGerant.addActionListener(e -> {
            roleSelectionne = Utilisateur.Role.GERANT;
            updateRoleBtnColors();
        });
        roleEmploye.addActionListener(e -> {
            roleSelectionne = Utilisateur.Role.EMPLOYE;
            updateRoleBtnColors();
        });

        p.add(roleGerant);
        p.add(roleEmploye);
        return p;
    }

    private void styleRoleBtn(JToggleButton b) {
        b.setFont(Theme.dmSans(Font.PLAIN, 11));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setFocusPainted(false);
    }

    private void updateRoleBtnColors() {
        if (roleGerant.isSelected()) {
            roleGerant.setBackground(Theme.AUBERGINE);
            roleGerant.setForeground(Theme.OR_LIGHT);
            roleGerant.setOpaque(true);
            roleEmploye.setBackground(Theme.CREME);
            roleEmploye.setForeground(Theme.TEXTE_LIGHT);
            roleEmploye.setOpaque(true);
        } else {
            roleEmploye.setBackground(Theme.AUBERGINE);
            roleEmploye.setForeground(Theme.OR_LIGHT);
            roleEmploye.setOpaque(true);
            roleGerant.setBackground(Theme.CREME);
            roleGerant.setForeground(Theme.TEXTE_LIGHT);
            roleGerant.setOpaque(true);
        }
    }

    private void connecter(JLabel erreur) {
        String login = loginField.getText().trim();
        String mdp   = new String(passwordField.getPassword());

        // --- Authentification demo (remplacer par DAO + hash) ---
        if (login.isEmpty() || mdp.isEmpty()) {
            erreur.setText("Veuillez remplir tous les champs.");
            return;
        }

        Utilisateur u;
        if (roleSelectionne == Utilisateur.Role.GERANT) {
            u = new Utilisateur(1, login, "Mbarga", "Guy", Utilisateur.Role.GERANT);
        } else {
            u = new Utilisateur(2, login, "Kotto", "Solange", Utilisateur.Role.EMPLOYE);
        }

        Session.connecter(u);
        dispose();

        SwingUtilities.invokeLater(() -> {
            MainFrame main = new MainFrame();
            main.setVisible(true);
        });
    }
}
