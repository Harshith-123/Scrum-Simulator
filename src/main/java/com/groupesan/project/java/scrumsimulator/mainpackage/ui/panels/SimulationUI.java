package com.groupesan.project.java.scrumsimulator.mainpackage.ui.panels;

import com.groupesan.project.java.scrumsimulator.mainpackage.ui.widgets.BaseComponent;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.FileInputStream;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

public final class SimulationUI extends JFrame implements BaseComponent {

    private static final Logger LOGGER = Logger.getLogger(SimulationUI.class.getName());
    private String userRole;
    private String selectedSimulationId;
    private String selectedSimulationName;
    private JPanel contentPanel;

    public SimulationUI() {
        init();
    }

    @Override
    public void init() {
        setTitle("Join Simulation");
        setSize(520, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(44, 62, 80));
        header.setBorder(new EmptyBorder(12, 16, 12, 16));
        JLabel title = new JLabel("Join Simulation");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        header.add(title, BorderLayout.WEST);

        // Content area
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(new Color(245, 246, 250));
        contentPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        showWelcome();

        setLayout(new BorderLayout());
        add(header, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);
        setVisible(true);

        selectSimulation();
    }

    private void showWelcome() {
        contentPanel.removeAll();
        JLabel lbl = new JLabel("Please select a simulation to join...", JLabel.CENTER);
        lbl.setFont(new Font("SansSerif", Font.ITALIC, 14));
        lbl.setForeground(new Color(150, 150, 150));
        contentPanel.add(lbl, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void selectSimulation() {
        JSONArray simulations = getSimulations();
        if (simulations == null || simulations.length() == 0) {
            JOptionPane.showMessageDialog(this,
                "No simulations found.\nPlease create a simulation first using 'Modify Simulation'.",
                "No Simulations", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String[] names = new String[simulations.length()];
        for (int i = 0; i < simulations.length(); i++) {
            JSONObject sim = simulations.getJSONObject(i);
            names[i] = sim.getString("Name") + "  [ID: " + sim.getString("ID") + "]";
        }

        String chosen = (String) JOptionPane.showInputDialog(this,
            "Select a simulation to join:", "Select Simulation",
            JOptionPane.QUESTION_MESSAGE, null, names, names[0]);

        if (chosen == null) { dispose(); return; }

        // parse name and ID
        int idStart = chosen.lastIndexOf("[ID: ");
        selectedSimulationId   = chosen.substring(idStart + 5, chosen.length() - 1).trim();
        selectedSimulationName = chosen.substring(0, idStart).trim();

        selectUserRole();
    }

    private JSONArray getSimulations() {
        try (FileInputStream fis = new FileInputStream("src/main/resources/simulation.JSON")) {
            JSONObject obj = new JSONObject(new JSONTokener(fis));
            return obj.getJSONArray("Simulations");
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error reading simulation JSON", e);
            return null;
        }
    }

    private void selectUserRole() {
        RoleSelectionPane pane = new RoleSelectionPane(this::onRoleSelected);
        pane.setLocationRelativeTo(this);
        pane.setAlwaysOnTop(true);
        pane.setVisible(true);
    }

    private void onRoleSelected(String role) {
        this.userRole = role;
        showDashboard();
    }

    private void showDashboard() {
        contentPanel.removeAll();

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            new EmptyBorder(20, 24, 20, 24)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0; gbc.insets = new Insets(6, 0, 6, 0);

        gbc.gridy = 0;
        JLabel welcome = new JLabel("Welcome to the Simulation!");
        welcome.setFont(new Font("SansSerif", Font.BOLD, 16));
        welcome.setForeground(new Color(44, 62, 80));
        card.add(welcome, gbc);

        gbc.gridy = 1;
        card.add(separator(), gbc);

        gbc.gridy = 2;
        card.add(infoRow("Simulation", selectedSimulationName), gbc);

        gbc.gridy = 3;
        card.add(infoRow("Simulation ID", selectedSimulationId), gbc);

        gbc.gridy = 4;
        card.add(infoRow("Your Role", userRole), gbc);

        gbc.gridy = 5;
        card.add(separator(), gbc);

        gbc.gridy = 6;
        JLabel hint = new JLabel("You are now part of this simulation. Use the main dashboard to manage stories and sprints.");
        hint.setFont(new Font("SansSerif", Font.ITALIC, 12));
        hint.setForeground(new Color(130, 130, 130));
        card.add(hint, gbc);

        // Role badge
        JPanel badge = new JPanel();
        badge.setBackground(roleColor(userRole));
        badge.setBorder(new EmptyBorder(6, 14, 6, 14));
        JLabel badgeLbl = new JLabel(userRole);
        badgeLbl.setForeground(Color.WHITE);
        badgeLbl.setFont(new Font("SansSerif", Font.BOLD, 13));
        badge.add(badgeLbl);

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(new Color(245, 246, 250));
        top.add(badge, BorderLayout.EAST);

        contentPanel.add(top, BorderLayout.NORTH);
        contentPanel.add(new JScrollPane(card), BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private JPanel infoRow(String label, String value) {
        JPanel row = new JPanel(new BorderLayout());
        row.setBackground(Color.WHITE);
        JLabel lbl = new JLabel(label + ":");
        lbl.setFont(new Font("SansSerif", Font.BOLD, 13));
        lbl.setForeground(new Color(80, 80, 80));
        JLabel val = new JLabel(value);
        val.setFont(new Font("SansSerif", Font.PLAIN, 13));
        val.setForeground(new Color(40, 40, 40));
        row.add(lbl, BorderLayout.WEST);
        row.add(val, BorderLayout.EAST);
        return row;
    }

    private JPanel separator() {
        JPanel sep = new JPanel();
        sep.setBackground(new Color(230, 230, 230));
        sep.setPreferredSize(new java.awt.Dimension(1, 1));
        return sep;
    }

    private Color roleColor(String role) {
        switch (role) {
            case "Scrum Master":  return new Color(155, 89, 182);
            case "Product Owner": return new Color(39, 174, 96);
            case "Pig":           return new Color(231, 76, 60);
            default:              return new Color(52, 152, 219);
        }
    }

    void setUserRole(String role) {
        this.userRole = role;
        showDashboard();
    }
}
