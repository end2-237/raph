package com.stylix.ui.panels;

import com.stylix.ui.MainFrame;
import com.stylix.ui.Sidebar;
import com.stylix.util.Theme;
import com.stylix.util.UIFactory;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class DashboardPanel extends JPanel {

    private final MainFrame mainFrame;

    public DashboardPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setBackground(Theme.BG);
        setLayout(new BorderLayout());
        build();
    }

    private void build() {
        add(buildTopbar(), BorderLayout.NORTH);

        JPanel body = new JPanel(new BorderLayout());
        body.setBackground(Theme.CREME);
        body.add(buildMetrics(), BorderLayout.NORTH);
        body.add(buildPanels(), BorderLayout.CENTER);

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

        JPanel left = new JPanel(new GridLayout(2, 1));
        left.setOpaque(false);
        JLabel titre = new JLabel("Tableau de bord");
        titre.setFont(Theme.cormorant(Font.BOLD, 20));
        titre.setForeground(Theme.AUBERGINE);
        JLabel date = new JLabel("Jeudi 19 mars 2026");
        date.setFont(Theme.dmSans(Font.PLAIN, 11));
        date.setForeground(Theme.GRIS);
        left.add(titre);
        left.add(date);

        JButton btnVente = UIFactory.btnPrimary("+ Nouvelle vente");
        btnVente.addActionListener(e -> mainFrame.showPanel(Sidebar.NavItem.CAISSE));

        bar.add(left, BorderLayout.WEST);
        bar.add(btnVente, BorderLayout.EAST);
        return bar;
    }

    private JPanel buildMetrics() {
        JPanel row = new JPanel(new GridLayout(1, 4, 10, 0));
        row.setBackground(Theme.BLANC);
        row.setBorder(new EmptyBorder(16, 20, 16, 20));

        row.add(metricCard("CA du jour", "87 500", "▲ +12% vs hier · FCFA", Theme.SUCCESS));
        row.add(metricCard("Clients servis", "14", "3 RDV restants", Theme.GRIS));
        row.add(metricCard("Coiffeurs actifs", "3 / 4", "1 en pause", Theme.GRIS));
        row.add(metricCardDanger("Stock critique", "2", "⚠ Réapprovisionner"));
        return row;
    }

    private JPanel metricCard(String label, String value, String sub, Color subColor) {
        JPanel p = UIFactory.roundPanel(Theme.CREME, Theme.CREME_DARK);
        p.setLayout(new GridLayout(3, 1, 0, 4));
        p.setBorder(new EmptyBorder(13, 15, 13, 15));

        JLabel lbl = new JLabel(label.toUpperCase());
        lbl.setFont(Theme.dmSans(Font.PLAIN, 9));
        lbl.setForeground(Theme.TEXTE_LIGHT);

        JLabel val = new JLabel(value);
        val.setFont(Theme.cormorant(Font.BOLD, 22));
        val.setForeground(Theme.AUBERGINE);

        JLabel s = new JLabel(sub);
        s.setFont(Theme.dmSans(Font.PLAIN, 10));
        s.setForeground(subColor);

        p.add(lbl);
        p.add(val);
        p.add(s);
        return p;
    }

    private JPanel metricCardDanger(String label, String value, String sub) {
        JPanel p = metricCard(label, value, sub, Theme.DANGER);
        // Override value color
        for (Component c : p.getComponents()) {
            if (c instanceof JLabel) {
                JLabel l = (JLabel) c;
                if (l.getFont().getFamily().contains("Serif")) l.setForeground(Theme.DANGER);
            }
        }
        return p;
    }

    private JPanel buildPanels() {
        JPanel grid = new JPanel(new GridLayout(1, 2, 12, 0));
        grid.setBackground(Theme.CREME);
        grid.setBorder(new EmptyBorder(12, 20, 18, 20));

        grid.add(buildTransactions());
        grid.add(buildRdvJour());
        return grid;
    }

    private JPanel buildTransactions() {
        JPanel outer = UIFactory.roundPanel(Theme.BLANC, Theme.CREME_DARK);
        outer.setLayout(new BorderLayout());

        // Header
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 13));
        header.setOpaque(false);
        header.setBorder(new MatteBorder(0, 0, 1, 0, Theme.CREME_DARK));
        JLabel titre = UIFactory.panelTitle("Dernières transactions");
        header.add(titre);
        header.add(UIFactory.badgeInfo("Aujourd'hui"));
        outer.add(header, BorderLayout.NORTH);

        // Table
        String[] cols = {"Client", "Service", "Coiffeur", "Montant"};
        Object[][] data = {
            {"Amina K.",  "Tresses",       "Solange",  "15 000"},
            {"Jean P.",   "Coupe homme",   "Blaise",   "3 500"},
            {"Marie N.",  "Coloration",    "Carine",   "22 000"},
            {"Paul B.",   "Coupe + barbe", "Richard",  "5 000"},
        };
        JTable table = buildTable(cols, data);
        outer.add(new JScrollPane(table) {{ setBorder(null); }}, BorderLayout.CENTER);
        return outer;
    }

    private JPanel buildRdvJour() {
        JPanel outer = UIFactory.roundPanel(Theme.BLANC, Theme.CREME_DARK);
        outer.setLayout(new BorderLayout());

        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 13));
        header.setOpaque(false);
        header.setBorder(new MatteBorder(0, 0, 1, 0, Theme.CREME_DARK));
        header.add(UIFactory.panelTitle("Rendez-vous du jour"));
        header.add(UIFactory.badgeOr("5 RDV"));
        outer.add(header, BorderLayout.NORTH);

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBackground(Theme.BLANC);
        body.setBorder(new EmptyBorder(10, 14, 10, 14));

        body.add(rdvSlot("09:00", "Fatou M.",    "Coupe + soin",  "Terminé",  "success"));
        body.add(rdvSlot("10:30", "Aline D.",    "Tresses",       "Terminé",  "success"));
        body.add(rdvSlot("14:00", "Rose O.",     "Coloration",    "En cours", "info"));
        body.add(rdvSlot("15:30", "Cécile T.",   "Coupe femme",   "Attente",  "warning"));
        body.add(rdvSlot("17:00", "Mireille B.", "Soin kératine", "Attente",  "warning"));

        outer.add(new JScrollPane(body) {{ setBorder(null); }}, BorderLayout.CENTER);
        return outer;
    }

    private JPanel rdvSlot(String heure, String client, String service, String statut, String type) {
        JPanel p = new JPanel(new BorderLayout(9, 0));
        p.setOpaque(false);
        p.setBorder(new EmptyBorder(6, 4, 6, 4));
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, 52));

        JLabel h = new JLabel(heure);
        h.setFont(Theme.dmSans(Font.BOLD, 10));
        h.setForeground(Theme.AUBERGINE);
        h.setPreferredSize(new Dimension(40, 30));

        JPanel info = new JPanel(new GridLayout(2, 1));
        info.setOpaque(false);
        JLabel clt = new JLabel(client);
        clt.setFont(Theme.dmSans(Font.BOLD, 12));
        clt.setForeground(Theme.TEXTE);
        JLabel svc = new JLabel(service);
        svc.setFont(Theme.dmSans(Font.PLAIN, 10));
        svc.setForeground(Theme.GRIS);
        info.add(clt);
        info.add(svc);

        JLabel badge;
        switch (type) {
            case "success": badge = UIFactory.badgeSuccess(statut); break;
            case "warning": badge = UIFactory.badgeWarning(statut); break;
            case "info":    badge = UIFactory.badgeInfo(statut);    break;
            default:        badge = UIFactory.badgeOr(statut);      break;
        }

        p.add(h, BorderLayout.WEST);
        p.add(info, BorderLayout.CENTER);
        p.add(badge, BorderLayout.EAST);
        return p;
    }

    private JTable buildTable(String[] cols, Object[][] data) {
        JTable t = new JTable(data, cols) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        t.setFont(Theme.dmSans(Font.PLAIN, 12));
        t.setForeground(Theme.TEXTE);
        t.setBackground(Theme.BLANC);
        t.setRowHeight(32);
        t.setShowVerticalLines(false);
        t.setGridColor(Theme.CREME_DARK);
        t.getTableHeader().setFont(Theme.dmSans(Font.PLAIN, 9));
        t.getTableHeader().setForeground(Theme.TEXTE_LIGHT);
        t.getTableHeader().setBackground(Theme.BLANC);
        t.getTableHeader().setBorder(new MatteBorder(0, 0, 1, 0, Theme.CREME_DARK));
        t.setSelectionBackground(Theme.INFO_BG);
        t.setSelectionForeground(Theme.TEXTE);

        // Colorer colonne montant en vert
        t.getColumnModel().getColumn(3).setCellRenderer((tbl, value, isSelected, hasFocus, row, col) -> {
            JLabel l = new JLabel(value + " FCFA");
            l.setFont(Theme.dmSans(Font.BOLD, 12));
            l.setForeground(Theme.SUCCESS);
            l.setBorder(new EmptyBorder(0, 11, 0, 11));
            return l;
        });
        return t;
    }
}
