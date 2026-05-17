// package ui;

// import dao.LoginDAO;
// import java.awt.*;
// import javax.swing.*;

// public class UserLogin extends JFrame {

//     JTextField usernameField;
//     JPasswordField passwordField;
//     JButton loginBtn, signupBtn;

//     public UserLogin() {

//         setTitle("Login - Booking System");
//         setSize(400, 250);
//         setLocationRelativeTo(null);
//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

//         JPanel panel = new JPanel(new GridBagLayout());
//         GridBagConstraints gbc = new GridBagConstraints();

//         gbc.insets = new Insets(10, 10, 10, 10);
//         gbc.fill = GridBagConstraints.HORIZONTAL;

//         gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
//         JLabel title = new JLabel("User Login", JLabel.CENTER);
//         title.setFont(new Font("Arial", Font.BOLD, 18));
//         panel.add(title, gbc);

//         gbc.gridwidth = 1;

//         gbc.gridx = 0; gbc.gridy = 1;
//         panel.add(new JLabel("Username:"), gbc);

//         gbc.gridx = 1;
//         usernameField = new JTextField(15);
//         panel.add(usernameField, gbc);

//         gbc.gridx = 0; gbc.gridy = 2;
//         panel.add(new JLabel("Password:"), gbc);

//         gbc.gridx = 1;
//         passwordField = new JPasswordField(15);
//         panel.add(passwordField, gbc);

//         JPanel btnPanel = new JPanel();
//         loginBtn = new JButton("Login");
//         signupBtn = new JButton("Signup");
//         btnPanel.add(loginBtn);
//         btnPanel.add(signupBtn);

//         gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
//         panel.add(btnPanel, gbc);

//         add(panel);

//         loginBtn.addActionListener(e -> login());
//         signupBtn.addActionListener(e -> {
//             new SignupPage().setVisible(true);
//             dispose();
//         });
//     }

//     private void login() {

//         String username = usernameField.getText();
//         String password = new String(passwordField.getPassword());

//         String result = LoginDAO.validateLogin(username, password);

//         if (result == null) {
//             JOptionPane.showMessageDialog(this, "Database Error");
//         }
//         else if (result.equals("NOT_FOUND")) {

//             int choice = JOptionPane.showConfirmDialog(this,
//                     "User not found.\nSignup?",
//                     "Signup Required",
//                     JOptionPane.YES_NO_OPTION);

//             if (choice == JOptionPane.YES_OPTION) {
//                 new SignupPage().setVisible(true);
//                 dispose();
//             }
//         }
//         else if (result.equals("WRONG_PASSWORD")) {
//             JOptionPane.showMessageDialog(this, "Wrong Password");
//         }
//         else if (result.equals("USER")) {
//             new ServiceSelection().setVisible(true);
//             dispose();
//         }
//         else if (result.equals("ADMIN")) {
//             // new AdminDashboard(username).setVisible(true);
//             // dispose();
//         }
//     }

//     public static void main(String[] args) {
//         new UserLogin().setVisible(true);
//     }
// }
