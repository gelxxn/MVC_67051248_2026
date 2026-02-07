package View;

import Controller.Manage;
import Model.Politicians;
import Model.Promises;

import javax.swing.*;
import java.awt.*;

public class PoliticianPromiseView extends JPanel {

    public PoliticianPromiseView(Window window, Manage manager, Politicians politician) {

        setLayout(new BorderLayout());

        JLabel title = new JLabel(politician.toString(),JLabel.CENTER);
        title.setFont(new Font("Tahoma",Font.BOLD, 16));
        add(title, BorderLayout.NORTH);

        DefaultListModel<Promises> model = new DefaultListModel<>();

        manager.getPromisesByPolitician(politician.getPoliticians_ID())
                .forEach(model::addElement);

        JList<Promises> list = new JList<>(model);

        add(new JScrollPane(list),BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        JButton detailBtn = new JButton("View Detail");
        detailBtn.setEnabled(false);

        list.addListSelectionListener(e ->detailBtn.setEnabled(!list.isSelectionEmpty()));

        detailBtn.addActionListener(e -> {
            Promises p =
                    list.getSelectedValue();
            if (p != null) {
                window.showPromiseDetail(p);
            }
        });

        JButton backBtn = new JButton("Back");
        backBtn.addActionListener(e ->window.showPoliticians());

        bottom.add(detailBtn);
        bottom.add(backBtn);
        add(bottom, BorderLayout.SOUTH);
    }
}