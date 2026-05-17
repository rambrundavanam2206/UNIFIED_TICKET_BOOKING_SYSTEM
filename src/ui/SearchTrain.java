package ui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class SearchTrain extends JFrame implements ActionListener {

    JButton searchButton, bookButton;
    JLabel label;

    public SearchTrain() {

        JLabel titleLabel = new JLabel("Search Train");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        searchButton = new JButton("Search Train");
        bookButton = new JButton("Book Train");

        // ✅ ADD THESE TWO LINES
        searchButton.addActionListener(this);
        bookButton.addActionListener(this);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(3, 1, 0, 15));
        buttonPanel.add(titleLabel);
        buttonPanel.add(searchButton);
        buttonPanel.add(bookButton);

        setLayout(new GridBagLayout());
        add(buttonPanel);

        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        ImageIcon icon = new ImageIcon("C:\\Users\\ravib\\Downloads\\download (2).jpg");
        setIconImage(icon.getImage());

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchButton) {
            new Search1();
        } else if (e.getSource() == bookButton) {
            new Search2();
        }
    }

    public static void main(String[] args) {
        new SearchTrain();
    }
}
