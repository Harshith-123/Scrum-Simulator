package com.groupesan.project.java.scrumsimulator.mainpackage.ui;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

import com.formdev.flatlaf.FlatLightLaf;
import com.groupesan.project.java.scrumsimulator.mainpackage.core.Player;
import com.groupesan.project.java.scrumsimulator.mainpackage.impl.DataPersistenceManager;
import com.groupesan.project.java.scrumsimulator.mainpackage.ui.panels.DemoPane;
import com.groupesan.project.java.scrumsimulator.mainpackage.ui.panels.PlayerSetupDialog;

public class App {
    public App() {}

    public void start() {
        this.loadTheme();
        SwingUtilities.invokeLater(() -> {
            PlayerSetupDialog setup = new PlayerSetupDialog();
            setup.setVisible(true);
            Player player = setup.getPlayer();
            if (player == null) {
                System.exit(0);
            }
            DataPersistenceManager.getInstance().loadAll();
            DemoPane form = new DemoPane(player);
            form.setVisible(true);
        });
    }

    private void loadTheme() {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (UnsupportedLookAndFeelException e) {
            throw new RuntimeException(e);
        }
    }
}
