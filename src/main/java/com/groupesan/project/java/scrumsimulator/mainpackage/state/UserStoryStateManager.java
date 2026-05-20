package com.groupesan.project.java.scrumsimulator.mainpackage.state;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class UserStoryStateManager {

    private static final Logger LOGGER = Logger.getLogger(UserStoryStateManager.class.getName());
    private static final String FILE_PATH = "src/main/resources/Simulation.json";

    public static List<String> getUserStories() {
        List<String> userStories = new ArrayList<>();
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode root = objectMapper.readTree(new File(FILE_PATH));
            JsonNode sprints = root.path("Simulation").path("Sprints");
            for (JsonNode sprint : sprints) {
                for (JsonNode userStory : sprint.path("User Stories")) {
                    userStories.add(userStory.path("Description").asText());
                }
            }
        } catch (IOException e) {
            LOGGER.log(Level.WARNING, "Error reading user stories from JSON", e);
        }
        return userStories;
    }

    public static void updateUserStoryStatus(String userStoryDescription, String newStatus) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode root = objectMapper.readTree(new File(FILE_PATH));
            JsonNode sprints = root.path("Simulation").path("Sprints");
            for (JsonNode sprint : sprints) {
                for (JsonNode userStory : sprint.path("User Stories")) {
                    if (userStory.path("Description").asText().equals(userStoryDescription)) {
                        ((com.fasterxml.jackson.databind.node.ObjectNode) userStory)
                                .put("Status", newStatus);
                        break;
                    }
                }
            }
            objectMapper.writeValue(new File(FILE_PATH), root);
        } catch (IOException e) {
            LOGGER.log(Level.WARNING, "Error updating user story status in JSON", e);
        }
    }
}
