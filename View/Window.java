package View;

import Controller.Manage;
import Model.Politicians;
import Model.Promises;

import javax.swing.*;
import java.awt.*;

public class Window extends JFrame {

    private CardLayout layout = new CardLayout();
    private JPanel mainPanel = new JPanel(layout);

    private Manage manager;

    public Window(Manage manager) {

        this.manager = manager;

        setTitle("Promise Tracking System");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        mainPanel.add(new LoginView(this, manager), "LOGIN");
        mainPanel.add(new AllPromisesView(this, manager), "ALL");
        mainPanel.add(new PoliticianView(this, manager), "POLITICIAN");

        add(mainPanel);

        layout.show(mainPanel, "LOGIN");
        setVisible(true);
    }

    public void showAllPromises() {
        layout.show(mainPanel, "ALL");
    }

    public void showPoliticians() {
        layout.show(mainPanel, "POLITICIAN");
    }

    public void showPoliticianPromises(Politicians p) {
        JPanel page =
            new PoliticianPromiseView(this, manager, p);
        mainPanel.add(page, "POLI_PROMISE");
        layout.show(mainPanel, "POLI_PROMISE");
    }

    public void showPromiseDetail(Promises promise) {
        JPanel page =
            new PromiseDetailView(this, manager, promise);
        mainPanel.add(page, "DETAIL");
        layout.show(mainPanel, "DETAIL");
    }

    public void showUpdatePage(Promises promise) {
        JPanel page =
            new UpdatePromiseView(this, manager, promise);
        mainPanel.add(page, "UPDATE");
        layout.show(mainPanel, "UPDATE");
    }
}