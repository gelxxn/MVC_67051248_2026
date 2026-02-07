package View;

import Controller.Manage;
import Model.PromiseUpdates;
import Model.Promises;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class UpdatePromiseView extends JPanel {

    public UpdatePromiseView(Window window,Manage manager,Promises promise) {

        setLayout(new BorderLayout());

        JRadioButton notStarted = new JRadioButton("Not Started");
        JRadioButton inProgress = new JRadioButton("In Progress");
        JRadioButton noResponse = new JRadioButton("No Response");

        ButtonGroup group = new ButtonGroup();
        group.add(notStarted);
        group.add(inProgress);
        group.add(noResponse);

        JPanel top = new JPanel();
        top.add(notStarted);
        top.add(inProgress);
        top.add(noResponse);

        add(top, BorderLayout.NORTH);

        JTextArea area = new JTextArea(8, 30);

        add(new JScrollPane(area),BorderLayout.CENTER);

        noResponse.addActionListener(e -> area.setEnabled(false));
        notStarted.addActionListener(e -> area.setEnabled(true));
        inProgress.addActionListener(e -> area.setEnabled(true));

        JButton save = new JButton("Save");

        save.addActionListener(e -> {
            String status = null;
            if (notStarted.isSelected())
                status = "Not Started";

            if (inProgress.isSelected())
                status = "In Progress";

            if (noResponse.isSelected())
                status = "No Response";

            if (status == null) return;

            promise.setStatus(status);

            if (!status.equals("No Response")) {
                PromiseUpdates update =
                        new PromiseUpdates(
                                (int)
                                System.currentTimeMillis(),
                                area.getText(),
                                LocalDate.now());

                manager.addPromiseUpdate(
                        promise.getPromises_ID(),
                        update);
            }
            window.showPromiseDetail(promise);
        });

        JPanel bottom = new JPanel();
        bottom.add(save);

        add(bottom, BorderLayout.SOUTH);
    }
}
