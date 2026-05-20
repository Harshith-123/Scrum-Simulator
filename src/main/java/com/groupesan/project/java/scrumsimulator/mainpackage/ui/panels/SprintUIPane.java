package com.groupesan.project.java.scrumsimulator.mainpackage.ui.panels;

import com.groupesan.project.java.scrumsimulator.mainpackage.core.Player;
import com.groupesan.project.java.scrumsimulator.mainpackage.impl.UserStory;
import com.groupesan.project.java.scrumsimulator.mainpackage.impl.UserStoryStore;
import com.groupesan.project.java.scrumsimulator.mainpackage.state.UserStorySelectedState;
import com.groupesan.project.java.scrumsimulator.mainpackage.state.UserStoryUnselectedState;
import com.groupesan.project.java.scrumsimulator.mainpackage.ui.widgets.BaseComponent;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

public class SprintUIPane extends JFrame implements BaseComponent {

    private static final int MAX_IN_PROGRESS = 2;

    private static final Color HEADER_BG  = new Color(44, 62, 80);
    private static final Color COL_HDR_BG = new Color(236, 240, 241);
    private static final Color ROW_ODD    = Color.WHITE;
    private static final Color ROW_EVEN   = new Color(248, 249, 250);
    private static final Color DIVIDER    = new Color(220, 220, 220);
    private static final Color ACCENT     = new Color(52, 152, 219);
    private static final Color SUCCESS    = new Color(39, 174, 96);
    private static final Color DANGER     = new Color(231, 76, 60);
    private static final Color WARN_COLOR = new Color(192, 57, 43);

    private final Player currentPlayer;
    private JPanel availablePanel;
    private JPanel selectedPanel;
    private JLabel warningLabel;
    private JLabel availableCountLabel;
    private JLabel selectedCountLabel;

    public SprintUIPane(Player player) {
        this.currentPlayer = player;
        this.init();
        // refresh when new stories are added from elsewhere
        UserStoryStore.getInstance().addChangeListener(
            () -> SwingUtilities.invokeLater(this::refresh));
    }

    @Override
    public void init() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setTitle("User Story Selection");
        setSize(1000, 600);
        setLocationRelativeTo(null);

        // ── Top header ───────────────────────────────────────────────────────
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HEADER_BG);
        header.setBorder(new EmptyBorder(12, 16, 12, 16));

        JLabel title = new JLabel("User Story Selection");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        header.add(title, BorderLayout.WEST);

        warningLabel = new JLabel(" ");
        warningLabel.setForeground(WARN_COLOR);
        warningLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        header.add(warningLabel, BorderLayout.EAST);

        // ── Two-column body ──────────────────────────────────────────────────
        JPanel body = new JPanel(new GridBagLayout());
        body.setBackground(new Color(245, 246, 250));
        body.setBorder(new EmptyBorder(14, 14, 14, 14));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill    = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;
        gbc.insets  = new Insets(0, 0, 0, 7);

        // Left — available stories
        gbc.gridx   = 0;
        gbc.weightx = 0.5;
        availableCountLabel = new JLabel();
        body.add(buildSection("Available User Stories", availableCountLabel,
                              buildAvailablePanel()), gbc);

        // Middle — arrow buttons
        gbc.gridx   = 1;
        gbc.weightx = 0.0;
        gbc.fill    = GridBagConstraints.NONE;
        gbc.insets  = new Insets(0, 0, 0, 0);
        body.add(buildArrowPanel(), gbc);

        // Right — selected stories
        gbc.gridx   = 2;
        gbc.weightx = 0.5;
        gbc.fill    = GridBagConstraints.BOTH;
        gbc.insets  = new Insets(0, 7, 0, 0);
        selectedCountLabel = new JLabel();
        body.add(buildSection("My In-Progress Stories  (max " + MAX_IN_PROGRESS + ")",
                              selectedCountLabel, buildSelectedPanel()), gbc);

        setLayout(new BorderLayout());
        add(header, BorderLayout.NORTH);
        add(body, BorderLayout.CENTER);

        refresh();
    }

    // ── Section card ─────────────────────────────────────────────────────────
    private JPanel buildSection(String title, JLabel countLabel, JScrollPane scroll) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(DIVIDER, 1),
            BorderFactory.createEmptyBorder(0, 0, 0, 0)));

        // section header
        JPanel sectionHeader = new JPanel(new BorderLayout());
        sectionHeader.setBackground(COL_HDR_BG);
        sectionHeader.setBorder(new EmptyBorder(8, 12, 8, 12));

        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(new Font("SansSerif", Font.BOLD, 13));
        titleLbl.setForeground(new Color(60, 60, 60));
        sectionHeader.add(titleLbl, BorderLayout.WEST);
        sectionHeader.add(countLabel, BorderLayout.EAST);

        // column header
        JPanel colHeader = buildColumnHeader();

        JPanel top = new JPanel(new BorderLayout());
        top.add(sectionHeader, BorderLayout.NORTH);
        top.add(colHeader, BorderLayout.SOUTH);

        card.add(top, BorderLayout.NORTH);
        card.add(scroll, BorderLayout.CENTER);
        return card;
    }

    // ── Column header ─────────────────────────────────────────────────────────
    private JPanel buildColumnHeader() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(new Color(250, 250, 250));
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 1, 0, DIVIDER),
            new EmptyBorder(5, 12, 5, 12)));

        String[] cols    = {"ID", "Name", "Description", "Points", "BV", "Status"};
        double[] weights = {0.10,  0.20,   0.35,          0.10,    0.10,  0.15};

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = 0; gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(0, 4, 0, 4);

        for (int i = 0; i < cols.length; i++) {
            gbc.gridx = i; gbc.weightx = weights[i];
            JLabel lbl = new JLabel(cols[i]);
            lbl.setFont(new Font("SansSerif", Font.BOLD, 11));
            lbl.setForeground(new Color(100, 100, 100));
            p.add(lbl, gbc);
        }
        return p;
    }

    // ── Available panel ───────────────────────────────────────────────────────
    private JScrollPane buildAvailablePanel() {
        availablePanel = new JPanel(new GridBagLayout());
        availablePanel.setBackground(Color.WHITE);
        JScrollPane sp = new JScrollPane(availablePanel);
        sp.setBorder(BorderFactory.createEmptyBorder());
        sp.getVerticalScrollBar().setUnitIncrement(16);
        return sp;
    }

    // ── Selected panel ────────────────────────────────────────────────────────
    private JScrollPane buildSelectedPanel() {
        selectedPanel = new JPanel(new GridBagLayout());
        selectedPanel.setBackground(Color.WHITE);
        JScrollPane sp = new JScrollPane(selectedPanel);
        sp.setBorder(BorderFactory.createEmptyBorder());
        sp.getVerticalScrollBar().setUnitIncrement(16);
        return sp;
    }

    // ── Arrow buttons ─────────────────────────────────────────────────────────
    private JPanel buildArrowPanel() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setOpaque(false);
        p.setBorder(new EmptyBorder(0, 8, 0, 8));

        JButton selectBtn = arrowButton("▶  Assign", SUCCESS);
        JButton deselectBtn = arrowButton("◀  Remove", DANGER);

        selectBtn.addActionListener(e -> onAssign());
        deselectBtn.addActionListener(e -> onRemove());

        p.add(Box.createVerticalGlue());
        p.add(selectBtn);
        p.add(Box.createVerticalStrut(12));
        p.add(deselectBtn);
        p.add(Box.createVerticalGlue());
        return p;
    }

    private JButton arrowButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setBorder(new EmptyBorder(8, 14, 8, 14));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(120, 36));
        btn.setMaximumSize(new Dimension(120, 36));
        return btn;
    }

    // ── Assign action ─────────────────────────────────────────────────────────
    private void onAssign() {
        warningLabel.setText(" ");
        // count how many this player already owns
        long owned = UserStoryStore.getInstance().getUserStories().stream()
            .filter(us -> currentPlayer.equals(us.getOwner()))
            .count();

        if (owned >= MAX_IN_PROGRESS) {
            warningLabel.setText("⚠  Max " + MAX_IN_PROGRESS + " stories in progress at once!");
            return;
        }

        // find the highlighted row in availablePanel
        UserStory selected = getHighlightedStory(availablePanel);
        if (selected == null) {
            warningLabel.setText("⚠  Please click a story row to select it first.");
            return;
        }

        selected.setOwner(currentPlayer);
        selected.changeState(new UserStorySelectedState(selected));
        refresh();
    }

    // ── Remove action ─────────────────────────────────────────────────────────
    private void onRemove() {
        warningLabel.setText(" ");
        UserStory selected = getHighlightedStory(selectedPanel);
        if (selected == null) {
            warningLabel.setText("⚠  Please click a story row to select it first.");
            return;
        }
        selected.setOwner(null);
        selected.changeState(new UserStoryUnselectedState(selected));
        refresh();
    }

    // ── Refresh both panels ───────────────────────────────────────────────────
    private void refresh() {
        populatePanel(availablePanel, false);
        populatePanel(selectedPanel, true);

        long avail = UserStoryStore.getInstance().getUserStories().stream()
            .filter(us -> us.getUserStoryState() instanceof UserStoryUnselectedState).count();
        long sel = UserStoryStore.getInstance().getUserStories().stream()
            .filter(us -> us.getUserStoryState() instanceof UserStorySelectedState
                       && currentPlayer.equals(us.getOwner())).count();

        availableCountLabel.setText(avail + " stories");
        availableCountLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        availableCountLabel.setForeground(new Color(120, 120, 120));

        selectedCountLabel.setText(sel + " / " + MAX_IN_PROGRESS);
        selectedCountLabel.setFont(new Font("SansSerif", Font.BOLD, 11));
        selectedCountLabel.setForeground(sel >= MAX_IN_PROGRESS ? DANGER : SUCCESS);
    }

    private void populatePanel(JPanel panel, boolean showSelected) {
        panel.removeAll();
        List<UserStory> stories = UserStoryStore.getInstance().getUserStories();

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;

        int row = 0;
        for (UserStory us : stories) {
            boolean isSelected = us.getUserStoryState() instanceof UserStorySelectedState
                                 && currentPlayer.equals(us.getOwner());
            boolean isAvailable = us.getUserStoryState() instanceof UserStoryUnselectedState;

            if ((showSelected && isSelected) || (!showSelected && isAvailable)) {
                JPanel rowPanel = buildStoryRow(us, panel, row);
                gbc.gridy = row++;
                gbc.weighty = 0;
                panel.add(rowPanel, gbc);
            }
        }

        // filler
        gbc.gridy = row; gbc.weighty = 1.0; gbc.fill = GridBagConstraints.BOTH;
        panel.add(new JPanel(), gbc);

        panel.revalidate();
        panel.repaint();
    }

    // ── Story row ─────────────────────────────────────────────────────────────
    private JPanel buildStoryRow(UserStory us, JPanel parent, int rowIndex) {
        JPanel row = new JPanel(new GridBagLayout());
        row.setBackground(rowIndex % 2 == 0 ? ROW_ODD : ROW_EVEN);
        row.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, DIVIDER),
            new EmptyBorder(7, 12, 7, 12)));
        row.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        String[] values  = {
            us.getId().toString(),
            us.getName(),
            us.getDescription(),
            String.valueOf(us.getPointValue()),
            String.valueOf(us.getBusinessValue()),
            us.getStatus()
        };
        double[] weights = {0.10, 0.20, 0.35, 0.10, 0.10, 0.15};

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = 0; gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(0, 4, 0, 4);

        for (int i = 0; i < values.length; i++) {
            gbc.gridx = i; gbc.weightx = weights[i];
            JLabel lbl = new JLabel(values[i]);
            lbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
            lbl.setForeground(new Color(50, 50, 50));
            row.add(lbl, gbc);
        }

        // click to highlight
        row.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                // clear all highlights in this panel
                for (java.awt.Component c : parent.getComponents()) {
                    if (c instanceof JPanel) c.setBackground(
                        parent.getComponentZOrder(c) % 2 == 0 ? ROW_ODD : ROW_EVEN);
                }
                row.setBackground(new Color(213, 234, 248));
                row.putClientProperty("selectedStory", us);
            }
        });

        row.putClientProperty("story", us);
        return row;
    }

    // ── Get highlighted story from a panel ────────────────────────────────────
    private UserStory getHighlightedStory(JPanel panel) {
        for (java.awt.Component c : panel.getComponents()) {
            if (c instanceof JPanel) {
                JPanel row = (JPanel) c;
                Object selected = row.getClientProperty("selectedStory");
                if (selected instanceof UserStory) return (UserStory) selected;
            }
        }
        return null;
    }
}
