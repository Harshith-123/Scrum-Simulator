package com.groupesan.project.java.scrumsimulator.mainpackage.ui.panels;

import com.groupesan.project.java.scrumsimulator.mainpackage.impl.UserStory;
import com.groupesan.project.java.scrumsimulator.mainpackage.impl.UserStoryStore;
import com.groupesan.project.java.scrumsimulator.mainpackage.state.UserStoryStateManager;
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
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

public class UpdateUserStoryPanel extends JFrame {

    private JComboBox<UserStory> userStoryComboBox;
    private JComboBox<String> statusComboBox;

    private static final String[] STATUS_OPTIONS = {"New", "In Progress", "Ready for Test", "Completed"};
    private static final Color[] STATUS_COLORS = {
        new Color(52, 152, 219),
        new Color(243, 156, 18),
        new Color(155, 89, 182),
        new Color(39, 174, 96)
    };

    public UpdateUserStoryPanel() {
        init();
        UserStoryStore.getInstance().addChangeListener(() ->
            SwingUtilities.invokeLater(this::refreshComboBox));
    }

    private void init() {
        setTitle("Update User Story Status");
        setSize(460, 280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        buildUI();
    }

    private void buildUI() {
        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(44, 62, 80));
        header.setBorder(new EmptyBorder(12, 16, 12, 16));
        JLabel title = new JLabel("Update User Story Status");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        header.add(title, BorderLayout.WEST);

        // Form
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(new EmptyBorder(20, 24, 12, 24));

        GridBagConstraints lc = new GridBagConstraints();
        lc.anchor = GridBagConstraints.WEST;
        lc.insets = new Insets(10, 0, 10, 14);
        lc.gridx = 0;

        GridBagConstraints fc = new GridBagConstraints();
        fc.fill = GridBagConstraints.HORIZONTAL;
        fc.weightx = 1.0;
        fc.insets = new Insets(10, 0, 10, 0);
        fc.gridx = 1;

        // User story dropdown
        userStoryComboBox = new JComboBox<>(
            UserStoryStore.getInstance().getUserStories().toArray(new UserStory[0]));
        lc.gridy = 0; fc.gridy = 0;
        form.add(fieldLabel("User Story:"), lc);
        form.add(userStoryComboBox, fc);

        // Status dropdown
        statusComboBox = new JComboBox<>(STATUS_OPTIONS);
        lc.gridy = 1; fc.gridy = 1;
        form.add(fieldLabel("New Status:"), lc);
        form.add(statusComboBox, fc);

        // Status legend
        JPanel legend = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 0));
        legend.setBackground(Color.WHITE);
        for (int i = 0; i < STATUS_OPTIONS.length; i++) {
            JLabel dot = new JLabel("●  " + STATUS_OPTIONS[i]);
            dot.setFont(new Font("SansSerif", Font.PLAIN, 11));
            dot.setForeground(STATUS_COLORS[i]);
            legend.add(dot);
        }
        GridBagConstraints legendGbc = new GridBagConstraints();
        legendGbc.gridx = 0; legendGbc.gridy = 2; legendGbc.gridwidth = 2;
        legendGbc.fill = GridBagConstraints.HORIZONTAL;
        legendGbc.insets = new Insets(0, 0, 4, 0);
        form.add(legend, legendGbc);

        // Buttons
        JPanel btnPanel = new JPanel(new BorderLayout());
        btnPanel.setBackground(Color.WHITE);
        btnPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)),
            new EmptyBorder(10, 24, 10, 24)));

        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.addActionListener(e -> dispose());

        JButton updateBtn = new JButton("Update Status");
        updateBtn.setBackground(new Color(52, 152, 219));
        updateBtn.setForeground(Color.WHITE);
        updateBtn.setOpaque(true);
        updateBtn.setBorderPainted(false);
        updateBtn.addActionListener(e -> onUpdate());

        JPanel btnRight = new JPanel();
        btnRight.setBackground(Color.WHITE);
        btnRight.add(cancelBtn);
        btnRight.add(updateBtn);
        btnPanel.add(btnRight, BorderLayout.EAST);

        setLayout(new BorderLayout());
        add(header, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);
    }

    private JLabel fieldLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 13));
        return lbl;
    }

    private void onUpdate() {
        UserStory selected = (UserStory) userStoryComboBox.getSelectedItem();
        String status = (String) statusComboBox.getSelectedItem();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "No user stories available.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        selected.setStatus(status);
        UserStoryStateManager.updateUserStoryStatus(selected.getDescription(), status);
        JOptionPane.showMessageDialog(this,
            "\"" + selected.getName() + "\" updated to: " + status,
            "Status Updated", JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }

    private void refreshComboBox() {
        if (userStoryComboBox == null) return;
        userStoryComboBox.removeAllItems();
        for (UserStory us : UserStoryStore.getInstance().getUserStories()) {
            userStoryComboBox.addItem(us);
        }
    }
}
