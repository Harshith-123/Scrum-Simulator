package com.groupesan.project.java.scrumsimulator.mainpackage.impl;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

public class DataPersistenceManager {

    private static final Logger LOGGER = Logger.getLogger(DataPersistenceManager.class.getName());
    private static final String JSON_FILE = "src/main/resources/simulation.JSON";
    private static DataPersistenceManager instance;

    private DataPersistenceManager() {}

    public static synchronized DataPersistenceManager getInstance() {
        if (instance == null) {
            instance = new DataPersistenceManager();
        }
        return instance;
    }

    public void loadAll() {
        JSONObject root = readRoot();
        if (root == null) root = new JSONObject();
        loadUserStories(root);
        loadSprints(root);
        // Register auto-save AFTER initial load to avoid redundant saves during seeding
        UserStoryStore.getInstance().addChangeListener(this::saveUserStories);
        SprintStore.getInstance().addChangeListener(this::saveSprints);
    }

    private void loadUserStories(JSONObject root) {
        JSONArray arr = root.optJSONArray("UserStories");
        if (arr == null || arr.length() == 0) {
            seedSampleUserStories();
            saveUserStories();
            return;
        }
        for (int i = 0; i < arr.length(); i++) {
            JSONObject obj = arr.getJSONObject(i);
            List<String> blockers = new ArrayList<>();
            List<Boolean> resolved = new ArrayList<>();
            JSONArray bArr = obj.optJSONArray("blockers");
            JSONArray rArr = obj.optJSONArray("blockerResolved");
            if (bArr != null) for (int j = 0; j < bArr.length(); j++) blockers.add(bArr.getString(j));
            if (rArr != null) for (int j = 0; j < rArr.length(); j++) resolved.add(rArr.getBoolean(j));
            UserStory us = UserStoryFactory.getInstance().createNewUserStory(
                obj.getString("name"),
                obj.optString("description", ""),
                obj.optDouble("pointValue", 1.0),
                obj.optDouble("businessValue", 0.0),
                obj.optString("assignStatus", "Unassigned")
            );
            us.setStatus(obj.optString("status", "New"));
            us.setSolution(obj.optString("solution", "NA"));
            us.setBlockers(blockers);
            us.setBlockerResolved(resolved);
            us.doRegister();
            UserStoryStore.getInstance().addUserStory(us);
        }
    }

    private void seedSampleUserStories() {
        String[][] samples = {
            {"predefinedUS1", "Sample description 1", "1.0", "0.0"},
            {"predefinedUS2", "Sample description 2", "2.0", "3.0"},
            {"predefinedUS3", "Sample description 3", "3.0", "7.0"}
        };
        for (String[] s : samples) {
            UserStory us = UserStoryFactory.getInstance().createNewUserStory(
                s[0], s[1], Double.parseDouble(s[2]), Double.parseDouble(s[3]), "Unassigned");
            us.doRegister();
            UserStoryStore.getInstance().addUserStory(us);
        }
    }

    private void loadSprints(JSONObject root) {
        JSONArray arr = root.optJSONArray("Sprints");
        if (arr == null) return;
        for (int i = 0; i < arr.length(); i++) {
            JSONObject obj = arr.getJSONObject(i);
            Sprint sprint = new Sprint(
                obj.getString("name"),
                obj.optString("description", ""),
                obj.optInt("length", 14),
                obj.optInt("number", i + 1),
                obj.optInt("id", i + 1),
                obj.optString("simulationId", "")
            );
            JSONArray usNames = obj.optJSONArray("userStoryNames");
            if (usNames != null) {
                for (int j = 0; j < usNames.length(); j++) {
                    UserStory us = UserStoryStore.getInstance().findUserStoryByName(usNames.getString(j));
                    if (us != null) sprint.addUserStory(us);
                }
            }
            SprintStore.getInstance().addSprint(sprint);
        }
    }

    public void saveUserStories() {
        JSONObject root = readRoot();
        if (root == null) root = new JSONObject();
        JSONArray arr = new JSONArray();
        for (UserStory us : UserStoryStore.getInstance().getUserStories()) {
            JSONObject obj = new JSONObject();
            obj.put("name", us.getName());
            obj.put("description", us.getDescription());
            obj.put("pointValue", us.getPointValue());
            obj.put("businessValue", us.getBusinessValue());
            obj.put("assignStatus", us.getAssignStatus());
            obj.put("status", us.getStatus());
            obj.put("solution", us.getSolution());
            JSONArray bArr = new JSONArray();
            JSONArray rArr = new JSONArray();
            for (String b : us.getBlockers()) bArr.put(b);
            for (Boolean r : us.getBlockerResolved()) rArr.put(r);
            obj.put("blockers", bArr);
            obj.put("blockerResolved", rArr);
            arr.put(obj);
        }
        root.put("UserStories", arr);
        writeRoot(root);
    }

    public void saveSprints() {
        JSONObject root = readRoot();
        if (root == null) root = new JSONObject();
        JSONArray arr = new JSONArray();
        for (Sprint s : SprintStore.getInstance().getSprints()) {
            JSONObject obj = new JSONObject();
            obj.put("id", s.getId());
            obj.put("name", s.getName());
            obj.put("description", s.getDescription());
            obj.put("length", s.getLength());
            obj.put("number", s.getNumber());
            obj.put("simulationId", s.getSimulationId());
            JSONArray usNames = new JSONArray();
            for (UserStory us : s.getUserStories()) usNames.put(us.getName());
            obj.put("userStoryNames", usNames);
            arr.put(obj);
        }
        root.put("Sprints", arr);
        writeRoot(root);
    }

    private JSONObject readRoot() {
        try (FileInputStream fis = new FileInputStream(JSON_FILE)) {
            return new JSONObject(new JSONTokener(fis));
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error reading simulation.JSON", e);
            return null;
        }
    }

    private void writeRoot(JSONObject root) {
        try (OutputStreamWriter w = new OutputStreamWriter(
                new FileOutputStream(JSON_FILE), StandardCharsets.UTF_8)) {
            w.write(root.toString(4));
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error writing simulation.JSON", e);
        }
    }
}
