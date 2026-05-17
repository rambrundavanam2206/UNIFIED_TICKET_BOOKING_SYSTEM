// package ui;

// import java.awt.*;
// import java.awt.event.*;
// import javax.swing.*;

// public class ServiceSelection extends JFrame implements ActionListener {

//     JButton trainBtn, busBtn, airlineBtn, logsBtn;

//     public ServiceSelection() {
//         setTitle("Service Selection - Booking System");
//         setSize(450, 300);
//         setLocationRelativeTo(null);
//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

//         JPanel panel = new JPanel(new GridBagLayout());
//         GridBagConstraints gbc = new GridBagConstraints();

//         gbc.insets = new Insets(12, 12, 12, 12);
//         gbc.fill = GridBagConstraints.HORIZONTAL;

//         // Title
//         JLabel title = new JLabel("Select a Service", JLabel.CENTER);
//         title.setFont(new Font("Arial", Font.BOLD, 20));
//         gbc.gridx = 0;
//         gbc.gridy = 0;
//         gbc.gridwidth = 2;
//         panel.add(title, gbc);

//         gbc.gridwidth = 1;

//         // Buttons
//         trainBtn = new JButton("Book Train");
//         busBtn = new JButton("Book Bus");
//         airlineBtn = new JButton("Book Airline");
//         logsBtn = new JButton("Booking Logs");

//         trainBtn.setPreferredSize(new Dimension(160, 35));
//         busBtn.setPreferredSize(new Dimension(160, 35));
//         airlineBtn.setPreferredSize(new Dimension(160, 35));
//         logsBtn.setPreferredSize(new Dimension(160, 35));

//         // Add Action Listeners
//         trainBtn.addActionListener(this);
//         busBtn.addActionListener(this);
//         airlineBtn.addActionListener(this);
//         logsBtn.addActionListener(this);

//         // Row 1
//         gbc.gridx = 0;
//         gbc.gridy = 1;
//         panel.add(trainBtn, gbc);

//         gbc.gridx = 1;
//         panel.add(busBtn, gbc);

//         // Row 2
//         gbc.gridx = 0;
//         gbc.gridy = 2;
//         panel.add(airlineBtn, gbc);

//         gbc.gridx = 1;
//         panel.add(logsBtn, gbc);

//         add(panel);
//     }

//     @Override
//     public void actionPerformed(ActionEvent e) {

//         if (e.getSource() == trainBtn) {
//           new SearchTrain();
//         }

//         else if (e.getSource() == busBtn) {
//             JOptionPane.showMessageDialog(this, "Bus Booking Selected");
//             // new BusUI().setVisible(true);
//         }

//         else if (e.getSource() == airlineBtn) {
//             JOptionPane.showMessageDialog(this, "Airline Booking Selected");
//             // new AirlineUI().setVisible(true);
//         }

//         else if (e.getSource() == logsBtn) {
//             JOptionPane.showMessageDialog(this, "Opening Booking Logs");
//             // new LogsUI().setVisible(true);
//         }
//     }

//     public static void main(String[] args) {
//         new ServiceSelection().setVisible(true);
//     }
// }
