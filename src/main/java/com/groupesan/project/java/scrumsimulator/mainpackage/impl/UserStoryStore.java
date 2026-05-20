package com.groupesan.project.java.scrumsimulator.mainpackage.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserStoryStore {

    private static UserStoryStore userStoryStore;
    private List<UserStory> userStories;
    private final List<Runnable> changeListeners = new ArrayList<>();

    private UserStoryStore() {
        userStories = new ArrayList<>();
    }

    public static synchronized UserStoryStore getInstance() {
        if (userStoryStore == null) {
            userStoryStore = new UserStoryStore();
        }
        return userStoryStore;
    }

    public void addChangeListener(Runnable listener) {
        changeListeners.add(listener);
    }

    private void notifyListeners() {
        changeListeners.forEach(Runnable::run);
    }

    public void notifyChange() {
        notifyListeners();
    }

    public void addUserStory(UserStory userStory) {
        userStories.add(userStory);
        notifyListeners();
    }

    public void removeUserStory(UserStory story) {
        userStories.remove(story);
        notifyListeners();
    }

    public List<UserStory> getUserStories() {
        return new ArrayList<>(userStories);
    }

    public void updateUserStory(UserStory updatedUserStory) {
        for (int i = 0; i < userStories.size(); i++) {
            UserStory story = userStories.get(i);
            if (story.getId().equals(updatedUserStory.getId())) {
                userStories.set(i, updatedUserStory);
                break;
            }
        }
    }

    // Method to find a UserStory by its name
    public UserStory findUserStoryByName(String name) {
        Optional<UserStory> userStory = userStories.stream()
            .filter(story -> story.getName().equals(name))
            .findFirst();
        return userStory.orElse(null);
    }
}
