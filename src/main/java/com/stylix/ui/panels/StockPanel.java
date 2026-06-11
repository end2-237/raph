package com.stylix.ui.panels;

import com.stylix.util.Theme;
import com.stylix.util.UIFactory;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;

public class StockPanel extends JPanel {

    private static final Object[][] PRODUITS = {
        {"Shampoing Lissant 500ml", "Soin",     18, 5,  80, "OK"},
        {"Mèches noires 100g",      "Tressage",  3, 10, 18, "Critique"},
        {"Masque capillaire 250ml", "Soin",     12, 4,  65, "Moyen"},
        {"Coloration Auburn N°6",   "Couleur",   2, 6,  12, "Critique"},
        {"Huile Argan 100ml",       "Soin",     24, 5,  90, "OK"},
        {"Défrisage crème fort",    "Chimique",  9, 3,  60, "Moyen"},
    };

    public StockPanel() {
        setBackground(Theme.BG);
        setLayout(new BorderLayout());
        build();
    }

    private void build() {
        add(buildTopbar(), BorderLayout.NORTH);

        JPanel body = new JPanel(new BorderLayout());
        body.setBackground(Theme.CREME);
        body.add(buildAlertBanner(), BorderLayout.NORTH);
        body.add(buildTable(), BorderLayout.CENTER);

        JScrollPane scroll = new JScrollPane(body);
        scroll.setBorder(null);
        add(scroll, BorderLayout.CENTER);
    }

    private JPanel buildTopbar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(Theme.BLANC);
        bar.setBorder(BorderFactory.createCompoundBorder(
            new MatteBorder(0, 0, 1, 0, Theme.CREME_DARK),
            new EmptyBorder(13, 22, 13, 22)
        ));
        JLabel titre = new JLabel("Inventaire produits");
        titre.setFont(Theme.cormorant(Font.BOLD, 20));
        titre.setForeground(Theme.AUBERGINE);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 7, 0));
        btns.setOpaque(false);
        btns.add(UIFactory.btnGhost("↓ Exporter"));
        JButton btnEntree = UIFactory.btnPrimary("+ Entrée stock");
        btnEntree.addActionListener(e -> showEntreeStock());
        btns.add(btnEntree);

        bar.add(titre, BorderLayout.WEST);
        bar.add(btns, BorderLayout.EAST);
        return bar;
    }

    private JPanel buildAlertBanner() {
        JPanel banner = new JPanel(new FlowLayout(FlowLayout.LEFT, 9, 9));
        banner.setBackground(new Color(0xFFF3E0));
        banner.setBorder(new MatteBorder(0, 0, 1, 0, new Color(0xF5DFB5)));

        JLabel icon = new JLabel("⚠");
        icon.setFont(Theme.dmSans(Font.PLAIN, 13));
        icon.setForeground(new Color(0x7A5010));

        JLabel msg = new JLabel("2 produits sous le seuil critique :  Mèches noires  ·  Coloration Auburn N°6");
        msg.setFont(Theme.dmSans(Font.PLAIN, 11));
        msg.setForeground(new Color(0x7A5010));

        banner.add(icon);
        banner.add(msg);
        return banner;
    }

    private JPanel buildTable() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Theme.CREME);
        p.setBorder(new EmptyBorder(12, 20, 18, 20));

        JPanel panel = UIFactory.roundPanel(Theme.BLANC, Theme.CREME_DARK);
        panel.setLayout(new BorderLayout());

        // Entête panel
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(BorderFactory.createCompoundBorder(
            new MatteBorder(0, 0, 1, 0, Theme.CREME_DARK),
            new EmptyBorder(13, 16, 13, 16)
        ));
        header.add(UIFactory.panelTitle("Produits en stock"), BorderLayout.WEST);
        JTextField search = UIFactory.input("Rechercher un produit...");
        search.setPreferredSize(new Dimension(220, 30));
        header.add(search, BorderLayout.EAST);
        panel.add(header, BorderLayout.NORTH);

        // Table
        String[] cols = {"Produit", "Catégorie", "Qté", "Seuil", "Niveau", "Statut", "Actions"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return c == 6; }
        };
        for (Object[] row : PRODUITS) {
            model.addRow(new Object[]{row[0], row[1], row[2] + " unités", row[3], row[4], row[5], "Modifier"});
        }

        JTable table = new JTable(model);
        table.setFont(Theme.dmSans(Font.PLAIN, 12));
        table.setForeground(Theme.TEXTE);
        table.setBackground(Theme.BLANC);
        table.setRowHeight(36);
        table.setShowVerticalLines(false);
        table.setGridColor(Theme.CREME_DARK);
        table.getTableHeader().setFont(Theme.dmSans(Font.PLAIN, 9));
        table.getTableHeader().setForeground(Theme.TEXTE_LIGHT);
        table.getTableHeader().setBackground(Theme.BLANC);
        table.getTableHeader().setBorder(new MatteBorder(0, 0, 1, 0, Theme.CREME_DARK));
        table.setSelectionBackground(Theme.INFO_BG);
        table.setSelectionForeground(Theme.TEXTE);

        // Renderer colonne Niveau (progress bar)
        table.getColumnModel().getColumn(4).setCellRenderer((tbl, value, isSelected, hasFocus, row, col) -> {
            int pct = (int) value;
            JProgressBar bar = new JProgressBar(0, 100);
            bar.setValue(pct);
            bar.setStringPainted(false);
            bar.setBackground(Theme.CREME_DARK);
            Color c = pct < 25 ? Theme.DANGER : (pct < 60 ? Theme.OR : Theme.SUCCESS);
            bar.setForeground(c);
            bar.setBorder(new EmptyBorder(10, 8, 10, 8));
            bar.setPreferredSize(new Dimension(80, 36));
            return bar;
        });

        // Renderer colonne Statut (badge)
        table.getColumnModel().getColumn(5).setCellRenderer((tbl, value, isSelected, hasFocus, row, col) -> {
            String s = (String) value;
            JLabel l;
            switch (s) {
                case "OK":       l = UIFactory.badgeSuccess(s);        break;
                case "Moyen":    l = UIFactory.badgeWarning(s);        break;
                case "Critique": l = UIFactory.badgeDanger("⚠ " + s); break;
                default:         l = new JLabel(s);                    break;
            }
            l.setHorizontalAlignment(SwingConstants.CENTER);
            return l;
        });

        // Renderer lignes critiques
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(JTable t, Object v,
                    boolean sel, boolean focus, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, v, sel, focus, row, col);
                String statut = (String) t.getValueAt(row, 5);
                if (!sel) c.setBackground("Critique".equals(statut) ? new Color(0xFFF8F0) : Theme.BLANC);
                setBorder(new EmptyBorder(0, 11, 0, 11));
                return c;
            }
        });

        panel.add(new JScrollPane(table) {{ setBorder(null); }}, BorderLayout.CENTER);
        p.add(panel, BorderLayout.CENTER);
        return p;
    }

    private void showEntreeStock() {
        JDialog dlg = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Entrée stock", true);
        dlg.setSize(360, 280);
        dlg.setLocationRelativeTo(this);

        JPanel p = new JPanel(new GridLayout(0, 2, 10, 10));
        p.setBorder(new EmptyBorder(20, 20, 20, 20));
        p.setBackground(Theme.CREME);

        p.add(new JLabel("Produit :"));
        JComboBox<String> prods = new JComboBox<>(new String[]{"Shampoing Lissant 500ml","Mèches noires 100g","Masque capillaire 250ml"});
        p.add(prods);
        p.add(new JLabel("Quantité reçue :"));
        p.add(UIFactory.input("0"));
        p.add(new JLabel("Fournisseur :"));
        p.add(UIFactory.input("Nom fournisseur"));
        p.add(new JLabel("Prix unitaire (FCFA) :"));
        p.add(UIFactory.input("0"));

        JButton ok = UIFactory.btnOr("Enregistrer");
        ok.addActionListener(e -> dlg.dispose());
        p.add(new JLabel());
        p.add(ok);

        dlg.setContentPane(p);
        dlg.setVisible(true);
    }
}
