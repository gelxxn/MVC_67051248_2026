package View;

import Controller.Manage;
import Model.Promises;

import javax.swing.*;
import java.awt.*;
import java.time.format.DateTimeFormatter;

public class AllPromisesView extends JPanel {

    public AllPromisesView(Window window, Manage manager) {
        setLayout(new BorderLayout());

        JLabel title = new JLabel("All Promises", JLabel.CENTER);
        title.setFont(new Font("Tahoma", Font.BOLD, 18));

        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        DefaultListModel<Promises> model = new DefaultListModel<>();
        manager.getAllPromisesSortedByDate().forEach(model::addElement);

        JList<Promises> list = new JList<>(model);

        list.setCellRenderer((lst, promise,
                              index, selected, focus) -> {

            String text =
                    promise.getPromises_Details()
                    + " | Date: "
                    + promise.getPromises_Date()
                            .format(format)
                    + " | Status: "
                    + promise.getPromises_Status();

            JLabel label = new JLabel(text);

            if (selected) {
                label.setOpaque(true);
                label.setBackground(
                        new Color(200, 220, 255));
            }

            return label;
        });

        add(new JScrollPane(list),
                BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        JButton viewBtn = new JButton("View Detail");
        viewBtn.setEnabled(false);

        list.addListSelectionListener(e ->
                viewBtn.setEnabled(
                        list.getSelectedValue() != null
                ));

        viewBtn.addActionListener(e -> {
            Promises selected = list.getSelectedValue();

            if (selected != null) {
                window.showPromiseDetail(
                        selected
                );
            }
        });

        JButton poliBtn = new JButton("Politicians");

        poliBtn.addActionListener(e ->
                window.showPoliticians());

        bottom.add(viewBtn);
        bottom.add(poliBtn);

        add(bottom, BorderLayout.SOUTH);
    }
}