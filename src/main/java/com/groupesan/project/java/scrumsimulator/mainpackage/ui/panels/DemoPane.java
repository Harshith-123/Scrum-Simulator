package com.groupesan.project.java.scrumsimulator.mainpackage.ui.panels;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.groupesan.project.java.scrumsimulator.mainpackage.core.Player;
import com.groupesan.project.java.scrumsimulator.mainpackage.state.SimulationManager;
import com.groupesan.project.java.scrumsimulator.mainpackage.state.SimulationStateManager;
import com.groupesan.project.java.scrumsimulator.mainpackage.ui.utils.WizardManager;
import com.groupesan.project.java.scrumsimulator.mainpackage.ui.widgets.BaseComponent;
import com.groupesan.project.java.scrumsimulator.mainpackage.ui.widgets.ListofBlockersWidget;
import com.groupesan.project.java.scrumsimulator.mainpackage.ui.widgets.ListofSolutionsWidget;

public class DemoPane extends JFrame implements BaseComponent {

    private final Player player;

    // Role-gated buttons
    private JButton btnUserStories;
    private JButton btnSprints;
    private JButton btnNewSim;
    private JButton btnCreateSim;
    private JButton btnAddUser;
    private JButton btnBlockers;
    private JButton btnSolutions;
    private JButton btnVariant;
    private SimulationPanel simulationPanel;

    public DemoPane(Player player) {
        this.player = player;
        this.init();
        applyRoleAccess();
    }

    @Override
    public void init() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Scrum Simulator");
        setSize(960, 240);
        setLocationRelativeTo(null);

        // Title bar — shows player name and role badge
        JPanel titleBar = new JPanel(new BorderLayout());
        titleBar.setBackground(new Color(44, 62, 80));
        titleBar.setBorder(new EmptyBorder(10, 20, 10, 20));

        JLabel appTitle = new JLabel("Scrum Simulator");
        appTitle.setForeground(Color.WHITE);
        appTitle.setFont(new Font("SansSerif", Font.BOLD, 20));
        titleBar.add(appTitle, BorderLayout.WEST);

        // Player info on right
        String role = player.getRole() != null ? player.getRole().getName() : "Unknown";
        JPanel playerInfo = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        playerInfo.setOpaque(false);
        JLabel playerName = new JLabel(player.getName());
        playerName.setForeground(new Color(200, 210, 220));
        playerName.setFont(new Font("SansSerif", Font.PLAIN, 13));
        JPanel roleBadge = new JPanel();
        roleBadge.setBackground(roleColor(role));
        roleBadge.setBorder(new EmptyBorder(3, 10, 3, 10));
        JLabel roleLbl = new JLabel(role);
        roleLbl.setForeground(Color.WHITE);
        roleLbl.setFont(new Font("SansSerif", Font.BOLD, 12));
        roleBadge.add(roleLbl);
        playerInfo.add(playerName);
        playerInfo.add(roleBadge);
        titleBar.add(playerInfo, BorderLayout.EAST);

        // Main content
        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(new Color(245, 246, 250));
        content.setBorder(new EmptyBorder(14, 20, 14, 20));

        // Row 1 — Backlog
        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        row1.setOpaque(false);
        row1.add(sectionLabel("Backlog:"));
        btnUserStories = navButton("User Stories",    new Color(52, 152, 219), e -> new UserStoryListPane().setVisible(true));
        btnSprints     = navButton("Sprints",         new Color(52, 152, 219), e -> new SprintListPane().setVisible(true));
        row1.add(btnUserStories);
        row1.add(btnSprints);
        row1.add(navButton("Update Story Status", new Color(52, 152, 219), e -> new UpdateUserStoryPanel().setVisible(true)));
        row1.add(navButton("US Selection",        new Color(52, 152, 219), e -> new SprintUIPane(player).setVisible(true)));

        // Row 2 — Simulation
        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        row2.setOpaque(false);
        row2.add(sectionLabel("Simulation:"));
        simulationPanel = new SimulationPanel(new SimulationStateManager());
        row2.add(simulationPanel);
        btnNewSim    = navButton("New Simulation",    new Color(155, 89, 182), e -> WizardManager.get().showSimulationWizard());
        btnCreateSim = navButton("Create Simulation", new Color(155, 89, 182), e -> new ModifySimulationPane(new SimulationManager()).setVisible(true));
        btnAddUser   = navButton("Add User",          new Color(155, 89, 182), e -> new SimulationPane().setVisible(true));
        row2.add(btnNewSim);
        row2.add(navButton("Join Simulation", new Color(155, 89, 182), e -> new SimulationUI()));
        row2.add(btnCreateSim);
        row2.add(navButton("Switch Role",     new Color(155, 89, 182), e -> new SimulationSwitchRolePane().setVisible(true)));
        row2.add(btnAddUser);

        // Row 3 — Blockers
        JPanel row3 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        row3.setOpaque(false);
        row3.add(sectionLabel("Blockers:"));
        btnBlockers  = navButton("List of Blockers", new Color(231, 76, 60), e -> {
            JFrame f = new JFrame("List of Blockers");
            f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            f.setSize(800, 400);
            f.add(new ListofBlockersWidget());
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        });
        btnSolutions = navButton("Solutions", new Color(231, 76, 60), e -> {
            JFrame f = new JFrame("List of Solutions for Blockers");
            f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            f.setSize(800, 400);
            f.add(new ListofSolutionsWidget());
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        });
        btnVariant = navButton("Variant Simulation", new Color(231, 76, 60), e -> new VariantSimulationUI().setVisible(true));
        row3.add(btnBlockers);
        row3.add(btnSolutions);
        row3.add(btnVariant);

        JPanel rows = new JPanel(new BorderLayout());
        rows.setOpaque(false);
        JPanel topRows = new JPanel(new BorderLayout());
        topRows.setOpaque(false);
        topRows.add(row1, BorderLayout.NORTH);
        topRows.add(row2, BorderLayout.CENTER);
        rows.add(topRows, BorderLayout.NORTH);
        rows.add(row3, BorderLayout.CENTER);

        content.add(rows, BorderLayout.CENTER);

        setLayout(new BorderLayout());
        add(titleBar, BorderLayout.NORTH);
        add(content, BorderLayout.CENTER);
    }

    private void applyRoleAccess() {
        String role = player.getRole() != null ? player.getRole().getName() : "";
        switch (role) {
            case "Pig":
                // Developers focus on executing — no backlog management, no simulation setup, no blockers
                btnUserStories.setEnabled(false);
                btnSprints.setEnabled(false);
                btnNewSim.setEnabled(false);
                btnCreateSim.setEnabled(false);
                btnAddUser.setEnabled(false);
                simulationPanel.setEnabled(false);
                btnBlockers.setEnabled(false);
                btnSolutions.setEnabled(false);
                btnVariant.setEnabled(false);
                break;
            case "Product Owner":
                // PO owns backlog and simulation setup, not blocker resolution (SM handles that)
                btnBlockers.setEnabled(false);
                btnSolutions.setEnabled(false);
                simulationPanel.setEnabled(false);
                break;
            default:
                // Scrum Master — full access
                break;
        }
    }

    private Color roleColor(String role) {
        switch (role) {
            case "Scrum Master":  return new Color(155, 89, 182);
            case "Product Owner": return new Color(39, 174, 96);
            case "Pig":           return new Color(231, 76, 60);
            default:              return new Color(52, 152, 219);
        }
    }

    private JLabel sectionLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 12));
        lbl.setForeground(new Color(100, 100, 100));
        lbl.setPreferredSize(new Dimension(115, 30));
        return lbl;
    }

    private JButton navButton(String text, Color color, java.awt.event.ActionListener action) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.PLAIN, 12));
        btn.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));
        btn.addActionListener(action);
        return btn;
    }
}
