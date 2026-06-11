package com.stylix.ui.panels;

import com.stylix.util.Theme;
import com.stylix.util.UIFactory;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class PersonnelPanel extends JPanel {

    private static final Object[][] EMPLOYES = {
        {"BM", "Blaise Manga",      "Coiffeur principal · 4 ans",    "28 500", "7",  "2 850", "Actif"},
        {"SK", "Solange Kotto",     "Coiffeuse · Spécialiste tresses","35 000","4",  "3 500", "Actif"},
        {"RE", "Richard Essomba",   "Barbier · Coupes masculines",    "14 000", "5",  "1 400", "Pause"},
        {"CT", "Carine Tsama",      "Coloriste · Soins kératine",     "57 000", "3",  "5 700", "Actif"},
    };

    public PersonnelPanel() {
        setBackground(Theme.BG);
        setLayout(new BorderLayout());
        build();
    }

    private void build() {
        add(buildTopbar(), BorderLayout.NORTH);

        JPanel body = new JPanel(new GridLayout(0, 2, 10, 10));
        body.setBackground(Theme.CREME);
        body.setBorder(new EmptyBorder(14, 20, 18, 20));

        for (Object[] emp : EMPLOYES) {
            body.add(buildEmpCard(emp));
        }

        JScrollPane scroll = new JScrollPane(body);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(12);
        add(scroll, BorderLayout.CENTER);
    }

    private JPanel buildTopbar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(Theme.BLANC);
        bar.setBorder(BorderFactory.createCompoundBorder(
            new MatteBorder(0, 0, 1, 0, Theme.CREME_DARK),
            new EmptyBorder(13, 22, 13, 22)
        ));
        JLabel titre = new JLabel("Équipe & performances");
        titre.setFont(Theme.cormorant(Font.BOLD, 20));
        titre.setForeground(Theme.AUBERGINE);

        JButton btn = UIFactory.btnPrimary("+ Ajouter employé");
        btn.addActionListener(e -> showAjouterEmployeDialog());

        bar.add(titre, BorderLayout.WEST);
        bar.add(btn, BorderLayout.EAST);
        return bar;
    }

    private JPanel buildEmpCard(Object[] emp) {
        String initiales = (String) emp[0];
        String nom       = (String) emp[1];
        String poste     = (String) emp[2];
        String ca        = (String) emp[3];
        String clients   = (String) emp[4];
        String comm      = (String) emp[5];
        String statut    = (String) emp[6];

        JPanel card = UIFactory.roundPanel(Theme.BLANC, Theme.CREME_DARK);
        card.setLayout(new BorderLayout(13, 0));
        card.setBorder(new EmptyBorder(15, 15, 15, 15));

        // Avatar
        JLabel avatar = new JLabel(initiales) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, Theme.AUBERGINE_LIGHT, 0, getHeight(), Theme.AUBERGINE);
                g2.setPaint(gp);
                g2.fillOval(0, 0, getWidth(), getHeight());
                g2.dispose();
                super.paintComponent(g);
            }
        };
        avatar.setPreferredSize(new Dimension(42, 42));
        avatar.setHorizontalAlignment(SwingConstants.CENTER);
        avatar.setFont(Theme.cormorant(Font.BOLD, 17));
        avatar.setForeground(Theme.OR_PALE);
        avatar.setOpaque(false);

        JPanel info = new JPanel(new BorderLayout());
        info.setOpaque(false);

        // Ligne nom + badge statut
        JPanel topRow = new JPanel(new BorderLayout());
        topRow.setOpaque(false);
        JLabel nomLbl = new JLabel(nom);
        nomLbl.setFont(Theme.dmSans(Font.BOLD, 14));
        nomLbl.setForeground(Theme.AUBERGINE);
        JLabel badgeStatut = "Actif".equals(statut) ? UIFactory.badgeSuccess(statut) : UIFactory.badgeWarning(statut);
        topRow.add(nomLbl, BorderLayout.WEST);
        topRow.add(badgeStatut, BorderLayout.EAST);

        JLabel posteLbl = new JLabel(poste);
        posteLbl.setFont(Theme.dmSans(Font.PLAIN, 10));
        posteLbl.setForeground(Theme.GRIS);

        // Métriques
        JPanel metriques = new JPanel(new GridLayout(1, 3, 5, 0));
        metriques.setOpaque(false);
        metriques.setBorder(new EmptyBorder(8, 0, 0, 0));
        metriques.add(metriqueBlock(ca, "CA jour"));
        metriques.add(metriqueBlock(clients, "Clients"));
        metriques.add(metriqueBlockOr(comm, "Commission"));

        info.add(topRow, BorderLayout.NORTH);
        info.add(posteLbl, BorderLayout.CENTER);
        info.add(metriques, BorderLayout.SOUTH);

        card.add(avatar, BorderLayout.WEST);
        card.add(info, BorderLayout.CENTER);
        return card;
    }

    private JPanel metriqueBlock(String valeur, String label) {
        JPanel p = new JPanel(new GridLayout(2, 1, 0, 2));
        p.setBackground(Theme.CREME);
        p.setBorder(new EmptyBorder(7, 7, 7, 7));
        JLabel val = new JLabel(valeur);
        val.setFont(Theme.cormorant(Font.BOLD, 17));
        val.setForeground(Theme.AUBERGINE);
        val.setHorizontalAlignment(SwingConstants.CENTER);
        JLabel lbl = new JLabel(label.toUpperCase());
        lbl.setFont(Theme.dmSans(Font.PLAIN, 9));
        lbl.setForeground(Theme.GRIS);
        lbl.setHorizontalAlignment(SwingConstants.CENTER);
        p.add(val);
        p.add(lbl);
        return p;
    }

    private JPanel metriqueBlockOr(String valeur, String label) {
        JPanel p = metriqueBlock(valeur, label);
        for (Component c : p.getComponents()) {
            if (c instanceof JLabel) {
                JLabel l = (JLabel) c;
                if (l.getFont().getFamily().contains("Serif")) l.setForeground(Theme.OR);
            }
        }
        return p;
    }

    private void showAjouterEmployeDialog() {
        JDialog dlg = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Ajouter un employé", true);
        dlg.setSize(400, 340);
        dlg.setLocationRelativeTo(this);

        JPanel p = new JPanel(new GridLayout(0, 2, 10, 10));
        p.setBorder(new EmptyBorder(20, 20, 20, 20));
        p.setBackground(Theme.CREME);

        p.add(new JLabel("Nom :")); p.add(UIFactory.input("Nom"));
        p.add(new JLabel("Prénom :")); p.add(UIFactory.input("Prénom"));
        p.add(new JLabel("Poste :"));
        JComboBox<String> poste = new JComboBox<>(new String[]{"Coiffeur","Coiffeuse","Barbier","Coloriste","Caissier(ère)"});
        p.add(poste);
        p.add(new JLabel("Login :")); p.add(UIFactory.input("login"));
        p.add(new JLabel("Mot de passe :")); p.add(UIFactory.passwordField());

        JButton ok = UIFactory.btnOr("Enregistrer");
        ok.addActionListener(e -> dlg.dispose());
        p.add(new JLabel());
        p.add(ok);

        dlg.setContentPane(p);
        dlg.setVisible(true);
    }
}
