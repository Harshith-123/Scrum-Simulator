package com.groupesan.project.java.scrumsimulator.mainpackage.ui.panels;

import com.groupesan.project.java.scrumsimulator.mainpackage.core.Player;
import com.groupesan.project.java.scrumsimulator.mainpackage.core.ScrumRole;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class PlayerSetupDialog extends JDialog {

    private Player result;
    private JTextField nameField;
    private JRadioButton pigBtn;
    private JRadioButton poBtn;
    private JRadioButton smBtn;

    public PlayerSetupDialog() {
        setTitle("Welcome to Scrum Simulator");
        setModal(true);
        setSize(420, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        buildUI();
    }

    private void buildUI() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(44, 62, 80));
        header.setBorder(new EmptyBorder(14, 20, 14, 20));
        JLabel title = new JLabel("Set Up Your Player");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        header.add(title, BorderLayout.WEST);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(new EmptyBorder(20, 24, 12, 24));

        GridBagConstraints lc = new GridBagConstraints();
        lc.anchor = GridBagConstraints.WEST;
        lc.insets = new Insets(8, 0, 8, 14);
        lc.gridx = 0;

        GridBagConstraints fc = new GridBagConstraints();
        fc.fill = GridBagConstraints.HORIZONTAL;
        fc.weightx = 1.0;
        fc.insets = new Insets(8, 0, 8, 0);
        fc.gridx = 1;

        nameField = new JTextField();
        lc.gridy = 0; fc.gridy = 0;
        form.add(label("Your Name:"), lc);
        form.add(nameField, fc);

        pigBtn = new JRadioButton("Pig (Developer)");
        poBtn  = new JRadioButton("Product Owner");
        smBtn  = new JRadioButton("Scrum Master");
        pigBtn.setSelected(true);
        pigBtn.setBackground(Color.WHITE);
        poBtn.setBackground(Color.WHITE);
        smBtn.setBackground(Color.WHITE);

        ButtonGroup group = new ButtonGroup();
        group.add(pigBtn); group.add(poBtn); group.add(smBtn);

        JPanel rolePanel = new JPanel(new BorderLayout());
        rolePanel.setBackground(Color.WHITE);
        JPanel roleBtns = new JPanel();
        roleBtns.setBackground(Color.WHITE);
        roleBtns.add(pigBtn); roleBtns.add(poBtn); roleBtns.add(smBtn);
        rolePanel.add(roleBtns, BorderLayout.WEST);

        lc.gridy = 1; fc.gridy = 1;
        form.add(label("Your Role:"), lc);
        form.add(rolePanel, fc);

        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(Color.WHITE);
        footer.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)),
            new EmptyBorder(10, 24, 10, 24)));

        JButton startBtn = new JButton("Start Simulation");
        startBtn.setBackground(new Color(39, 174, 96));
        startBtn.setForeground(Color.WHITE);
        startBtn.setOpaque(true);
        startBtn.setBorderPainted(false);
        startBtn.addActionListener(e -> onStart());

        footer.add(startBtn, BorderLayout.EAST);

        setLayout(new BorderLayout());
        add(header, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);
    }

    private JLabel label(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 13));
        return lbl;
    }

    private void onStart() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter your name.", "Name Required", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String role = pigBtn.isSelected() ? "Pig" : poBtn.isSelected() ? "Product Owner" : "Scrum Master";
        result = new Player(name, new ScrumRole(role));
        result.doRegister();
        dispose();
    }

    public Player getPlayer() {
        return result;
    }
}
