package com.stylix.ui.panels;

import com.stylix.util.Theme;
import com.stylix.util.UIFactory;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class RapportsPanel extends JPanel {

    private static final int[] WEEK_VALUES = {408, 485, 355, 435, 141};
    private static final String[] WEEK_LABELS = {"S1", "S2", "S3", "S4", "S5*"};
    private static final int HIGHLIGHT_WEEK = 3;

    private static final String[][] TOP_SERVICES = {
        {"1", "Tresses",       "85", "85"},
        {"2", "Coupe homme",   "63", "70"},
        {"3", "Coloration",    "41", "52"},
        {"4", "Soin kératine", "29", "36"},
    };

    public RapportsPanel() {
        setBackground(Theme.BG);
        setLayout(new BorderLayout());
        build();
    }

    private void build() {
        add(buildTopbar(), BorderLayout.NORTH);

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBackground(Theme.CREME);
        body.setBorder(new EmptyBorder(14, 20, 18, 20));

        body.add(buildKpis());
        body.add(Box.createVerticalStrut(12));
        body.add(buildRow2());
        body.add(Box.createVerticalStrut(12));
        body.add(buildCloture());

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
        JLabel titre = new JLabel("Rapports — Mars 2026");
        titre.setFont(Theme.cormorant(Font.BOLD, 20));
        titre.setForeground(Theme.AUBERGINE);
        JLabel sub = new JLabel("Période : 1 – 19 mars 2026");
        sub.setFont(Theme.dmSans(Font.PLAIN, 11));
        sub.setForeground(Theme.GRIS);
        left.add(titre);
        left.add(sub);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 7, 0));
        btns.setOpaque(false);
        JComboBox<String> periode = new JComboBox<>(new String[]{"Mars 2026", "Février 2026", "Janvier 2026"});
        periode.setFont(Theme.dmSans(Font.PLAIN, 11));
        btns.add(periode);
        btns.add(UIFactory.btnGhost("↓ Export PDF"));
        btns.add(UIFactory.btnPrimary("Clôture de caisse"));

        bar.add(left, BorderLayout.WEST);
        bar.add(btns, BorderLayout.EAST);
        return bar;
    }

    private JPanel buildKpis() {
        JPanel outer = UIFactory.roundPanel(Theme.BLANC, Theme.CREME_DARK);
        outer.setLayout(new GridLayout(1, 4));
        outer.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));

        outer.add(kpiBlock("1 824 500", "CA mensuel (FCFA)"));
        outer.add(kpiBlock("287", "Clients servis"));
        outer.add(kpiBlock("6 352", "Panier moyen (FCFA)"));
        outer.add(kpiBlockLast("96%", "Taux de satisfaction"));
        return outer;
    }

    private JPanel kpiBlock(String val, String lbl) {
        JPanel p = new JPanel(new GridLayout(2, 1, 0, 4));
        p.setOpaque(false);
        p.setBorder(BorderFactory.createCompoundBorder(
            new MatteBorder(0, 0, 0, 1, Theme.CREME_DARK),
            new EmptyBorder(14, 14, 14, 14)
        ));
        JLabel v = new JLabel(val);
        v.setFont(Theme.cormorant(Font.BOLD, 28));
        v.setForeground(Theme.AUBERGINE);
        v.setHorizontalAlignment(SwingConstants.CENTER);
        JLabel l = new JLabel(lbl.toUpperCase());
        l.setFont(Theme.dmSans(Font.PLAIN, 9));
        l.setForeground(Theme.GRIS);
        l.setHorizontalAlignment(SwingConstants.CENTER);
        p.add(v);
        p.add(l);
        return p;
    }

    private JPanel kpiBlockLast(String val, String lbl) {
        JPanel p = kpiBlock(val, lbl);
        p.setBorder(new EmptyBorder(14, 14, 14, 14));
        return p;
    }

    private JPanel buildRow2() {
        JPanel row = new JPanel(new GridLayout(1, 2, 11, 0));
        row.setOpaque(false);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));

        row.add(buildBarChart());
        row.add(buildTopServices());
        return row;
    }

    private JPanel buildBarChart() {
        JPanel outer = UIFactory.roundPanel(Theme.BLANC, Theme.CREME_DARK);
        outer.setLayout(new BorderLayout());

        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 13));
        header.setOpaque(false);
        header.setBorder(new MatteBorder(0, 0, 1, 0, Theme.CREME_DARK));
        header.add(UIFactory.panelTitle("CA par semaine — Mars"));
        outer.add(header, BorderLayout.NORTH);

        // Chart custom
        JPanel chart = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int n = WEEK_VALUES.length;
                int maxVal = 500;
                int chartH = getHeight() - 30;
                int barW = (getWidth() - 40) / n;
                int startX = 20;

                for (int i = 0; i < n; i++) {
                    int barH = (int) ((double) WEEK_VALUES[i] / maxVal * chartH);
                    int x = startX + i * barW + barW / 4;
                    int y = chartH - barH;
                    int w = barW / 2;

                    g2.setColor(i == HIGHLIGHT_WEEK ? Theme.OR : new Color(Theme.AUBERGINE.getRed(), Theme.AUBERGINE.getGreen(), Theme.AUBERGINE.getBlue(), 165));
                    g2.fillRoundRect(x, y, w, barH, 4, 4);

                    g2.setColor(Theme.GRIS);
                    g2.setFont(Theme.dmSans(Font.PLAIN, 9));
                    FontMetrics fm = g2.getFontMetrics();
                    String lbl = WEEK_LABELS[i];
                    g2.drawString(lbl, x + (w - fm.stringWidth(lbl)) / 2, getHeight() - 6);
                }
                g2.dispose();
            }
        };
        chart.setBackground(Theme.BLANC);
        chart.setPreferredSize(new Dimension(0, 140));
        chart.setBorder(new EmptyBorder(12, 10, 12, 10));
        outer.add(chart, BorderLayout.CENTER);
        return outer;
    }

    private JPanel buildTopServices() {
        JPanel outer = UIFactory.roundPanel(Theme.BLANC, Theme.CREME_DARK);
        outer.setLayout(new BorderLayout());

        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 13));
        header.setOpaque(false);
        header.setBorder(new MatteBorder(0, 0, 1, 0, Theme.CREME_DARK));
        header.add(UIFactory.panelTitle("Top services du mois"));
        outer.add(header, BorderLayout.NORTH);

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBackground(Theme.BLANC);
        body.setBorder(new EmptyBorder(10, 14, 10, 14));

        for (String[] s : TOP_SERVICES) {
            body.add(buildServiceRow(s[0], s[1], s[2], Integer.parseInt(s[3])));
            body.add(Box.createVerticalStrut(7));
        }

        outer.add(body, BorderLayout.CENTER);
        return outer;
    }

    private JPanel buildServiceRow(String rang, String nom, String count, int pct) {
        JPanel p = new JPanel(new BorderLayout(9, 0));
        p.setOpaque(false);
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));

        JLabel r = new JLabel(rang);
        r.setFont(Theme.cormorant(Font.BOLD, 13));
        r.setForeground(rang.equals("1") ? Theme.OR : Theme.AUBERGINE_LIGHT);
        r.setPreferredSize(new Dimension(18, 30));
        r.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel center = new JPanel(new GridLayout(2, 1, 0, 2));
        center.setOpaque(false);
        JLabel n = new JLabel(nom);
        n.setFont(Theme.dmSans(Font.PLAIN, 12));
        n.setForeground(Theme.TEXTE);

        JProgressBar bar = new JProgressBar(0, 100);
        bar.setValue(pct);
        bar.setStringPainted(false);
        bar.setBackground(Theme.CREME_DARK);
        bar.setForeground(Theme.AUBERGINE);
        bar.setBorderPainted(false);
        bar.setPreferredSize(new Dimension(0, 4));

        center.add(n);
        center.add(bar);

        JLabel cnt = new JLabel(count);
        cnt.setFont(Theme.dmSans(Font.BOLD, 12));
        cnt.setForeground(Theme.AUBERGINE);
        cnt.setPreferredSize(new Dimension(30, 30));
        cnt.setHorizontalAlignment(SwingConstants.RIGHT);

        p.add(r, BorderLayout.WEST);
        p.add(center, BorderLayout.CENTER);
        p.add(cnt, BorderLayout.EAST);
        return p;
    }

    private JPanel buildCloture() {
        JPanel outer = UIFactory.roundPanel(Theme.BLANC, Theme.CREME_DARK);
        outer.setLayout(new BorderLayout());
        outer.setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(BorderFactory.createCompoundBorder(
            new MatteBorder(0, 0, 1, 0, Theme.CREME_DARK),
            new EmptyBorder(13, 16, 13, 16)
        ));
        header.add(UIFactory.panelTitle("Clôture de caisse — Jeudi 19 mars 2026"), BorderLayout.WEST);
        header.add(UIFactory.badgeSuccess("Journée en cours"), BorderLayout.EAST);
        outer.add(header, BorderLayout.NORTH);

        JPanel modes = new JPanel(new GridLayout(1, 3));
        modes.setOpaque(false);
        modes.add(clotureBlock("Total espèces",   "45 500 FCFA", true));
        modes.add(clotureBlock("Mobile Money",     "32 000 FCFA", true));
        modes.add(clotureBlock("Carte bancaire",   "10 000 FCFA", false));
        outer.add(modes, BorderLayout.CENTER);
        return outer;
    }

    private JPanel clotureBlock(String label, String val, boolean withBorder) {
        JPanel p = new JPanel(new GridLayout(2, 1, 0, 4));
        p.setOpaque(false);
        p.setBorder(BorderFactory.createCompoundBorder(
            withBorder ? new MatteBorder(0, 0, 0, 1, Theme.CREME_DARK) : BorderFactory.createEmptyBorder(),
            new EmptyBorder(14, 16, 14, 16)
        ));

        JLabel lbl = new JLabel(label.toUpperCase());
        lbl.setFont(Theme.dmSans(Font.PLAIN, 9));
        lbl.setForeground(Theme.TEXTE_LIGHT);

        JLabel v = new JLabel(val);
        v.setFont(Theme.cormorant(Font.BOLD, 20));
        v.setForeground(Theme.AUBERGINE);

        p.add(lbl);
        p.add(v);
        return p;
    }
}
