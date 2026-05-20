package com.groupesan.project.java.scrumsimulator.mainpackage.ui.panels;

import com.groupesan.project.java.scrumsimulator.mainpackage.impl.AddUser;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Arrays;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class SimulationPane extends JFrame {

    private JTextField usernameField;
    private JRadioButton playerRadioButton;
    private JRadioButton teacherRadioButton;
    private ButtonGroup typeButtonGroup;
    private JComboBox<String> roleComboBox;

    private static final List<String> ROLES =
            Arrays.asList("Developer", "Product Owner", "Scrum Master", "Chicken", "Pig");

    public SimulationPane() {
        setTitle("Add User to Simulation");
        setSize(420, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        buildUI();
    }

    private void buildUI() {
        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(44, 62, 80));
        header.setBorder(new EmptyBorder(12, 16, 12, 16));
        JLabel title = new JLabel("Add User to Simulation");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        header.add(title, BorderLayout.WEST);

        // Form
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(new EmptyBorder(16, 20, 8, 20));
        form.setBackground(Color.WHITE);

        GridBagConstraints lc = new GridBagConstraints();
        lc.anchor = GridBagConstraints.WEST;
        lc.insets = new Insets(8, 0, 8, 12);
        lc.gridx = 0;

        GridBagConstraints fc = new GridBagConstraints();
        fc.fill = GridBagConstraints.HORIZONTAL;
        fc.weightx = 1.0;
        fc.insets = new Insets(8, 0, 8, 0);
        fc.gridx = 1;

        // Username
        usernameField = new JTextField();
        lc.gridy = 0; fc.gridy = 0;
        form.add(fieldLabel("Username:"), lc);
        form.add(usernameField, fc);

        // Type
        playerRadioButton  = new JRadioButton("Player");
        teacherRadioButton = new JRadioButton("Teacher");
        playerRadioButton.setSelected(true);
        playerRadioButton.setBackground(Color.WHITE);
        teacherRadioButton.setBackground(Color.WHITE);
        typeButtonGroup = new ButtonGroup();
        typeButtonGroup.add(playerRadioButton);
        typeButtonGroup.add(teacherRadioButton);

        JPanel typePanel = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
        typePanel.setBackground(Color.WHITE);
        typePanel.add(playerRadioButton);
        typePanel.add(teacherRadioButton);

        lc.gridy = 1; fc.gridy = 1;
        form.add(fieldLabel("Type:"), lc);
        form.add(typePanel, fc);

        // Role
        roleComboBox = new JComboBox<>(ROLES.toArray(new String[0]));
        lc.gridy = 2; fc.gridy = 2;
        form.add(fieldLabel("Role:"), lc);
        form.add(roleComboBox, fc);

        // Buttons
        JPanel btnPanel = new JPanel(new BorderLayout());
        btnPanel.setBackground(Color.WHITE);
        btnPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)),
            new EmptyBorder(10, 20, 10, 20)));

        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.addActionListener(e -> dispose());

        JButton joinBtn = new JButton("Add User");
        joinBtn.setBackground(new Color(52, 152, 219));
        joinBtn.setForeground(Color.WHITE);
        joinBtn.setOpaque(true);
        joinBtn.setBorderPainted(false);
        joinBtn.addActionListener(e -> onJoin());

        JPanel btnRight = new JPanel();
        btnRight.setBackground(Color.WHITE);
        btnRight.add(cancelBtn);
        btnRight.add(joinBtn);
        btnPanel.add(btnRight, BorderLayout.EAST);

        setLayout(new BorderLayout());
        add(header, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);
    }

    private JLabel fieldLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 13));
        return lbl;
    }

    private void onJoin() {
        String username = usernameField.getText().trim();
        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String type = playerRadioButton.isSelected() ? "player" : "teacher";
        String role = roleComboBox.getSelectedItem().toString();
        AddUser.addUser(username, type, role);
        JOptionPane.showMessageDialog(this, "User \"" + username + "\" added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        usernameField.setText("");
        typeButtonGroup.clearSelection();
        playerRadioButton.setSelected(true);
        roleComboBox.setSelectedIndex(0);
    }
}
