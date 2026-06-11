package com.stylix.ui;

import com.stylix.ui.panels.*;
import com.stylix.util.Theme;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private Sidebar sidebar;
    private JPanel contentArea;
    private CardLayout cardLayout;

    // Panels des 6 modules
    private DashboardPanel dashboardPanel;
    private CaissePanel    caissePanel;
    private AgendaPanel    agendaPanel;
    private StockPanel     stockPanel;
    private PersonnelPanel personnelPanel;
    private RapportsPanel  rapportsPanel;

    public MainFrame() {
        setTitle("Stylix — Gestion Salon de Coiffure");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1200, 720);
        setMinimumSize(new Dimension(1000, 620));
        setLocationRelativeTo(null);
        buildUI();
    }

    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Theme.BG);

        // Sidebar
        sidebar = new Sidebar();
        sidebar.setOnSelect(item -> showPanel(item));

        // Zone centrale
        cardLayout = new CardLayout();
        contentArea = new JPanel(cardLayout);
        contentArea.setBackground(Theme.BG);

        dashboardPanel = new DashboardPanel(this);
        caissePanel    = new CaissePanel();
        agendaPanel    = new AgendaPanel();
        stockPanel     = new StockPanel();
        personnelPanel = new PersonnelPanel();
        rapportsPanel  = new RapportsPanel();

        contentArea.add(dashboardPanel, Sidebar.NavItem.DASHBOARD.name());
        contentArea.add(caissePanel,    Sidebar.NavItem.CAISSE.name());
        contentArea.add(agendaPanel,    Sidebar.NavItem.AGENDA.name());
        contentArea.add(stockPanel,     Sidebar.NavItem.STOCK.name());
        contentArea.add(personnelPanel, Sidebar.NavItem.PERSONNEL.name());
        contentArea.add(rapportsPanel,  Sidebar.NavItem.RAPPORTS.name());

        root.add(sidebar, BorderLayout.WEST);
        root.add(contentArea, BorderLayout.CENTER);

        setContentPane(root);
        showPanel(Sidebar.NavItem.DASHBOARD);
    }

    public void showPanel(Sidebar.NavItem item) {
        sidebar.setActive(item);
        cardLayout.show(contentArea, item.name());
    }
}
