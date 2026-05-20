package com.groupesan.project.java.scrumsimulator.mainpackage.ui.panels;

import com.groupesan.project.java.scrumsimulator.mainpackage.impl.UserStory;
import com.groupesan.project.java.scrumsimulator.mainpackage.impl.UserStoryFactory;
import com.groupesan.project.java.scrumsimulator.mainpackage.impl.UserStoryStore;
import com.groupesan.project.java.scrumsimulator.mainpackage.ui.widgets.BaseComponent;
import com.groupesan.project.java.scrumsimulator.mainpackage.utils.CustomConstraints;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.logging.Logger;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class NewUserStoryForm extends JFrame implements BaseComponent {

    private static final Logger LOGGER = Logger.getLogger(NewUserStoryForm.class.getName());
    Double[] pointsList = {1.0, 2.0, 3.0, 5.0, 8.0, 11.0, 19.0, 30.0, 49.0};
    Double[] bvList = {0.0, 1.0, 3.0, 7.0, 11.0, 17.0, 23.0};

    private JTextField nameField;
    private JTextArea descArea;
    private JComboBox<Double> pointsCombo;
    private JComboBox<Double> bvCombo;
    private boolean isSubmitted = false;

    public NewUserStoryForm() {
        this.init();
    }

    public void init() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setTitle("New User Story");
        setSize(550, 380);
        setLocationRelativeTo(null);

        nameField = new JTextField();
        descArea = new JTextArea(4, 20);
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        pointsCombo = new JComboBox<>(pointsList);
        bvCombo = new JComboBox<>(bvList);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(52, 73, 94));
        header.setBorder(new EmptyBorder(12, 16, 12, 16));
        JLabel title = new JLabel("Create New User Story");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        header.add(title, BorderLayout.WEST);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new EmptyBorder(16, 16, 8, 16));

        GridBagConstraints labelGbc = new GridBagConstraints();
        labelGbc.anchor = GridBagConstraints.WEST;
        labelGbc.insets = new Insets(6, 0, 6, 10);
        labelGbc.gridx = 0;

        GridBagConstraints fieldGbc = new GridBagConstraints();
        fieldGbc.fill = GridBagConstraints.HORIZONTAL;
        fieldGbc.weightx = 1.0;
        fieldGbc.insets = new Insets(6, 0, 6, 0);
        fieldGbc.gridx = 1;

        labelGbc.gridy = 0; fieldGbc.gridy = 0;
        formPanel.add(new JLabel("Name:"), labelGbc);
        formPanel.add(nameField, fieldGbc);

        labelGbc.gridy = 1; fieldGbc.gridy = 1;
        labelGbc.anchor = GridBagConstraints.NORTHWEST;
        fieldGbc.weighty = 1.0; fieldGbc.fill = GridBagConstraints.BOTH;
        formPanel.add(new JLabel("Description:"), labelGbc);
        formPanel.add(new JScrollPane(descArea), fieldGbc);

        labelGbc.gridy = 2; fieldGbc.gridy = 2;
        labelGbc.anchor = GridBagConstraints.WEST;
        fieldGbc.weighty = 0; fieldGbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(new JLabel("Story Points:"), labelGbc);
        formPanel.add(pointsCombo, fieldGbc);

        labelGbc.gridy = 3; fieldGbc.gridy = 3;
        formPanel.add(new JLabel("Business Value:"), labelGbc);
        formPanel.add(bvCombo, fieldGbc);

        JPanel buttonPanel = new JPanel(new BorderLayout());
        buttonPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)),
            new EmptyBorder(10, 16, 10, 16)));

        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> { isSubmitted = false; dispose(); });

        JButton submitButton = new JButton("Create Story");
        submitButton.setBackground(new Color(52, 152, 219));
        submitButton.setForeground(Color.WHITE);
        submitButton.setOpaque(true);
        submitButton.addActionListener(e -> onSubmit());

        JPanel btnRight = new JPanel();
        btnRight.add(cancelButton);
        btnRight.add(submitButton);
        buttonPanel.add(btnRight, BorderLayout.EAST);

        setLayout(new BorderLayout());
        add(header, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void onSubmit() {
        String name = nameField.getText().trim();
        String description = descArea.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (description.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Description cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        isSubmitted = true;
        UserStory userStory = buildUserStory();
        UserStoryStore.getInstance().addUserStory(userStory);
        LOGGER.info(userStory.toString());
        dispose();
    }

    private UserStory buildUserStory() {
        String name = nameField.getText();
        String description = descArea.getText();
        Double points = (Double) pointsCombo.getSelectedItem();
        Double businessValue = (Double) bvCombo.getSelectedItem();
        UserStory userStory = UserStoryFactory.getInstance()
                .createNewUserStory(name, description, points, businessValue, "Unassigned");
        userStory.setAssignStatus("Unassigned");
        userStory.doRegister();
        return userStory;
    }

    public UserStory getUserStoryObject() {
        return isSubmitted ? buildUserStory() : null;
    }
}
