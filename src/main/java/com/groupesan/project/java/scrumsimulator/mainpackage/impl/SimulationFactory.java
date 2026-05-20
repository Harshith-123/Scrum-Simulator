package com.groupesan.project.java.scrumsimulator.mainpackage.impl;

import com.groupesan.project.java.scrumsimulator.mainpackage.core.Simulation;
import com.groupesan.project.java.scrumsimulator.mainpackage.core.Teacher;

public class SimulationFactory {
    private static volatile SimulationFactory simulationFactory;

    public static SimulationFactory geSimulationFactory() {
        if (simulationFactory == null) {
            synchronized (SimulationFactory.class) {
                if (simulationFactory == null) {
                    simulationFactory = new SimulationFactory();
                }
            }
        }
        return simulationFactory;
    }

    private SimulationFactory() {}

    public Simulation createNewSimulation(String name, Teacher teacher) {
        Simulation newSimulation = new Simulation(name, teacher, 0);
        return newSimulation;
    }
}
