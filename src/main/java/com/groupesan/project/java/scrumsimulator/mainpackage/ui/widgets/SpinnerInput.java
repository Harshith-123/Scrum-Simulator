package com.groupesan.project.java.scrumsimulator.mainpackage.ui.widgets;

import com.groupesan.project.java.scrumsimulator.mainpackage.ui.utils.DataModel;
import java.util.logging.Logger;
import javax.swing.JSpinner;

/** Reusable JSpinner input */
public class SpinnerInput extends ScrumLabeledComponent<JSpinner, DataModel<Object>> {
    private static final Logger LOGGER = Logger.getLogger(SpinnerInput.class.getName());
    public SpinnerInput(String labelText, JSpinner component, DataModel<Object> model) {
        super(labelText, component, model);
    }

    public void init() {
        super.init();
        component.addChangeListener(
                event -> {
                    model.setData(component.getValue());
                    LOGGER.info(String.valueOf(model.getData()));
                });
    }
}
