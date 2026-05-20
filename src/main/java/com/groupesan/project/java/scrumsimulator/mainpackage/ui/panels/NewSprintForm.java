package com.groupesan.project.java.scrumsimulator.mainpackage.ui.panels;

import com.groupesan.project.java.scrumsimulator.mainpackage.impl.Sprint;
import com.groupesan.project.java.scrumsimulator.mainpackage.impl.SprintFactory;
import com.groupesan.project.java.scrumsimulator.mainpackage.impl.SprintStore;
import com.groupesan.project.java.scrumsimulator.mainpackage.impl.UserStory;
import com.groupesan.project.java.scrumsimulator.mainpackage.impl.UserStoryStore;
import com.groupesan.project.java.scrumsimulator.mainpackage.ui.widgets.BaseComponent;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

public class NewSprintForm extends JFrame implements BaseComponent {

    private static final Logger LOGGER = Logger.getLogger(NewSprintForm.class.getName());

    private JTextField nameField;
    private JTextArea descArea;
    private JSpinner sprintDays;
    private JSpinner numberOfSprints;
    private DefaultListModel<UserStory> listModel;
    private JList<UserStory> usList;
    private JComboBox<String> simulationCombo;
    private List<String> simulationIds = new ArrayList<>();

    public NewSprintForm() {
        this.init();
        UserStoryStore.getInstance().addChangeListener(
            () -> SwingUtilities.invokeLater(this::refreshUserStoryList));
    }

    @Override
    public void init() {
        setTitle("New Sprint");
        setSize(500, 460);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(44, 62, 80));
        header.setBorder(new EmptyBorder(12, 16, 12, 16));
        JLabel title = new JLabel("Create New Sprint");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        header.add(title, BorderLayout.WEST);

        // Form fields
        nameField      = new JTextField();
        descArea       = new JTextArea(3, 20);
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        sprintDays     = new JSpinner(new SpinnerNumberModel(5, 1, 999, 1));
        numberOfSprints = new JSpinner(new SpinnerNumberModel(1, 1, 50, 1));

        listModel = new DefaultListModel<>();
        for (UserStory us : UserStoryStore.getInstance().getUserStories()) {
            listModel.addElement(us);
        }
        usList = new JList<>(listModel);
        usList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

        simulationCombo = new JComboBox<>();
        simulationCombo.addItem("(None)");
        loadSimulationsIntoCombo();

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
        fc.weighty = 0.3; fc.fill = GridBagConstraints.BOTH;
        form.add(label("Description:"), lc);
        form.add(new JScrollPane(descArea), fc);

        lc.gridy = 2; fc.gridy = 2;
        fc.weighty = 0; fc.fill = GridBagConstraints.HORIZONTAL;
        form.add(label("Length (Days):"), lc);
        form.add(sprintDays, fc);

        lc.gridy = 3; fc.gridy = 3;
        form.add(label("Number of Sprints:"), lc);
        form.add(numberOfSprints, fc);

        lc.gridy = 4; fc.gridy = 4;
        fc.weighty = 0; fc.fill = GridBagConstraints.HORIZONTAL;
        form.add(label("Simulation:"), lc);
        form.add(simulationCombo, fc);

        lc.gridy = 5; fc.gridy = 5;
        lc.anchor = GridBagConstraints.NORTHWEST;
        fc.weighty = 1.0; fc.fill = GridBagConstraints.BOTH;
        form.add(label("Assign User Stories:"), lc);
        JScrollPane usScroll = new JScrollPane(usList);
        usScroll.setPreferredSize(new java.awt.Dimension(200, 100));
        form.add(usScroll, fc);

        // Buttons
        JPanel btnPanel = new JPanel(new BorderLayout());
        btnPanel.setBackground(Color.WHITE);
        btnPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)),
            new EmptyBorder(10, 20, 10, 20)));

        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.addActionListener(e -> dispose());

        JButton submitBtn = new JButton("Create Sprint");
        submitBtn.setBackground(new Color(39, 174, 96));
        submitBtn.setForeground(Color.WHITE);
        submitBtn.setOpaque(true);
        submitBtn.setBorderPainted(false);
        submitBtn.addActionListener(e -> onSubmit());

        JPanel rightBtns = new JPanel();
        rightBtns.setBackground(Color.WHITE);
        rightBtns.add(cancelBtn);
        rightBtns.add(submitBtn);
        btnPanel.add(rightBtns, BorderLayout.EAST);

        setLayout(new BorderLayout());
        add(header,   BorderLayout.NORTH);
        add(form,     BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);
    }

    private void loadSimulationsIntoCombo() {
        try (FileInputStream fis = new FileInputStream("src/main/resources/simulation.JSON")) {
            JSONObject root = new JSONObject(new JSONTokener(fis));
            JSONArray sims = root.optJSONArray("Simulations");
            if (sims == null) return;
            for (int i = 0; i < sims.length(); i++) {
                JSONObject sim = sims.getJSONObject(i);
                String name = sim.getString("Name");
                String id   = sim.getString("ID");
                simulationIds.add(id);
                simulationCombo.addItem(name + "  [" + id.substring(0, 8) + "...]");
            }
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Could not load simulations for sprint form", e);
        }
    }

    private JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.PLAIN, 13));
        return l;
    }

    private void onSubmit() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Sprint name cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        getSprintObject();
        dispose();
    }

    public Sprint getSprintObject() {
        String name   = nameField.getText().trim();
        String desc   = descArea.getText().trim();
        int length    = (Integer) sprintDays.getValue();
        int number    = (Integer) numberOfSprints.getValue();
        List<UserStory> selected = usList.getSelectedValuesList();

        int simIndex = simulationCombo.getSelectedIndex();
        String simId = (simIndex > 0) ? simulationIds.get(simIndex - 1) : "";

        SprintFactory factory = SprintFactory.getSprintFactory();
        for (int i = 0; i < number; i++) {
            Sprint sprint = factory.createNewSprint(name, desc, length, number);
            sprint.setSimulationId(simId);
            for (UserStory us : selected) {
                us.setAssignStatus("Assigned");
                sprint.addUserStory(us);
            }
            SprintStore.getInstance().addSprint(sprint);
            LOGGER.info(sprint.toString());
        }
        return null;
    }

    private void refreshUserStoryList() {
        if (listModel == null) return;
        listModel.clear();
        for (UserStory us : UserStoryStore.getInstance().getUserStories()) {
            listModel.addElement(us);
        }
    }
}
