package com.groupesan.project.java.scrumsimulator.mainpackage.ui.panels;

import com.groupesan.project.java.scrumsimulator.mainpackage.state.SimulationManager;
import com.groupesan.project.java.scrumsimulator.mainpackage.ui.widgets.BaseComponent;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.util.UUID;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.EmptyBorder;

public class ModifySimulationPane extends JFrame implements BaseComponent {

    private final SimulationManager simulationManager;
    private JTextField simulationNameField;
    private JSpinner numberOfSprintsSpinner;

    public ModifySimulationPane(SimulationManager manager) {
        this.simulationManager = manager;
        this.init();
    }

    @Override
    public void init() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setTitle("Create Simulation");
        setSize(460, 280);
        setLocationRelativeTo(null);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(44, 62, 80));
        header.setBorder(new EmptyBorder(12, 16, 12, 16));
        JLabel title = new JLabel("Create New Simulation");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        header.add(title, BorderLayout.WEST);

        // Form
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(new EmptyBorder(20, 24, 12, 24));

        GridBagConstraints lc = new GridBagConstraints();
        lc.anchor = GridBagConstraints.WEST;
        lc.insets = new Insets(10, 0, 10, 14);
        lc.gridx = 0;

        GridBagConstraints fc = new GridBagConstraints();
        fc.fill = GridBagConstraints.HORIZONTAL;
        fc.weightx = 1.0;
        fc.insets = new Insets(10, 0, 10, 0);
        fc.gridx = 1;

        simulationNameField = new JTextField();
        lc.gridy = 0; fc.gridy = 0;
        form.add(label("Simulation Name:"), lc);
        form.add(simulationNameField, fc);

        numberOfSprintsSpinner = new JSpinner(new SpinnerNumberModel(3, 1, 100, 1));
        lc.gridy = 1; fc.gridy = 1;
        form.add(label("Number of Sprints:"), lc);
        form.add(numberOfSprintsSpinner, fc);

        // Buttons
        JPanel btnPanel = new JPanel(new BorderLayout());
        btnPanel.setBackground(Color.WHITE);
        btnPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)),
            new EmptyBorder(10, 24, 10, 24)));

        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.addActionListener(e -> dispose());

        JButton createBtn = new JButton("Create Simulation");
        createBtn.setBackground(new Color(39, 174, 96));
        createBtn.setForeground(Color.WHITE);
        createBtn.setOpaque(true);
        createBtn.setBorderPainted(false);
        createBtn.addActionListener(e -> onCreate());

        JPanel btnRight = new JPanel();
        btnRight.setBackground(Color.WHITE);
        btnRight.add(cancelBtn);
        btnRight.add(createBtn);
        btnPanel.add(btnRight, BorderLayout.EAST);

        setLayout(new BorderLayout());
        add(header, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);
    }

    private JLabel label(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 13));
        return lbl;
    }

    private void onCreate() {
        String name = simulationNameField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Simulation name cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String simId = UUID.randomUUID().toString();
        String sprints = numberOfSprintsSpinner.getValue().toString();
        simulationManager.createSimulation(simId, name, sprints);

        // Show result with copy button
        JTextField idField = new JTextField(simId);
        idField.setEditable(false);
        idField.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JButton copyBtn = new JButton("Copy ID");
        copyBtn.addActionListener(e -> {
            Toolkit.getDefaultToolkit().getSystemClipboard()
                .setContents(new StringSelection(simId), null);
            copyBtn.setText("Copied!");
        });

        JPanel msg = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL; g.weightx = 1.0; g.gridx = 0;
        g.gridy = 0; g.insets = new Insets(0, 0, 6, 0);
        msg.add(new JLabel("Simulation \"" + name + "\" created successfully!"), g);
        g.gridy = 1; msg.add(new JLabel("Simulation ID:"), g);
        g.gridy = 2; msg.add(idField, g);
        g.gridy = 3; g.fill = GridBagConstraints.NONE; g.anchor = GridBagConstraints.EAST;
        msg.add(copyBtn, g);

        JOptionPane.showMessageDialog(this, msg, "Simulation Created", JOptionPane.INFORMATION_MESSAGE);
        simulationNameField.setText("");
        numberOfSprintsSpinner.setValue(3);
    }
}
