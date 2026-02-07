package View;

import Authentication.*;
import Controller.Manage;

import javax.swing.*;
import java.awt.*;

public class LoginView extends JPanel {

    public LoginView(Window window, Manage manager) {

        setLayout(new GridLayout(5, 1, 10, 10));

        JTextField userField = new JTextField();
        JPasswordField passField = new JPasswordField();
        JButton loginBtn = new JButton("Login");

        add(new JLabel("Username:"));
        add(userField);

        add(new JLabel("Password:"));
        add(passField);

        add(loginBtn);

        loginBtn.addActionListener(e -> {

            String u = userField.getText();
            String p = new String(passField.getPassword());

            User admin =
                new User("admin", "1234", User.Role.ADMIN);

            User user =
                new User("user", "1234", User.Role.USER);

            if (u.equals(admin.getUsername())
                    && p.equals(admin.getPassword())) {

                Session.login(admin);
                window.showAllPromises();

            } else if (u.equals(user.getUsername())
                    && p.equals(user.getPassword())) {

                Session.login(user);
                window.showAllPromises();

            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Invalid login"
                );
            }
        });
    }
}
