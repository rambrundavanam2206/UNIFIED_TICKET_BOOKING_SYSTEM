// package ui;

// import dao.SignupDAO;
// import java.awt.*;
// import javax.swing.*;

// public class SignupPage extends JFrame {

//     JTextField usernameField;
//     JPasswordField passwordField;

//     public SignupPage() {

//         setTitle("Signup");
//         setSize(350, 200);
//         setLocationRelativeTo(null);
//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

//         JPanel panel = new JPanel(new GridLayout(3,2,10,10));

//         panel.add(new JLabel("Username:"));
//         usernameField = new JTextField();
//         panel.add(usernameField);

//         panel.add(new JLabel("Password:"));
//         passwordField = new JPasswordField();
//         panel.add(passwordField);

//         JButton signupBtn = new JButton("Signup");
//         panel.add(signupBtn);

//         JButton backBtn = new JButton("Back");
//         panel.add(backBtn);

//         add(panel);

//         signupBtn.addActionListener(e -> register());
//         backBtn.addActionListener(e -> {
//             new UserLogin().setVisible(true);
//             dispose();
//         });
//     }

//     private void register() {

//         String username = usernameField.getText();
//         String password = new String(passwordField.getPassword());

//         boolean success = SignupDAO.registerUser(username, password);

//         if (success) {
//             JOptionPane.showMessageDialog(this, "Signup Successful!");
//             new UserLogin().setVisible(true);
//             dispose();
//         } else {
//             JOptionPane.showMessageDialog(this, "Username already exists!");
//         }
//     }
// }
