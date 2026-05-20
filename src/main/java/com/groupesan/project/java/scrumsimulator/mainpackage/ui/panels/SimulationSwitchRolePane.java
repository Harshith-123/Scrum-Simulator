package com.groupesan.project.java.scrumsimulator.mainpackage.ui.panels;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class SimulationSwitchRolePane extends JFrame {

    private static final Color HEADER_BG = new Color(44, 62, 80);
    private static final Color CARD_DEFAULT = Color.WHITE;
    private static final Color CARD_HOVER   = new Color(235, 245, 255);
    private static final Color CARD_BORDER  = new Color(200, 200, 200);

    private String selectedRole = null;
    private JPanel lastSelected = null;

    public SimulationSwitchRolePane() {
        setTitle("Switch Role");
        setSize(480, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        buildUI();
    }

    private void buildUI() {
        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HEADER_BG);
        header.setBorder(new EmptyBorder(12, 16, 12, 16));
        JLabel title = new JLabel("Switch Your Role");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        header.add(title, BorderLayout.WEST);

        // Role cards
        String[][] roles = {
            {"Developer",     "Work on user stories and deliver features"},
            {"Scrum Master",  "Facilitate the team and remove blockers"},
            {"Product Owner", "Manage the backlog and define priorities"}
        };

        JPanel cardsPanel = new JPanel(new GridLayout(1, 3, 12, 0));
        cardsPanel.setBackground(new Color(245, 246, 250));
        cardsPanel.setBorder(new EmptyBorder(20, 20, 12, 20));

        for (String[] role : roles) {
            cardsPanel.add(buildRoleCard(role[0], role[1]));
        }

        // Footer
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(new Color(245, 246, 250));
        footer.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)),
            new EmptyBorder(10, 20, 14, 20)));

        JLabel hint = new JLabel("Click a role card to select, then confirm.");
        hint.setForeground(new Color(130, 130, 130));
        hint.setFont(new Font("SansSerif", Font.ITALIC, 12));

        javax.swing.JButton confirmBtn = new javax.swing.JButton("Confirm Switch");
        confirmBtn.setBackground(new Color(52, 152, 219));
        confirmBtn.setForeground(Color.WHITE);
        confirmBtn.setOpaque(true);
        confirmBtn.setBorderPainted(false);
        confirmBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        confirmBtn.setBorder(new EmptyBorder(8, 20, 8, 20));
        confirmBtn.addActionListener(e -> onConfirm());

        footer.add(hint, BorderLayout.WEST);
        footer.add(confirmBtn, BorderLayout.EAST);

        setLayout(new BorderLayout());
        add(header, BorderLayout.NORTH);
        add(cardsPanel, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);
    }

    private JPanel buildRoleCard(String roleName, String description) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(CARD_DEFAULT);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(CARD_BORDER, 1, true),
            new EmptyBorder(16, 14, 16, 14)));
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Icon placeholder circle
        JLabel icon = new JLabel(roleName.substring(0, 1), JLabel.CENTER);
        icon.setFont(new Font("SansSerif", Font.BOLD, 22));
        icon.setForeground(new Color(52, 152, 219));
        icon.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(52, 152, 219), 2, true),
            new EmptyBorder(8, 12, 8, 12)));

        JLabel nameLabel = new JLabel(roleName, JLabel.CENTER);
        nameLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        nameLabel.setForeground(new Color(40, 40, 40));
        nameLabel.setBorder(new EmptyBorder(10, 0, 4, 0));

        JLabel descLabel = new JLabel("<html><center>" + description + "</center></html>", JLabel.CENTER);
        descLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        descLabel.setForeground(new Color(120, 120, 120));

        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(CARD_DEFAULT);
        center.add(nameLabel, BorderLayout.NORTH);
        center.add(descLabel, BorderLayout.CENTER);

        card.add(icon, BorderLayout.NORTH);
        card.add(center, BorderLayout.CENTER);

        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (lastSelected != null) {
                    lastSelected.setBackground(CARD_DEFAULT);
                    lastSelected.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(CARD_BORDER, 1, true),
                        new EmptyBorder(16, 14, 16, 14)));
                    updateChildBg(lastSelected, CARD_DEFAULT);
                }
                card.setBackground(CARD_HOVER);
                card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(52, 152, 219), 2, true),
                    new EmptyBorder(16, 14, 16, 14)));
                updateChildBg(card, CARD_HOVER);
                selectedRole = roleName;
                lastSelected = card;
            }

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                if (!roleName.equals(selectedRole)) {
                    card.setBackground(new Color(248, 250, 252));
                    updateChildBg(card, new Color(248, 250, 252));
                }
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                if (!roleName.equals(selectedRole)) {
                    card.setBackground(CARD_DEFAULT);
                    updateChildBg(card, CARD_DEFAULT);
                }
            }
        });

        return card;
    }

    private void updateChildBg(JPanel panel, Color color) {
        for (java.awt.Component c : panel.getComponents()) {
            if (c instanceof JPanel) {
                c.setBackground(color);
                updateChildBg((JPanel) c, color);
            }
        }
    }

    private void onConfirm() {
        if (selectedRole == null) {
            JOptionPane.showMessageDialog(this, "Please select a role first.", "No Role Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }
        JOptionPane.showMessageDialog(this,
            "You have switched to: " + selectedRole,
            "Role Switched", JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }
}
