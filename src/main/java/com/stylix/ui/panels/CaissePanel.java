package com.stylix.ui.panels;

import com.stylix.util.Theme;
import com.stylix.util.UIFactory;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class CaissePanel extends JPanel {

    private static final String[][] SERVICES = {
        {"Coupe homme",    "3 500",  "Coupes"},
        {"Coupe femme",    "5 000",  "Coupes"},
        {"Coupe enfant",   "2 500",  "Coupes"},
        {"Coupe + barbe",  "5 000",  "Coupes"},
        {"Tresses",        "15 000", "Coiffures"},
        {"Chignons",       "10 000", "Coiffures"},
        {"Défrisage",      "12 000", "Coiffures"},
        {"Coloration",     "22 000", "Soins"},
        {"Soin kératine",  "35 000", "Soins"},
    };

    private final List<CartItem> panier = new ArrayList<>();
    private JPanel cartPanel;
    private JLabel totalLabel;
    private JSpinner remiseSpinner;
    private String modeSelected = "Espèces";

    public CaissePanel() {
        setBackground(Theme.BG);
        setLayout(new BorderLayout());
        build();
    }

    private void build() {
        add(buildTopbar(), BorderLayout.NORTH);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        split.setDividerSize(1);
        split.setDividerLocation(650);
        split.setBorder(null);
        split.setResizeWeight(0.65);
        split.setLeftComponent(buildCatalogue());
        split.setRightComponent(buildPanier());

        add(split, BorderLayout.CENTER);
    }

    private JPanel buildTopbar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(Theme.BLANC);
        bar.setBorder(BorderFactory.createCompoundBorder(
            new MatteBorder(0, 0, 1, 0, Theme.CREME_DARK),
            new EmptyBorder(13, 22, 13, 22)
        ));
        JLabel titre = new JLabel("Nouvelle vente");
        titre.setFont(Theme.cormorant(Font.BOLD, 20));
        titre.setForeground(Theme.AUBERGINE);
        JButton annuler = UIFactory.btnGhost("Annuler");
        annuler.addActionListener(e -> {
            panier.clear();
            refreshCart();
        });
        bar.add(titre, BorderLayout.WEST);
        bar.add(annuler, BorderLayout.EAST);
        return bar;
    }

    private JPanel buildCatalogue() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Theme.CREME);
        p.setBorder(new MatteBorder(0, 0, 0, 1, Theme.CREME_DARK));

        // Filtres
        JPanel filtres = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 12));
        filtres.setBackground(Theme.CREME);
        filtres.setBorder(new EmptyBorder(0, 16, 0, 16));
        String[] cats = {"Tous", "Coupes", "Soins", "Coiffures", "Produits"};
        ButtonGroup bg = new ButtonGroup();
        for (String cat : cats) {
            JToggleButton btn = new JToggleButton(cat);
            btn.setFont(Theme.dmSans(Font.PLAIN, 11));
            btn.setFocusPainted(false);
            btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            if (cat.equals("Tous")) {
                btn.setSelected(true);
                btn.setBackground(Theme.AUBERGINE);
                btn.setForeground(Theme.OR_LIGHT);
                btn.setOpaque(true);
            } else {
                btn.setBackground(Theme.BLANC);
                btn.setForeground(Theme.TEXTE_LIGHT);
                btn.setOpaque(true);
                btn.setBorder(new LineBorder(Theme.CREME_DARK));
            }
            bg.add(btn);
            filtres.add(btn);
        }
        p.add(filtres, BorderLayout.NORTH);

        // Grille services
        JPanel grid = new JPanel(new GridLayout(0, 3, 7, 7));
        grid.setBackground(Theme.CREME);
        grid.setBorder(new EmptyBorder(10, 16, 16, 16));

        for (String[] svc : SERVICES) {
            grid.add(buildServiceTile(svc[0], svc[1]));
        }

        JScrollPane scroll = new JScrollPane(grid);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(12);
        p.add(scroll, BorderLayout.CENTER);
        return p;
    }

    private JPanel buildServiceTile(String nom, String prix) {
        JPanel tile = UIFactory.roundPanel(Theme.CREME, Theme.CREME_DARK);
        tile.setLayout(new GridLayout(2, 1, 0, 3));
        tile.setBorder(new EmptyBorder(9, 11, 9, 11));
        tile.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel n = new JLabel(nom);
        n.setFont(Theme.dmSans(Font.BOLD, 12));
        n.setForeground(Theme.TEXTE);

        JLabel p = new JLabel(prix + " FCFA");
        p.setFont(Theme.dmSans(Font.BOLD, 12));
        p.setForeground(Theme.OR);

        tile.add(n);
        tile.add(p);

        tile.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseClicked(java.awt.event.MouseEvent e) {
                panier.add(new CartItem(nom, Integer.parseInt(prix.replace(" ", ""))));
                refreshCart();
            }
            @Override public void mouseEntered(java.awt.event.MouseEvent e) {
                tile.setBackground(new Color(0xFDF8F0));
                tile.repaint();
            }
            @Override public void mouseExited(java.awt.event.MouseEvent e) {
                tile.setBackground(Theme.CREME);
                tile.repaint();
            }
        });
        return tile;
    }

    private JPanel buildPanier() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Theme.BLANC);

        JPanel inner = new JPanel();
        inner.setLayout(new BoxLayout(inner, BoxLayout.Y_AXIS));
        inner.setBackground(Theme.BLANC);
        inner.setBorder(new EmptyBorder(14, 14, 14, 14));

        // Client
        inner.add(buildFieldRow("Client", "Amina Keba"));

        // Coiffeur
        inner.add(Box.createVerticalStrut(8));
        JLabel coiffeurLbl = new JLabel("Coiffeur assigné");
        coiffeurLbl.setFont(Theme.dmSans(Font.PLAIN, 10));
        coiffeurLbl.setForeground(Theme.TEXTE_LIGHT);
        coiffeurLbl.setAlignmentX(LEFT_ALIGNMENT);
        inner.add(coiffeurLbl);
        inner.add(Box.createVerticalStrut(4));
        JComboBox<String> coiffeurs = new JComboBox<>(new String[]{"Solange Kotto", "Blaise Manga", "Richard Essomba", "Carine Tsama"});
        coiffeurs.setFont(Theme.dmSans(Font.PLAIN, 12));
        coiffeurs.setBackground(Theme.CREME);
        coiffeurs.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        coiffeurs.setAlignmentX(LEFT_ALIGNMENT);
        inner.add(coiffeurs);

        // Panier titre
        inner.add(Box.createVerticalStrut(12));
        JLabel panierTitre = new JLabel("Panier");
        panierTitre.setFont(Theme.cormorant(Font.BOLD, 15));
        panierTitre.setForeground(Theme.AUBERGINE);
        panierTitre.setAlignmentX(LEFT_ALIGNMENT);
        inner.add(panierTitre);
        inner.add(Box.createVerticalStrut(7));

        cartPanel = new JPanel();
        cartPanel.setLayout(new BoxLayout(cartPanel, BoxLayout.Y_AXIS));
        cartPanel.setBackground(Theme.BLANC);
        cartPanel.setAlignmentX(LEFT_ALIGNMENT);
        inner.add(cartPanel);

        // Total / remise
        inner.add(Box.createVerticalStrut(8));
        JSeparator sep = UIFactory.separator();
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        sep.setAlignmentX(LEFT_ALIGNMENT);
        inner.add(sep);
        inner.add(Box.createVerticalStrut(8));

        JPanel totRow = new JPanel(new GridLayout(3, 2, 0, 4));
        totRow.setOpaque(false);
        totRow.setAlignmentX(LEFT_ALIGNMENT);
        totRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));

        JLabel stLbl = new JLabel("Sous-total");
        stLbl.setFont(Theme.dmSans(Font.PLAIN, 11));
        stLbl.setForeground(Theme.GRIS);
        JLabel stVal = new JLabel("0 FCFA");
        stVal.setFont(Theme.dmSans(Font.PLAIN, 11));
        stVal.setForeground(Theme.GRIS);
        stVal.setHorizontalAlignment(SwingConstants.RIGHT);

        JLabel remLbl = new JLabel("Remise promo");
        remLbl.setFont(Theme.dmSans(Font.PLAIN, 11));
        remLbl.setForeground(Theme.GRIS);
        remiseSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 100, 5));
        remiseSpinner.setFont(Theme.dmSans(Font.PLAIN, 11));

        totalLabel = new JLabel("Total  0 FCFA");
        totalLabel.setFont(Theme.cormorant(Font.BOLD, 19));
        totalLabel.setForeground(Theme.AUBERGINE);

        totRow.add(stLbl); totRow.add(stVal);
        totRow.add(remLbl); totRow.add(remiseSpinner);
        totRow.add(totalLabel); totRow.add(new JLabel());
        inner.add(totRow);

        // Mode paiement
        inner.add(Box.createVerticalStrut(10));
        JLabel modeLbl = new JLabel("Mode de paiement");
        modeLbl.setFont(Theme.dmSans(Font.PLAIN, 10));
        modeLbl.setForeground(Theme.TEXTE_LIGHT);
        modeLbl.setAlignmentX(LEFT_ALIGNMENT);
        inner.add(modeLbl);
        inner.add(Box.createVerticalStrut(5));

        JPanel modePanel = new JPanel(new GridLayout(1, 3, 5, 0));
        modePanel.setOpaque(false);
        modePanel.setAlignmentX(LEFT_ALIGNMENT);
        modePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        ButtonGroup modeBg = new ButtonGroup();
        for (String mode : new String[]{"Espèces", "Carte", "Mobile"}) {
            JToggleButton btn = new JToggleButton(mode);
            btn.setFont(Theme.dmSans(Font.PLAIN, 11));
            btn.setFocusPainted(false);
            btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            if (mode.equals("Espèces")) {
                btn.setSelected(true);
                btn.setBackground(Theme.INFO_BG);
                btn.setForeground(Theme.AUBERGINE);
                btn.setOpaque(true);
            } else {
                btn.setBackground(Theme.BLANC);
                btn.setForeground(Theme.TEXTE_LIGHT);
                btn.setOpaque(true);
                btn.setBorder(new LineBorder(Theme.CREME_DARK));
            }
            btn.addActionListener(e -> modeSelected = mode);
            modeBg.add(btn);
            modePanel.add(btn);
        }
        inner.add(modePanel);

        // Bouton valider
        inner.add(Box.createVerticalStrut(10));
        JButton valider = UIFactory.btnOr("Valider l'encaissement");
        valider.setAlignmentX(LEFT_ALIGNMENT);
        valider.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        valider.addActionListener(e -> validerVente());
        inner.add(valider);

        p.add(inner, BorderLayout.CENTER);
        refreshCart();
        return p;
    }

    private JPanel buildFieldRow(String label, String value) {
        JPanel p = new JPanel(new GridLayout(2, 1, 0, 4));
        p.setOpaque(false);
        p.setAlignmentX(LEFT_ALIGNMENT);
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, 56));
        JLabel lbl = new JLabel(label);
        lbl.setFont(Theme.dmSans(Font.PLAIN, 10));
        lbl.setForeground(Theme.TEXTE_LIGHT);
        JTextField tf = UIFactory.input(value);
        tf.setText(value);
        p.add(lbl);
        p.add(tf);
        return p;
    }

    private void refreshCart() {
        cartPanel.removeAll();
        int sousTotal = 0;
        for (CartItem item : panier) {
            sousTotal += item.prix;
            cartPanel.add(buildCartItemRow(item));
        }
        if (panier.isEmpty()) {
            JLabel empty = new JLabel("Cliquez sur un service pour l'ajouter");
            empty.setFont(Theme.dmSans(Font.PLAIN, 11));
            empty.setForeground(Theme.GRIS);
            empty.setBorder(new EmptyBorder(8, 0, 8, 0));
            empty.setAlignmentX(LEFT_ALIGNMENT);
            cartPanel.add(empty);
        }
        int remise = (Integer) remiseSpinner.getValue();
        int total  = sousTotal - (sousTotal * remise / 100);
        totalLabel.setText("Total  " + String.format("%,d", total).replace(',', ' ') + " FCFA");
        cartPanel.revalidate();
        cartPanel.repaint();
    }

    private JPanel buildCartItemRow(CartItem item) {
        JPanel row = new JPanel(new BorderLayout(7, 0));
        row.setOpaque(false);
        row.setBorder(new MatteBorder(0, 0, 1, 0, Theme.CREME_DARK));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        row.setAlignmentX(LEFT_ALIGNMENT);

        JPanel info = new JPanel(new GridLayout(2, 1));
        info.setOpaque(false);
        JLabel nom = new JLabel(item.nom);
        nom.setFont(Theme.dmSans(Font.BOLD, 12));
        nom.setForeground(Theme.TEXTE);
        JLabel prix = new JLabel("x1 · " + String.format("%,d", item.prix).replace(',', ' ') + " FCFA");
        prix.setFont(Theme.dmSans(Font.PLAIN, 10));
        prix.setForeground(Theme.GRIS);
        info.add(nom);
        info.add(prix);

        JLabel montant = new JLabel(String.format("%,d", item.prix).replace(',', ' '));
        montant.setFont(Theme.dmSans(Font.BOLD, 12));
        montant.setForeground(Theme.AUBERGINE);

        JButton remove = new JButton("×");
        remove.setFont(Theme.dmSans(Font.PLAIN, 15));
        remove.setForeground(Theme.GRIS);
        remove.setBorderPainted(false);
        remove.setContentAreaFilled(false);
        remove.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        remove.addActionListener(e -> { panier.remove(item); refreshCart(); });

        row.add(info, BorderLayout.CENTER);
        row.add(montant, BorderLayout.EAST);
        row.add(remove, BorderLayout.AFTER_LAST_LINE);
        return row;
    }

    private void validerVente() {
        if (panier.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Le panier est vide.", "Avertissement", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int total = panier.stream().mapToInt(i -> i.prix).sum();
        int remise = (Integer) remiseSpinner.getValue();
        int net = total - (total * remise / 100);
        String msg = String.format("Vente enregistrée !%n%nTotal : %,d FCFA%nMode : %s",
            net, modeSelected);
        JOptionPane.showMessageDialog(this, msg.replace(',', ' '), "Encaissement validé", JOptionPane.INFORMATION_MESSAGE);
        panier.clear();
        remiseSpinner.setValue(0);
        refreshCart();
    }

    private static class CartItem {
        String nom;
        int    prix;
        CartItem(String n, int p) { nom = n; prix = p; }
    }
}
