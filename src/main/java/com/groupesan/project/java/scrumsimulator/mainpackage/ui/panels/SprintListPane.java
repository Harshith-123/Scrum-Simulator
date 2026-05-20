package com.groupesan.project.java.scrumsimulator.mainpackage.ui.panels;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

import com.groupesan.project.java.scrumsimulator.mainpackage.impl.Sprint;
import com.groupesan.project.java.scrumsimulator.mainpackage.impl.SprintStore;
import com.groupesan.project.java.scrumsimulator.mainpackage.impl.UserStory;
import com.groupesan.project.java.scrumsimulator.mainpackage.ui.widgets.BaseComponent;
import com.groupesan.project.java.scrumsimulator.mainpackage.ui.widgets.SprintWidget;

public class SprintListPane extends JFrame implements BaseComponent {

    private static final Color HEADER_BG  = new Color(44, 62, 80);
    private static final Color COL_HDR_BG = new Color(236, 240, 241);
    private static final Color ROW_ODD    = Color.WHITE;
    private static final Color ROW_EVEN   = new Color(248, 249, 250);
    private static final Color DIVIDER    = new Color(220, 220, 220);

    private List<SprintWidget> widgets = new ArrayList<>();
    private JPanel listPanel;

    public SprintListPane() {
        this.init();
    }

    @Override
    public void init() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setTitle("Sprints");
        setSize(900, 500);
        setLocationRelativeTo(null);

        // ── Header bar ──────────────────────────────────────────────────────
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HEADER_BG);
        header.setBorder(new EmptyBorder(12, 16, 12, 16));

        JLabel titleLabel = new JLabel("Sprint List");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        header.add(titleLabel, BorderLayout.WEST);

        JPanel headerBtns = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));
        headerBtns.setOpaque(false);
        headerBtns.add(styledButton("Edit Sprint", new Color(243, 156, 18), e -> onEditSprint()));
        headerBtns.add(styledButton("+ New Sprint", new Color(46, 204, 113), e -> onNewSprint()));
        header.add(headerBtns, BorderLayout.EAST);

        // ── Column header row ────────────────────────────────────────────────
        JPanel colHeader = buildColumnHeader();

        // ── List panel ───────────────────────────────────────────────────────
        listPanel = new JPanel(new GridBagLayout());
        listPanel.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(listPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        JPanel center = new JPanel(new BorderLayout());
        center.add(colHeader, BorderLayout.NORTH);
        center.add(scrollPane, BorderLayout.CENTER);

        setLayout(new BorderLayout());
        add(header, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);

        refreshSprints();
    }

    // ── Column header ────────────────────────────────────────────────────────
    private JPanel buildColumnHeader() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(COL_HDR_BG);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(189, 195, 199)),
            new EmptyBorder(7, 10, 7, 10)));

        String[] cols    = {"ID", "Name", "Description", "Length", "Remaining", "Stories", "Action"};
        double[] weights = {0.05,  0.18,   0.35,          0.10,     0.10,        0.10,      0.12};

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = 0;
        gbc.fill  = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(0, 10, 0, 10);

        for (int i = 0; i < cols.length; i++) {
            gbc.gridx   = i;
            gbc.weightx = weights[i];
            JLabel lbl = new JLabel(cols[i]);
            lbl.setFont(new Font("SansSerif", Font.BOLD, 12));
            lbl.setForeground(new Color(60, 60, 60));
            panel.add(lbl, gbc);
        }
        return panel;
    }

    // ── Refresh list ─────────────────────────────────────────────────────────
    private void refreshSprints() {
        listPanel.removeAll();
        widgets.clear();

        List<Sprint> sprints = SprintStore.getInstance().getSprints();

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx   = 0;
        gbc.fill    = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.weighty = 0;

        for (int i = 0; i < sprints.size(); i++) {
            Sprint sprint = sprints.get(i);
            SprintWidget widget = new SprintWidget(sprint);
            widget.setBackground(i % 2 == 0 ? ROW_ODD : ROW_EVEN);
            widget.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, DIVIDER),
                new EmptyBorder(2, 0, 2, 0)));

            final Sprint s = sprint;
            widget.addViewDetailsButtonListener(e -> displaySprintDetails(s));
            widgets.add(widget);

            gbc.gridy = i;
            listPanel.add(widget, gbc);
        }

        // filler to push rows to top
        GridBagConstraints filler = new GridBagConstraints();
        filler.gridx = 0; filler.gridy = sprints.size();
        filler.weightx = 1.0; filler.weighty = 1.0;
        filler.fill = GridBagConstraints.BOTH;
        listPanel.add(new JPanel(), filler);

        listPanel.revalidate();
        listPanel.repaint();
    }

    // ── Button actions ───────────────────────────────────────────────────────
    private void onNewSprint() {
        NewSprintForm form = new NewSprintForm();
        form.setVisible(true);
        form.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                SwingUtilities.invokeLater(() -> refreshSprints());
            }
        });
    }

    private void onEditSprint() {
        List<Sprint> sprints = SprintStore.getInstance().getSprints();
        if (sprints.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No sprints available to edit.");
            return;
        }
        JList<Sprint> sprintList = new JList<>(sprints.toArray(new Sprint[0]));
        sprintList.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        int result = JOptionPane.showConfirmDialog(this, new JScrollPane(sprintList),
                "Select a Sprint to Edit", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION && !sprintList.isSelectionEmpty()) {
            new EditSprintForm(sprintList.getSelectedValue()).setVisible(true);
        }
    }

    // ── Sprint details dialog ────────────────────────────────────────────────
    private void displaySprintDetails(Sprint sprint) {
        StringBuilder sb = new StringBuilder();
        sb.append("Sprint ID : ").append(sprint.getId()).append("\n")
          .append("Name      : ").append(sprint.getName()).append("\n")
          .append("Description: ").append(sprint.getDescription()).append("\n")
          .append("Length    : ").append(sprint.getLength()).append(" days\n")
          .append("Remaining : ").append(sprint.getDaysRemaining()).append(" days\n")
          .append("Stories   : ").append(sprint.getUserStories().size()).append("\n");

        if (!sprint.getUserStories().isEmpty()) {
            sb.append("\nUser Stories:\n");
            for (UserStory us : sprint.getUserStories()) {
                sb.append("  • ").append(us.getName())
                  .append("  [").append(us.getPointValue()).append(" pts]")
                  .append("  Status: ").append(us.getStatus()).append("\n");
            }
        }
        JOptionPane.showMessageDialog(this, sb.toString(), "Sprint Details", JOptionPane.INFORMATION_MESSAGE);
    }

    // ── Helper ───────────────────────────────────────────────────────────────
    private JButton styledButton(String text, Color bg, java.awt.event.ActionListener action) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.PLAIN, 12));
        btn.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));
        btn.addActionListener(action);
        return btn;
    }
}
