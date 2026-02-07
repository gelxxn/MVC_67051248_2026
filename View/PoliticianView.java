package View;

import Controller.Manage;
import Model.Politicians;

import javax.swing.*;
import java.awt.*;

public class PoliticianView extends JPanel {

    public PoliticianView(Window window,Manage manager) {
        setLayout(new BorderLayout());
        JPanel menu = new JPanel();

        JButton allBtn = new JButton("All Promises");
        JButton poliBtn = new JButton("Politicians");

        allBtn.addActionListener(e -> window.showAllPromises());
        poliBtn.addActionListener(e -> window.showPoliticians());

        menu.add(allBtn);
        menu.add(poliBtn);
        add(menu, BorderLayout.NORTH);

        DefaultListModel<Politicians> model = new DefaultListModel<>();
        manager.getPoliticians().forEach(model::addElement);

        JList<Politicians> list = new JList<>(model);
        add(new JScrollPane(list),BorderLayout.CENTER);

        JPanel bottom = new JPanel();

        JButton viewBtn = new JButton("View Promises");
        viewBtn.setEnabled(false);

        list.addListSelectionListener(e ->
                viewBtn.setEnabled(
                        !list.isSelectionEmpty()));

        viewBtn.addActionListener(e -> {
            Politicians p =
                    list.getSelectedValue();
            if (p != null) {
                window.showPoliticianPromises(p);
            }
        });

        JButton backBtn = new JButton("Back");
        backBtn.addActionListener(e ->window.showAllPromises());
        bottom.add(viewBtn);
        bottom.add(backBtn);

        add(bottom, BorderLayout.SOUTH);
    }
}