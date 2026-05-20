package com.groupesan.project.java.scrumsimulator.mainpackage.ui.widgets;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import com.groupesan.project.java.scrumsimulator.mainpackage.impl.Sprint;

public class SprintWidget extends JPanel implements BaseComponent {

    private static final Color BTN_COLOR = new Color(52, 152, 219);
    private static final Font ROW_FONT   = new Font("SansSerif", Font.PLAIN, 13);

    private JLabel id;
    private JLabel name;
    private JLabel desc;
    private JLabel len;
    private JLabel remaining;
    private JLabel numUserStories;
    private JButton viewDetailsButton;

    public SprintWidget(Sprint sprint) {
        id             = styledLabel(String.valueOf(sprint.getId()));
        name           = styledLabel(sprint.getName());
        desc           = styledLabel(sprint.getDescription());
        len            = styledLabel(sprint.getLength() + " days");
        remaining      = styledLabel(sprint.getDaysRemaining() + " days");
        numUserStories = styledLabel(String.valueOf(sprint.getUserStories().size()));

        viewDetailsButton = new JButton("View Details");
        viewDetailsButton.setBackground(BTN_COLOR);
        viewDetailsButton.setForeground(Color.WHITE);
        viewDetailsButton.setOpaque(true);
        viewDetailsButton.setBorderPainted(false);
        viewDetailsButton.setFocusPainted(false);
        viewDetailsButton.setFont(new Font("SansSerif", Font.PLAIN, 12));
        viewDetailsButton.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));

        this.init();
    }

    @Override
    public void init() {
        setLayout(new GridBagLayout());
        setOpaque(true);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 10, 6, 10);

        gbc.gridx = 0; gbc.weightx = 0.05; add(id, gbc);
        gbc.gridx = 1; gbc.weightx = 0.18; add(name, gbc);
        gbc.gridx = 2; gbc.weightx = 0.35; add(desc, gbc);
        gbc.gridx = 3; gbc.weightx = 0.10; add(len, gbc);
        gbc.gridx = 4; gbc.weightx = 0.10; add(remaining, gbc);
        gbc.gridx = 5; gbc.weightx = 0.10; add(numUserStories, gbc);
        gbc.gridx = 6; gbc.weightx = 0.12; gbc.fill = GridBagConstraints.NONE;
        add(viewDetailsButton, gbc);
    }

    private JLabel styledLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(ROW_FONT);
        lbl.setForeground(new Color(50, 50, 50));
        return lbl;
    }

    public void addViewDetailsButtonListener(ActionListener listener) {
        viewDetailsButton.addActionListener(listener);
    }
}
