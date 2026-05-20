package com.groupesan.project.java.scrumsimulator.mainpackage.ui.panels;

import com.groupesan.project.java.scrumsimulator.mainpackage.ui.widgets.BaseComponent;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

public class VariantSimulationUI extends JFrame implements BaseComponent {

    private JPanel mainPanel;
    private CardLayout cardLayout;
    private JButton activeBtn = null;

    private static final Color HEADER_BG  = new Color(44, 62, 80);
    private static final Color TAB_DEFAULT = new Color(60, 80, 100);
    private static final Color TAB_ACTIVE  = new Color(52, 152, 219);

    public VariantSimulationUI() {
        init();
    }

    @Override
    public void init() {
        setTitle("Variant Simulation UI");
        setSize(700, 460);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HEADER_BG);
        header.setBorder(new EmptyBorder(12, 16, 0, 16));

        JLabel title = new JLabel("Simulation Role Views");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        header.add(title, BorderLayout.NORTH);

        // Tab bar
        JPanel tabBar = new JPanel(new GridLayout(1, 4, 2, 0));
        tabBar.setBackground(HEADER_BG);
        tabBar.setBorder(new EmptyBorder(10, 0, 0, 0));

        String[] roles = {"Product Owner", "Scrum Master", "Developer", "Chicken"};

        cardLayout = new CardLayout();
        mainPanel  = new JPanel(cardLayout);
        mainPanel.setBackground(new Color(245, 246, 250));

        for (String role : roles) {
            JButton tab = buildTab(role);
            tabBar.add(tab);
            mainPanel.add(buildRolePanel(role), role);
        }

        header.add(tabBar, BorderLayout.SOUTH);

        setLayout(new BorderLayout());
        add(header, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);

        // show first tab by default
        cardLayout.show(mainPanel, "Product Owner");
    }

    private JButton buildTab(String role) {
        JButton btn = new JButton(role);
        btn.setBackground(TAB_DEFAULT);
        btn.setForeground(Color.WHITE);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.PLAIN, 13));
        btn.setBorder(new EmptyBorder(8, 10, 8, 10));
        btn.addActionListener(e -> {
            cardLayout.show(mainPanel, role);
            if (activeBtn != null) activeBtn.setBackground(TAB_DEFAULT);
            btn.setBackground(TAB_ACTIVE);
            activeBtn = btn;
        });
        if (role.equals("Product Owner")) {
            btn.setBackground(TAB_ACTIVE);
            activeBtn = btn;
        }
        return btn;
    }

    private JPanel buildRolePanel(String role) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245, 246, 250));
        panel.setBorder(new EmptyBorder(24, 24, 24, 24));

        // Role title card
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            new EmptyBorder(20, 24, 20, 24)));

        JLabel roleTitle = new JLabel(role + " View");
        roleTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        roleTitle.setForeground(new Color(44, 62, 80));

        JLabel roleDesc = new JLabel("<html>" + getRoleDescription(role) + "</html>");
        roleDesc.setFont(new Font("SansSerif", Font.PLAIN, 13));
        roleDesc.setForeground(new Color(80, 80, 80));
        roleDesc.setBorder(new EmptyBorder(10, 0, 16, 0));

        JPanel actions = buildRoleActions(role);

        card.add(roleTitle, BorderLayout.NORTH);
        card.add(roleDesc, BorderLayout.CENTER);
        card.add(actions, BorderLayout.SOUTH);

        panel.add(card, BorderLayout.CENTER);
        return panel;
    }

    private String getRoleDescription(String role) {
        switch (role) {
            case "Product Owner":
                return "As Product Owner, you manage the product backlog, define user stories, "
                     + "set priorities, and ensure the team delivers business value each sprint.";
            case "Scrum Master":
                return "As Scrum Master, you facilitate Scrum ceremonies, remove impediments, "
                     + "protect the team from distractions, and coach the team on Scrum practices.";
            case "Developer":
                return "As a Developer, you pick user stories from the sprint backlog, implement "
                     + "features, collaborate with teammates, and deliver working software.";
            case "Chicken":
                return "As a Chicken, you are a stakeholder observing the simulation. "
                     + "You attend reviews and provide feedback but are not committed to the sprint.";
            default: return "";
        }
    }

    private JPanel buildRoleActions(String role) {
        JPanel p = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 0));
        p.setBackground(Color.WHITE);
        switch (role) {
            case "Product Owner":
                p.add(actionButton("View Backlog",    new Color(52, 152, 219),  e -> new UserStoryListPane().setVisible(true)));
                p.add(actionButton("Manage Sprints",  new Color(39, 174, 96),   e -> new SprintListPane().setVisible(true)));
                break;
            case "Scrum Master":
                p.add(actionButton("View Blockers",   new Color(231, 76, 60),   e -> {
                    JFrame f = new JFrame("Blockers");
                    f.setSize(800, 400); f.setLocationRelativeTo(null);
                    f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                    f.add(new com.groupesan.project.java.scrumsimulator.mainpackage.ui.widgets.ListofBlockersWidget());
                    f.setVisible(true);
                }));
                p.add(actionButton("View Sprints",    new Color(52, 152, 219),  e -> new SprintListPane().setVisible(true)));
                break;
            case "Developer":
                p.add(actionButton("My Stories",      new Color(52, 152, 219),  e -> new UserStoryListPane().setVisible(true)));
                p.add(actionButton("Update Status",   new Color(243, 156, 18),  e -> new UpdateUserStoryPanel().setVisible(true)));
                break;
            case "Chicken":
                p.add(actionButton("View Backlog",    new Color(149, 165, 166), e -> new UserStoryListPane().setVisible(true)));
                break;
            default: break;
        }
        return p;
    }

    private JButton actionButton(String text, Color bg, java.awt.event.ActionListener action) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.PLAIN, 12));
        btn.setBorder(new EmptyBorder(7, 16, 7, 16));
        btn.addActionListener(action);
        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VariantSimulationUI().setVisible(true));
    }
}
