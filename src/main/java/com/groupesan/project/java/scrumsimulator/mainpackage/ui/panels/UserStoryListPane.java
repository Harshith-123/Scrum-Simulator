package com.groupesan.project.java.scrumsimulator.mainpackage.ui.panels;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

import com.groupesan.project.java.scrumsimulator.mainpackage.impl.UserStory;
import com.groupesan.project.java.scrumsimulator.mainpackage.impl.UserStoryStore;
import com.groupesan.project.java.scrumsimulator.mainpackage.ui.widgets.BaseComponent;
import com.groupesan.project.java.scrumsimulator.mainpackage.ui.widgets.UserStoryWidget;

public class UserStoryListPane extends JFrame implements BaseComponent {

    private JPanel listPanel;

    public UserStoryListPane() {
        this.init();
        UserStoryStore.getInstance().addChangeListener(() ->
            SwingUtilities.invokeLater(this::refreshList));
    }

    @Override
    public void init() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setTitle("User Stories");
        setSize(1100, 500);
        setLocationRelativeTo(null);

        // Header bar
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(52, 73, 94));
        header.setBorder(new EmptyBorder(12, 16, 12, 16));
        JLabel titleLabel = new JLabel("User Stories");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        header.add(titleLabel, BorderLayout.WEST);

        JButton newUserStoryButton = new JButton("+ New User Story");
        newUserStoryButton.setBackground(new Color(46, 204, 113));
        newUserStoryButton.setForeground(Color.WHITE);
        newUserStoryButton.setOpaque(true);
        newUserStoryButton.setBorderPainted(false);
        newUserStoryButton.addActionListener(e -> new NewUserStoryForm().setVisible(true));
        header.add(newUserStoryButton, BorderLayout.EAST);

        // Column headers
        JPanel columnHeader = buildColumnHeader();

        // List panel
        listPanel = new JPanel(new GridBagLayout());
        listPanel.setBackground(Color.WHITE);
        listPanel.setBorder(new EmptyBorder(4, 0, 4, 0));

        JScrollPane scrollPane = new JScrollPane(listPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        JPanel center = new JPanel(new BorderLayout());
        center.add(columnHeader, BorderLayout.NORTH);
        center.add(scrollPane, BorderLayout.CENTER);

        setLayout(new BorderLayout());
        add(header, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);

        refreshList();
    }

    private JPanel buildColumnHeader() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(236, 240, 241));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(189, 195, 199)),
            new EmptyBorder(6, 10, 6, 10)));

        String[] cols = {"ID", "Points", "Name", "Description", "Biz Value", "Assign Status", "Status", "Blockers", "Solution", "Blocker Status"};
        double[] weights = {0.2, 0.1, 0.2, 0.3, 0.1, 0.2, 0.1, 0.2, 0.2, 0.3};

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(0, 10, 0, 10);

        for (int i = 0; i < cols.length; i++) {
            gbc.gridx = i;
            gbc.weightx = weights[i];
            JLabel lbl = new JLabel(cols[i]);
            lbl.setFont(new Font("SansSerif", Font.BOLD, 12));
            lbl.setForeground(new Color(80, 80, 80));
            panel.add(lbl, gbc);
        }
        return panel;
    }

    private void refreshList() {
        listPanel.removeAll();
        java.util.List<UserStory> stories = UserStoryStore.getInstance().getUserStories();

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(0, 0, 0, 0);

        for (int i = 0; i < stories.size(); i++) {
            UserStoryWidget widget = new UserStoryWidget(stories.get(i));
            widget.setBackground(i % 2 == 0 ? Color.WHITE : new Color(248, 249, 250));
            widget.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(230, 230, 230)),
                new EmptyBorder(4, 10, 4, 10)));
            gbc.gridy = i;
            gbc.weighty = 0;
            listPanel.add(widget, gbc);
        }

        // filler to push rows to top
        gbc.gridy = stories.size();
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        listPanel.add(new JPanel(), gbc);

        listPanel.revalidate();
        listPanel.repaint();
    }
}
