package com.stylix.ui;

import com.stylix.model.Session;
import com.stylix.util.Theme;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Sidebar extends JPanel {

    public enum NavItem {
        DASHBOARD("⊞", "Tableau de bord"),
        CAISSE("◎", "Caisse"),
        AGENDA("◷", "Agenda"),
        STOCK("▦", "Stock"),
        PERSONNEL("◉", "Personnel"),
        RAPPORTS("▤", "Rapports"),
        SERVICES("◌", "Services"),
        PARAMETRES("⊙", "Paramètres");

        public final String icon;
        public final String label;
        NavItem(String icon, String label) { this.icon = icon; this.label = label; }
    }

    private NavItem activeItem = NavItem.DASHBOARD;
    private final List<NavItemButton> buttons = new ArrayList<>();
    private Consumer<NavItem> onSelect;

    public Sidebar() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Theme.AUBERGINE);
        setPreferredSize(new Dimension(196, 0));
        build();
    }

    public void setOnSelect(Consumer<NavItem> callback) { this.onSelect = callback; }

    public void setActive(NavItem item) {
        this.activeItem = item;
        buttons.forEach(b -> b.setActive(b.item == item));
    }

    private void build() {
        // Logo
        JLabel logo = new JLabel("✦  Stylix");
        logo.setFont(Theme.cormorant(Font.BOLD, 24));
        logo.setForeground(Theme.OR_LIGHT);
        logo.setBorder(new EmptyBorder(20, 18, 20, 18));
        logo.setAlignmentX(LEFT_ALIGNMENT);
        add(logo);

        // Séparateur
        add(separator());

        addSection("Principal");
        addNavBtn(NavItem.DASHBOARD);
        addNavBtn(NavItem.CAISSE);
        addNavBtn(NavItem.AGENDA);

        addSection("Gestion");
        addNavBtn(NavItem.STOCK);
        addNavBtn(NavItem.PERSONNEL);
        addNavBtn(NavItem.RAPPORTS);

        if (Session.estGerant()) {
            addSection("Système");
            addNavBtn(NavItem.SERVICES);
            addNavBtn(NavItem.PARAMETRES);
        }

        add(Box.createVerticalGlue());
        add(separator());
        add(buildUserChip());
    }

    private void addSection(String title) {
        JLabel l = new JLabel(title.toUpperCase());
        l.setFont(Theme.dmSans(Font.PLAIN, 9));
        l.setForeground(new Color(255, 255, 255, 65));
        l.setBorder(new EmptyBorder(16, 18, 6, 18));
        l.setAlignmentX(LEFT_ALIGNMENT);
        add(l);
    }

    private void addNavBtn(NavItem item) {
        NavItemButton btn = new NavItemButton(item);
        btn.setAlignmentX(LEFT_ALIGNMENT);
        btn.addActionListener(e -> {
            setActive(item);
            if (onSelect != null) onSelect.accept(item);
        });
        buttons.add(btn);
        add(btn);
    }

    private Component separator() {
        JPanel sep = new JPanel();
        sep.setBackground(new Color(255, 255, 255, 18));
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        sep.setAlignmentX(LEFT_ALIGNMENT);
        return sep;
    }

    private JPanel buildUserChip() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 9, 14));
        p.setBackground(Theme.AUBERGINE);
        p.setAlignmentX(LEFT_ALIGNMENT);

        // Avatar
        var u = Session.getUtilisateur();
        JLabel avatar = new JLabel(u != null ? u.getInitiales() : "??") {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Theme.AUBERGINE_LIGHT);
                g2.fillOval(0, 0, getWidth(), getHeight());
                g2.dispose();
                super.paintComponent(g);
            }
        };
        avatar.setPreferredSize(new Dimension(30, 30));
        avatar.setHorizontalAlignment(SwingConstants.CENTER);
        avatar.setFont(Theme.dmSans(Font.BOLD, 10));
        avatar.setForeground(Theme.OR_PALE);
        avatar.setOpaque(false);

        JPanel info = new JPanel(new GridLayout(2, 1, 0, 1));
        info.setOpaque(false);
        JLabel nom = new JLabel(u != null ? u.getNomComplet() : "Inconnu");
        nom.setFont(Theme.dmSans(Font.PLAIN, 11));
        nom.setForeground(new Color(255, 255, 255, 153));
        JLabel role = new JLabel(u != null ? (u.getRole() == com.stylix.model.Utilisateur.Role.GERANT ? "Gérant" : "Employé") : "");
        role.setFont(Theme.dmSans(Font.PLAIN, 10));
        role.setForeground(new Color(255, 255, 255, 77));
        info.add(nom);
        info.add(role);

        p.add(avatar);
        p.add(info);
        return p;
    }

    // ---- Bouton de navigation ----
    private class NavItemButton extends JButton {
        final NavItem item;
        private boolean active;

        NavItemButton(NavItem item) {
            this.item = item;
            setLayout(new FlowLayout(FlowLayout.LEFT, 18, 9));
            setContentAreaFilled(false);
            setOpaque(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));

            JLabel icon = new JLabel(item.icon);
            icon.setFont(Theme.dmSans(Font.PLAIN, 13));
            icon.setPreferredSize(new Dimension(17, 17));

            JLabel label = new JLabel(item.label);
            label.setFont(Theme.dmSans(Font.PLAIN, 12));

            add(icon);
            add(label);

            setActive(item == activeItem);
        }

        void setActive(boolean a) {
            this.active = a;
            Color c = a ? Theme.OR_LIGHT : new Color(255, 255, 255, 128);
            for (Component comp : getComponents()) {
                if (comp instanceof JLabel) ((JLabel) comp).setForeground(c);
            }
            repaint();
        }

        @Override protected void paintComponent(Graphics g) {
            if (active) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(new Color(201, 150, 58, 30));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(Theme.OR);
                g2.fillRect(getWidth()-2, 0, 2, getHeight());
                g2.dispose();
            }
            super.paintComponent(g);
        }
    }
}
