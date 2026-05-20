package com.groupesan.project.java.scrumsimulator.mainpackage.impl;

import java.util.ArrayList;
import java.util.List;

public class SprintStore {
    private static SprintStore sprintStore;

    public static synchronized SprintStore getInstance() {
        if (sprintStore == null) {
            sprintStore = new SprintStore();
        }
        return sprintStore;
    }

    private List<Sprint> sprints;
    private final List<Runnable> changeListeners = new ArrayList<>();

    private SprintStore() {
        sprints = new ArrayList<>();
    }

    public void addChangeListener(Runnable listener) {
        changeListeners.add(listener);
    }

    private void notifyListeners() {
        changeListeners.forEach(Runnable::run);
    }

    public void addSprint(Sprint sprint) {
        sprints.add(sprint);
        notifyListeners();
    }

    public void removeSprint(Sprint sprint) {
        sprints.remove(sprint);
        notifyListeners();
    }

    public List<Sprint> getSprints() {
        return new ArrayList<>(sprints);
    }

    public List<Sprint> getSprintsForSimulation(String simulationId) {
        List<Sprint> result = new ArrayList<>();
        for (Sprint s : sprints) {
            if (simulationId.equals(s.getSimulationId())) result.add(s);
        }
        return result;
    }
}
