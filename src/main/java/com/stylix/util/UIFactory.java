package com.stylix.util;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;

public class UIFactory {

    // ---- Bouton primaire (aubergine / or) ----
    public static JButton btnPrimary(String text) {
        JButton b = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isPressed() ? Theme.AUBERGINE_MID : Theme.AUBERGINE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        b.setFont(Theme.dmSans(Font.PLAIN, 12));
        b.setForeground(Theme.OR_LIGHT);
        b.setContentAreaFilled(false);
        b.setOpaque(false);
        b.setBorderPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setBorder(new EmptyBorder(8, 16, 8, 16));
        return b;
    }

    // ---- Bouton ghost ----
    public static JButton btnGhost(String text) {
        JButton b = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isPressed() ? Theme.CREME_DARK : Theme.BLANC);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.setColor(Theme.CREME_DARK);
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        b.setFont(Theme.dmSans(Font.PLAIN, 12));
        b.setForeground(Theme.AUBERGINE);
        b.setContentAreaFilled(false);
        b.setOpaque(false);
        b.setBorderPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setBorder(new EmptyBorder(8, 16, 8, 16));
        return b;
    }

    // ---- Bouton OR (validation) ----
    public static JButton btnOr(String text) {
        JButton b = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isPressed() ? Theme.OR.darker() : Theme.OR);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        b.setFont(Theme.cormorant(Font.BOLD, 15));
        b.setForeground(Color.WHITE);
        b.setContentAreaFilled(false);
        b.setOpaque(false);
        b.setBorderPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setBorder(new EmptyBorder(11, 24, 11, 24));
        return b;
    }

    // ---- Input stylisé ----
    public static JTextField input(String placeholder) {
        JTextField f = new JTextField(placeholder);
        f.setFont(Theme.dmSans(Font.PLAIN, 12));
        f.setForeground(Theme.TEXTE);
        f.setBackground(Theme.CREME);
        f.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(Theme.CREME_DARK, 1, true),
            new EmptyBorder(8, 11, 8, 11)
        ));
        return f;
    }

    // ---- Password field ----
    public static JPasswordField passwordField() {
        JPasswordField f = new JPasswordField();
        f.setFont(Theme.dmSans(Font.PLAIN, 12));
        f.setForeground(Theme.TEXTE);
        f.setBackground(Theme.CREME);
        f.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(Theme.CREME_DARK, 1, true),
            new EmptyBorder(8, 11, 8, 11)
        ));
        return f;
    }

    // ---- Label titre panel ----
    public static JLabel panelTitle(String text) {
        JLabel l = new JLabel(text);
        l.setFont(Theme.cormorant(Font.BOLD, 15));
        l.setForeground(Theme.AUBERGINE);
        return l;
    }

    // ---- Label section sidebar ----
    public static JLabel sidebarSection(String text) {
        JLabel l = new JLabel(text.toUpperCase());
        l.setFont(Theme.dmSans(Font.PLAIN, 9));
        l.setForeground(new Color(255,255,255,65));
        l.setBorder(new EmptyBorder(18, 18, 7, 18));
        return l;
    }

    // ---- Badge coloré ----
    public static JLabel badge(String text, Color bg, Color fg) {
        JLabel l = new JLabel(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        l.setFont(Theme.dmSans(Font.BOLD, 10));
        l.setForeground(fg);
        l.setOpaque(false);
        l.setBorder(new EmptyBorder(2, 8, 2, 8));
        return l;
    }

    public static JLabel badgeSuccess(String text) {
        return badge(text, Theme.SUCCESS_BG, Theme.SUCCESS);
    }
    public static JLabel badgeWarning(String text) {
        return badge(text, Theme.WARNING_BG, Theme.WARNING);
    }
    public static JLabel badgeDanger(String text) {
        return badge(text, Theme.DANGER_BG, Theme.DANGER);
    }
    public static JLabel badgeInfo(String text) {
        return badge(text, Theme.INFO_BG, Theme.INFO);
    }
    public static JLabel badgeOr(String text) {
        return badge(text, new Color(0xFDF3E0), new Color(0x7A5010));
    }

    // ---- Card panel arrondi ----
    public static JPanel card(Color bg) {
        JPanel p = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
            }
        };
        p.setOpaque(false);
        return p;
    }

    // ---- Panel avec bordure arrondie ----
    public static JPanel roundPanel(Color bg, Color border) {
        JPanel p = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.setColor(border);
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 10, 10);
                g2.dispose();
            }
        };
        p.setOpaque(false);
        return p;
    }

    // ---- Séparateur ----
    public static JSeparator separator() {
        JSeparator sep = new JSeparator();
        sep.setForeground(Theme.CREME_DARK);
        return sep;
    }
}
