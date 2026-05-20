package com.groupesan.project.java.scrumsimulator.mainpackage.ui.panels;

import com.groupesan.project.java.scrumsimulator.mainpackage.impl.BlockerStore;
import com.groupesan.project.java.scrumsimulator.mainpackage.impl.ListofBlocker;
import com.groupesan.project.java.scrumsimulator.mainpackage.state.SimulationStateManager;
import com.groupesan.project.java.scrumsimulator.mainpackage.ui.widgets.BaseComponent;
import com.groupesan.project.java.scrumsimulator.mainpackage.ui.widgets.SimulationSolution;
import java.awt.event.ActionListener;
import java.security.SecureRandom;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;

public class SimulationPanel extends JPanel implements BaseComponent {

    private final SimulationStateManager simulationStateManager;
    private JButton startSimulationButton;
    private JButton stopSimulationButton;
    private static final SecureRandom RANDOM = new SecureRandom();
    private SwingWorker<Void, Void> simulationWorker;

    public SimulationPanel(SimulationStateManager simulationStateManager) {
        this.simulationStateManager = simulationStateManager;
        this.init();
    }

    @Override
    public void init() {
        startSimulationButton = styledButton("\u25b6  Start", new java.awt.Color(39, 174, 96));
        stopSimulationButton  = styledButton("\u25a0  Stop",  new java.awt.Color(231, 76, 60));
        stopSimulationButton.setVisible(false);

        startSimulationButton.addActionListener(e -> {
            simulationStateManager.startSimulation();
            JOptionPane.showMessageDialog(null, "Simulation started!");
            updateButtonVisibility();
            startBackgroundSimulation();
        });

        stopSimulationButton.addActionListener(e -> stopSimulation());

        add(startSimulationButton);
        add(stopSimulationButton);
    }

    private JButton styledButton(String text, java.awt.Color bg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(java.awt.Color.WHITE);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 12));
        btn.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 14, 6, 14));
        return btn;
    }

    private void startBackgroundSimulation() {
        simulationWorker = new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() throws Exception {
                BlockerStore blockerStore = BlockerStore.getInstance();
                List<ListofBlocker> blockers = blockerStore.getBlockers();

                while (!isCancelled() && simulationStateManager.isRunning()) {
                    for (ListofBlocker blocker : blockers) {
                        if (isCancelled()) return null;

                        String probabilityStr = blockerStore.getBlockerProbability(blocker);
                        // skip blockers with 0% probability (default / not configured)
                        if (probabilityStr == null || probabilityStr.equals("0%")) continue;

                        int probabilityValue = Integer.parseInt(probabilityStr.replace("%", "")) / 10;
                        int roll = RANDOM.nextInt(10) + 1; // 1-10

                        if (roll == probabilityValue) {
                            final ListofBlocker triggered = blocker;
                            // All UI work must happen on the EDT
                            SwingUtilities.invokeLater(() -> {
                                stopSimulation();
                                JOptionPane.showMessageDialog(null,
                                    "Blocker triggered: " + triggered.getBlockerType()
                                    + "\nSimulation paused. Assign a solution to continue.");
                                openSolutionAssignmentDialog(triggered);
                            });
                            return null;
                        }
                    }
                    Thread.sleep(1000);
                }
                return null;
            }
        };
        simulationWorker.execute();
    }

    private void stopSimulation() {
        simulationStateManager.stopSimulation();
        if (simulationWorker != null && !simulationWorker.isDone()) {
            simulationWorker.cancel(true);
        }
        updateButtonVisibility();
    }

    private void openSolutionAssignmentDialog(ListofBlocker blocker) {
        JFrame frame = new JFrame("Assign Solution — " + blocker.getBlockerType());
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(800, 420);
        frame.setLocationRelativeTo(null);

        SimulationSolution solutionPanel = new SimulationSolution();
        // Only notify after user explicitly picks a solution (not on initial load)
        solutionPanel.setSolutionAssignmentListener(new ActionListener() {
            private boolean initialised = false;
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                if (!initialised) { initialised = true; return; } // skip first fire
                JOptionPane.showMessageDialog(frame,
                    "Solution assigned! You may restart the simulation.");
                frame.dispose();
            }
        });

        frame.add(solutionPanel);
        frame.setVisible(true);
    }

    private void updateButtonVisibility() {
        boolean running = simulationStateManager.isRunning();
        startSimulationButton.setVisible(!running);
        stopSimulationButton.setVisible(running);
    }
}
