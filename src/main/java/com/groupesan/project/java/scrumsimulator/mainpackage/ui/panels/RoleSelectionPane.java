package com.groupesan.project.java.scrumsimulator.mainpackage.ui.panels;

import com.groupesan.project.java.scrumsimulator.mainpackage.ui.widgets.BaseComponent;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.function.Consumer;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class RoleSelectionPane extends JFrame implements BaseComponent {

    private final Consumer<String> onRoleSelected;
    private String selectedRole = null;
    private JPanel lastSelected = null;

    public RoleSelectionPane(Consumer<String> onRoleSelected) {
        this.onRoleSelected = onRoleSelected;
        setTitle("Select Your Role");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        init();
    }

    @Override
    public void init() {
        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(44, 62, 80));
        header.setBorder(new EmptyBorder(12, 16, 12, 16));
        JLabel title = new JLabel("Select Your Role");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        JLabel sub = new JLabel("Choose the role you will play in this simulation");
        sub.setForeground(new Color(180, 190, 200));
        sub.setFont(new Font("SansSerif", Font.PLAIN, 12));
        JPanel headerText = new JPanel(new BorderLayout());
        headerText.setOpaque(false);
        headerText.add(title, BorderLayout.NORTH);
        headerText.add(sub, BorderLayout.SOUTH);
        header.add(headerText, BorderLayout.WEST);

        // Role cards
        String[][] roles = {
            {"Pig",           "P", "Fully committed team member"},
            {"Product Owner", "O", "Defines and prioritizes the backlog"},
            {"Scrum Master",  "S", "Facilitates and removes blockers"}
        };

        JPanel cardsPanel = new JPanel(new GridLayout(1, 3, 12, 0));
        cardsPanel.setBackground(new Color(245, 246, 250));
        cardsPanel.setBorder(new EmptyBorder(18, 18, 10, 18));

        for (String[] role : roles) {
            cardsPanel.add(buildCard(role[0], role[1], role[2]));
        }

        // Footer
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(new Color(245, 246, 250));
        footer.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)),
            new EmptyBorder(10, 18, 14, 18)));

        JButton confirmBtn = new JButton("Join Simulation");
        confirmBtn.setBackground(new Color(39, 174, 96));
        confirmBtn.setForeground(Color.WHITE);
        confirmBtn.setOpaque(true);
        confirmBtn.setBorderPainted(false);
        confirmBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        confirmBtn.setBorder(new EmptyBorder(8, 20, 8, 20));
        confirmBtn.addActionListener(e -> onConfirm());
        footer.add(confirmBtn, BorderLayout.EAST);

        setLayout(new BorderLayout());
        add(header, BorderLayout.NORTH);
        add(cardsPanel, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);
    }

    private JPanel buildCard(String roleName, String initial, String desc) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
            new EmptyBorder(14, 12, 14, 12)));
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel icon = new JLabel(initial, JLabel.CENTER);
        icon.setFont(new Font("SansSerif", Font.BOLD, 20));
        icon.setForeground(new Color(52, 152, 219));
        icon.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(52, 152, 219), 2, true),
            new EmptyBorder(6, 10, 6, 10)));

        JLabel nameLabel = new JLabel(roleName, JLabel.CENTER);
        nameLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        nameLabel.setBorder(new EmptyBorder(8, 0, 4, 0));

        JLabel descLabel = new JLabel("<html><center>" + desc + "</center></html>", JLabel.CENTER);
        descLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        descLabel.setForeground(new Color(120, 120, 120));

        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(Color.WHITE);
        center.add(nameLabel, BorderLayout.NORTH);
        center.add(descLabel, BorderLayout.CENTER);

        card.add(icon, BorderLayout.NORTH);
        card.add(center, BorderLayout.CENTER);

        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (lastSelected != null) {
                    lastSelected.setBackground(Color.WHITE);
                    lastSelected.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                        new EmptyBorder(14, 12, 14, 12)));
                    setChildBg(lastSelected, Color.WHITE);
                }
                card.setBackground(new Color(235, 245, 255));
                card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(52, 152, 219), 2, true),
                    new EmptyBorder(14, 12, 14, 12)));
                setChildBg(card, new Color(235, 245, 255));
                selectedRole = roleName;
                lastSelected = card;
            }
        });

        return card;
    }

    private void setChildBg(JPanel p, Color c) {
        for (java.awt.Component comp : p.getComponents()) {
            if (comp instanceof JPanel) { comp.setBackground(c); setChildBg((JPanel) comp, c); }
        }
    }

    private void onConfirm() {
        if (selectedRole == null) {
            JOptionPane.showMessageDialog(this, "Please select a role to continue.", "No Role Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (onRoleSelected != null) onRoleSelected.accept(selectedRole);
        dispose();
    }
}
