package com.groupesan.project.java.scrumsimulator.mainpackage.ui.panels;

import com.groupesan.project.java.scrumsimulator.mainpackage.impl.UserStory;
import com.groupesan.project.java.scrumsimulator.mainpackage.impl.UserStoryStore;
import com.groupesan.project.java.scrumsimulator.mainpackage.state.UserStoryDeletedState;
import com.groupesan.project.java.scrumsimulator.mainpackage.ui.widgets.BaseComponent;
import com.groupesan.project.java.scrumsimulator.mainpackage.utils.CustomConstraints;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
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

public class EditUserStoryForm extends JFrame implements BaseComponent {

    private static final Double[] POINTS_LIST = {1.0, 2.0, 3.0, 5.0, 8.0, 11.0, 19.0, 30.0, 49.0};
    private static final Double[] BV_LIST     = {0.0, 1.0, 3.0, 7.0, 11.0, 17.0, 23.0};

    private final UserStory userStory;
    private JTextField nameField;
    private JTextArea descArea;
    private JComboBox<Double> pointsCombo;
    private JComboBox<Double> bvCombo;

    public EditUserStoryForm(UserStory userStory) {
        this.userStory = userStory;
        this.init();
    }

    @Override
    public void init() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setTitle("Edit User Story — " + userStory.getId().toString());
        setSize(540, 380);
        setLocationRelativeTo(null);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(44, 62, 80));
        header.setBorder(new EmptyBorder(12, 16, 12, 16));
        JLabel title = new JLabel("Edit User Story");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        JLabel idLabel = new JLabel("ID: " + userStory.getId().toString());
        idLabel.setForeground(new Color(180, 190, 200));
        idLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        header.add(title, BorderLayout.WEST);
        header.add(idLabel, BorderLayout.EAST);

        // Form
        nameField   = new JTextField(userStory.getName());
        descArea    = new JTextArea(userStory.getDescription(), 4, 20);
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        pointsCombo = new JComboBox<>(POINTS_LIST);
        pointsCombo.setSelectedItem(userStory.getPointValue());
        bvCombo     = new JComboBox<>(BV_LIST);
        bvCombo.setSelectedItem(userStory.getBusinessValue());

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
        form.add(label("Name:"), lc);
        form.add(nameField, fc);

        lc.gridy = 1; fc.gridy = 1;
        fc.weighty = 1.0; fc.fill = GridBagConstraints.BOTH;
        form.add(label("Description:"), lc);
        form.add(new JScrollPane(descArea), fc);

        lc.gridy = 2; fc.gridy = 2;
        fc.weighty = 0; fc.fill = GridBagConstraints.HORIZONTAL;
        form.add(label("Story Points:"), lc);
        form.add(pointsCombo, fc);

        lc.gridy = 3; fc.gridy = 3;
        form.add(label("Business Value:"), lc);
        form.add(bvCombo, fc);

        // Buttons
        JPanel btnPanel = new JPanel(new BorderLayout());
        btnPanel.setBackground(Color.WHITE);
        btnPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)),
            new EmptyBorder(10, 20, 10, 20)));

        JButton deleteBtn = new JButton("Delete");
        deleteBtn.setBackground(new Color(231, 76, 60));
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.setOpaque(true);
        deleteBtn.setBorderPainted(false);
        deleteBtn.addActionListener(e -> onDelete());

        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.addActionListener(e -> dispose());

        JButton saveBtn = new JButton("Save Changes");
        saveBtn.setBackground(new Color(39, 174, 96));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setOpaque(true);
        saveBtn.setBorderPainted(false);
        saveBtn.addActionListener(e -> onSave());

        JPanel leftBtns  = new JPanel();
        leftBtns.setBackground(Color.WHITE);
        leftBtns.add(deleteBtn);

        JPanel rightBtns = new JPanel();
        rightBtns.setBackground(Color.WHITE);
        rightBtns.add(cancelBtn);
        rightBtns.add(saveBtn);

        btnPanel.add(leftBtns,  BorderLayout.WEST);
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
        String desc = descArea.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (desc.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Description cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        userStory.setName(name);
        userStory.setDescription(desc);
        userStory.setPointValue((Double) pointsCombo.getSelectedItem());
        userStory.setBusinessValue((Double) bvCombo.getSelectedItem());
        // notify all listeners so UserStoryListPane refreshes
        UserStoryStore.getInstance().notifyChange();
        dispose();
    }

    private void onDelete() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Delete \"" + userStory.getName() + "\"? This cannot be undone.",
            "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION) {
            userStory.changeState(new UserStoryDeletedState(userStory));
            UserStoryStore.getInstance().removeUserStory(userStory); // notifies listeners
            dispose();
        }
    }
}
