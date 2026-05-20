package com.groupesan.project.java.scrumsimulator.mainpackage.ui.utils;

import com.groupesan.project.java.scrumsimulator.mainpackage.ui.dialogs.simulation.SimulationWizard;
import java.util.logging.Logger;

public class WizardManager {
    private static final Logger LOGGER = Logger.getLogger(WizardManager.class.getName());
    private static WizardManager instance = null;

    private WizardManager() {}

    public static synchronized WizardManager get() {
        if (instance == null) {
            instance = new WizardManager();
        }
        return instance;
    }

    public void showSimulationWizard() {
        new SimulationWizard(
                        simulation -> LOGGER.info(simulation.toString()))
                .setVisible(true);
    }
}
