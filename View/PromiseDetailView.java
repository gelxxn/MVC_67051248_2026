package View;

import Controller.Manage;
import Model.PromiseUpdates;
import Model.Promises;

import javax.swing.*;
import java.awt.*;
import java.time.format.DateTimeFormatter;

public class PromiseDetailView extends JPanel {

    public PromiseDetailView(Window window,Manage manager,Promises promise) {
        setLayout(new BorderLayout(10, 10));

        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        JPanel top = new JPanel(new GridLayout(3, 1));
        JLabel detailLabel = new JLabel("Policy: " + promise.getPromises_Details());
        JLabel dateLabel = new JLabel("Announced: " + promise.getPromises_Date().format(format));
        JLabel statusLabel =new JLabel("Status: " + promise.getPromises_Status());

        top.add(detailLabel);
        top.add(dateLabel);
        top.add(statusLabel);

        add(top, BorderLayout.NORTH);

        DefaultListModel<String> updateModel = new DefaultListModel<>();

        for (PromiseUpdates u : promise.getUpdates()) {
            String text =
                    u.getProgressDetails()
                    + " (Updated: "
                    + u.getUpdateDate()
                    .format(format)
                    + ")";
            updateModel.addElement(text);
        }

        JList<String> updateList = new JList<>(updateModel);
        add(new JScrollPane(updateList),BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        JButton updateBtn = new JButton("Update Progress");

        if (promise.getPromises_Status().equals("No Response")) {
            updateBtn.setEnabled(false);
        }

        updateBtn.addActionListener(e ->window.showUpdatePage(promise));

        JButton backBtn =new JButton("Back");
        backBtn.addActionListener(e ->window.showAllPromises());

        bottom.add(updateBtn);
        bottom.add(backBtn);
        add(bottom, BorderLayout.SOUTH);
    }
}
