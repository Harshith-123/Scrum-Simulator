package com.groupesan.project.java.scrumsimulator.mainpackage.ui.panels;

import com.groupesan.project.java.scrumsimulator.mainpackage.impl.Sprint;
import com.groupesan.project.java.scrumsimulator.mainpackage.impl.UserStory;
import com.groupesan.project.java.scrumsimulator.mainpackage.impl.UserStoryStore;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.EmptyBorder;

public class EditSprintForm extends JFrame {

    private final Sprint sprint;
    private JTextField nameField;
    private JTextField descriptionField;
    private JSpinner durationSpinner;
    private JList<UserStory> userStoryList;
    private DefaultListModel<UserStory> listModel;

    public EditSprintForm(Sprint sprint) {
        this.sprint = sprint;
        init();
    }

    private void init() {
        setTitle("Edit Sprint — " + sprint.getName());
        setSize(500, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(44, 62, 80));
        header.setBorder(new EmptyBorder(12, 16, 12, 16));
        JLabel title = new JLabel("Edit Sprint");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        JLabel idLabel = new JLabel("Sprint #" + sprint.getId());
        idLabel.setForeground(new Color(180, 190, 200));
        idLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        header.add(title, BorderLayout.WEST);
        header.add(idLabel, BorderLayout.EAST);

        // Form
        nameField        = new JTextField(sprint.getName());
        descriptionField = new JTextField(sprint.getDescription());
        durationSpinner  = new JSpinner(new SpinnerNumberModel(
            Math.max(sprint.getLength(), 1), 1, 999, 1));

        // User story multi-select from store
        listModel = new DefaultListModel<>();
        List<UserStory> allStories = UserStoryStore.getInstance().getUserStories();
        for (UserStory us : allStories) {
            listModel.addElement(us);
        }
        userStoryList = new JList<>(listModel);
        userStoryList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

        // Pre-select stories already in this sprint
        List<UserStory> sprintStories = sprint.getUserStories();
        int[] indices = new int[sprintStories.size()];
        int count = 0;
        for (int i = 0; i < allStories.size(); i++) {
            for (UserStory ss : sprintStories) {
                if (allStories.get(i).toString().equals(ss.toString())) {
                    indices[count++] = i;
                }
            }
        }
        userStoryList.setSelectedIndices(java.util.Arrays.copyOf(indices, count));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(new EmptyBorder(16, 20, 8, 20));

        GridBagConstraints lc = new GridBagConstraints();
        lc.anchor = GridBagConstraints.NORTHWEST;
        lc.insets = new Insets(8, 0, 8, 12);
        lc.gridx  = 0;

        GridBagConstraints fc = new GridBagConstraints();
        fc.fill    = GridBagConstraints.HORIZONTAL;
        fc.weightx = 1.0;
        fc.insets  = new Insets(8, 0, 8, 0);
        fc.gridx   = 1;

        lc.gridy = 0; fc.gridy = 0;
        form.add(label("Sprint Name:"), lc);
        form.add(nameField, fc);

        lc.gridy = 1; fc.gridy = 1;
        form.add(label("Description:"), lc);
        form.add(descriptionField, fc);

        lc.gridy = 2; fc.gridy = 2;
        form.add(label("Length (Days):"), lc);
        form.add(durationSpinner, fc);

        lc.gridy = 3; fc.gridy = 3;
        lc.anchor = GridBagConstraints.NORTHWEST;
        fc.weighty = 1.0; fc.fill = GridBagConstraints.BOTH;
        form.add(label("User Stories:"), lc);
        JScrollPane sp = new JScrollPane(userStoryList);
        sp.setPreferredSize(new java.awt.Dimension(200, 100));
        form.add(sp, fc);

        // Buttons
        JPanel btnPanel = new JPanel(new BorderLayout());
        btnPanel.setBackground(Color.WHITE);
        btnPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)),
            new EmptyBorder(10, 20, 10, 20)));

        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.addActionListener(e -> dispose());

        JButton saveBtn = new JButton("Save Changes");
        saveBtn.setBackground(new Color(39, 174, 96));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setOpaque(true);
        saveBtn.setBorderPainted(false);
        saveBtn.addActionListener(e -> onSave());

        JPanel rightBtns = new JPanel();
        rightBtns.setBackground(Color.WHITE);
        rightBtns.add(cancelBtn);
        rightBtns.add(saveBtn);
        btnPanel.add(rightBtns, BorderLayout.EAST);

        setLayout(new BorderLayout());
        add(header,   BorderLayout.NORTH);
        add(form,     BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);
    }

    private JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.PLAIN, 13));
        return l;
    }

    private void onSave() {
        String name = nameField.getText().trim();
        String desc = descriptionField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Sprint name cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        sprint.setName(name);
        sprint.setDescription(desc);
        sprint.setLength((Integer) durationSpinner.getValue());

        // Replace user stories with selected ones from the store
        sprint.clearUserStories();
        for (UserStory us : userStoryList.getSelectedValuesList()) {
            us.setAssignStatus("Assigned");
            sprint.addUserStory(us);
        }

        JOptionPane.showMessageDialog(this, "Sprint updated successfully!", "Saved", JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }
}
