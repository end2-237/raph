package com.stylix.ui.panels;

import com.stylix.util.Theme;
import com.stylix.util.UIFactory;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class AgendaPanel extends JPanel {

    private static final String[] COIFFEURS = {"Blaise M.", "Solange K.", "Richard E.", "Carine T."};
    private static final String[] HEURES    = {"08:00","09:00","09:30","10:00","10:30","11:00",
                                                 "13:00","14:00","14:30","15:30","16:00","17:00"};

    public AgendaPanel() {
        setBackground(Theme.BG);
        setLayout(new BorderLayout());
        build();
    }

    private void build() {
        add(buildTopbar(), BorderLayout.NORTH);

        JPanel body = new JPanel(new BorderLayout());
        body.setBackground(Theme.CREME);
        body.setBorder(new EmptyBorder(12, 18, 16, 18));

        body.add(buildAgendaGrid(), BorderLayout.CENTER);
        body.add(buildLegende(), BorderLayout.SOUTH);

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
            new EmptyBorder(11, 22, 11, 22)
        ));

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        left.setOpaque(false);
        left.add(UIFactory.btnGhost("◀"));

        JPanel info = new JPanel(new GridLayout(2, 1));
        info.setOpaque(false);
        JLabel titre = new JLabel("Jeudi 19 mars 2026");
        titre.setFont(Theme.cormorant(Font.BOLD, 20));
        titre.setForeground(Theme.AUBERGINE);
        JLabel sub = new JLabel("Semaine 12 · 9 RDV planifiés");
        sub.setFont(Theme.dmSans(Font.PLAIN, 11));
        sub.setForeground(Theme.GRIS);
        info.add(titre);
        info.add(sub);
        left.add(info);
        left.add(UIFactory.btnGhost("▶"));

        JButton btnRdv = UIFactory.btnPrimary("+ Nouveau RDV");
        btnRdv.addActionListener(e -> showNouveauRdvDialog());

        bar.add(left, BorderLayout.WEST);
        bar.add(btnRdv, BorderLayout.EAST);
        return bar;
    }

    private JPanel buildAgendaGrid() {
        // 1 colonne heure + 4 coiffeurs
        JPanel grid = new JPanel(new GridLayout(0, 5, 0, 0));
        grid.setBackground(Theme.BLANC);
        grid.setBorder(new LineBorder(Theme.CREME_DARK));

        // En-têtes
        grid.add(headerCell(""));
        for (String c : COIFFEURS) grid.add(headerCell(c));

        // Lignes horaires avec RDV
        for (String heure : HEURES) {
            grid.add(timeCell(heure));
            grid.add(rdvCell(heure, 0));
            grid.add(rdvCell(heure, 1));
            grid.add(rdvCell(heure, 2));
            grid.add(rdvCell(heure, 3));
        }
        return grid;
    }

    private JPanel headerCell(String text) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
        p.setBackground(Theme.AUBERGINE);
        p.setBorder(new MatteBorder(0, 0, 0, 1, new Color(255,255,255,25)));
        p.setPreferredSize(new Dimension(0, 38));
        JLabel l = new JLabel(text);
        l.setFont(Theme.dmSans(Font.BOLD, 10));
        l.setForeground(new Color(255, 255, 255, 178));
        p.add(l);
        return p;
    }

    private JPanel timeCell(String heure) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.RIGHT, 7, 8));
        p.setBackground(Theme.CREME);
        p.setBorder(new MatteBorder(0, 0, 1, 1, Theme.CREME_DARK));
        p.setPreferredSize(new Dimension(54, 52));
        JLabel l = new JLabel(heure);
        l.setFont(Theme.dmSans(Font.PLAIN, 10));
        l.setForeground(Theme.GRIS);
        p.add(l);
        return p;
    }

    private JPanel rdvCell(String heure, int coiffeurIdx) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Theme.BLANC);
        p.setBorder(new MatteBorder(0, 0, 1, 1, Theme.CREME_DARK));
        p.setPreferredSize(new Dimension(0, 52));

        // Données de démonstration
        String rdv = getRdv(heure, coiffeurIdx);
        if (rdv != null) {
            String[] parts = rdv.split("\\|");
            p.add(buildRdvBlock(parts[0], parts[1], parts[2]));
        }
        return p;
    }

    private String getRdv(String heure, int coiffeurIdx) {
        switch (heure + ":" + coiffeurIdx) {
            case "09:00:0": return "Fatou M.|Coupe + soin|purple";
            case "09:00:2": return "Jean P.|Coupe homme|green";
            case "10:30:1": return "Aline D.|Tresses|purple";
            case "14:00:2": return "Rose O.|Coloration|gold";
            case "14:00:3": return "Martin K.|Coupe homme|green";
            case "15:30:0": return "Cécile T.|Coupe femme|pink";
            case "17:00:1": return "Mireille B.|Kératine|gold";
            default:        return null;
        }
    }

    private JPanel buildRdvBlock(String client, String service, String type) {
        Color bg, fg, border;
        switch (type) {
            case "gold":  bg = new Color(0xFDF3E0); fg = new Color(0x7A5010); border = Theme.OR;              break;
            case "green": bg = Theme.SUCCESS_BG;    fg = Theme.SUCCESS;       border = Theme.SUCCESS;         break;
            case "pink":  bg = Theme.DANGER_BG;     fg = Theme.DANGER;        border = new Color(0xC0392B);   break;
            default:      bg = Theme.INFO_BG;       fg = Theme.AUBERGINE;     border = Theme.AUBERGINE;       break;
        }

        JPanel block = new JPanel(new GridLayout(2, 1));
        block.setBackground(bg);
        block.setBorder(BorderFactory.createCompoundBorder(
            new MatteBorder(0, 2, 0, 0, border),
            new EmptyBorder(3, 5, 3, 5)
        ));

        JLabel c = new JLabel(client);
        c.setFont(Theme.dmSans(Font.BOLD, 10));
        c.setForeground(fg);
        JLabel s = new JLabel(service);
        s.setFont(Theme.dmSans(Font.PLAIN, 9));
        s.setForeground(fg);
        block.add(c);
        block.add(s);
        return block;
    }

    private JPanel buildLegende() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 8));
        p.setOpaque(false);
        p.setBorder(new EmptyBorder(6, 0, 0, 0));

        addLegendeItem(p, Theme.AUBERGINE, "Confirmé");
        addLegendeItem(p, Theme.OR,        "En cours");
        addLegendeItem(p, Theme.SUCCESS,   "Terminé");
        addLegendeItem(p, Theme.DANGER,    "Annulé");
        return p;
    }

    private void addLegendeItem(JPanel parent, Color color, String label) {
        JPanel item = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        item.setOpaque(false);
        JPanel dot = new JPanel();
        dot.setBackground(color);
        dot.setPreferredSize(new Dimension(10, 3));
        JLabel l = new JLabel(label);
        l.setFont(Theme.dmSans(Font.PLAIN, 10));
        l.setForeground(Theme.TEXTE_LIGHT);
        item.add(dot);
        item.add(l);
        parent.add(item);
    }

    private void showNouveauRdvDialog() {
        JDialog dlg = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Nouveau rendez-vous", true);
        dlg.setSize(380, 320);
        dlg.setLocationRelativeTo(this);

        JPanel p = new JPanel(new GridLayout(0, 2, 10, 10));
        p.setBorder(new EmptyBorder(20, 20, 20, 20));
        p.setBackground(Theme.CREME);

        p.add(new JLabel("Client :")); p.add(UIFactory.input("Nom du client"));
        p.add(new JLabel("Coiffeur :"));
        JComboBox<String> c = new JComboBox<>(COIFFEURS);
        p.add(c);
        p.add(new JLabel("Service :"));
        JComboBox<String> svc = new JComboBox<>(new String[]{"Coupe homme","Coupe femme","Tresses","Coloration","Soin kératine"});
        p.add(svc);
        p.add(new JLabel("Heure :"));
        JComboBox<String> h = new JComboBox<>(HEURES);
        p.add(h);

        JButton ok = UIFactory.btnOr("Enregistrer");
        ok.addActionListener(e -> dlg.dispose());
        p.add(new JLabel());
        p.add(ok);

        dlg.setContentPane(p);
        dlg.setVisible(true);
    }
}
