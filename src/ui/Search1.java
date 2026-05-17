package ui;

import dao.Search1DAO;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.TableColumn;

public class Search1 extends JFrame {

    JComboBox<String> sourceBox, destBox;
    JTextField dateField;
    JButton searchBtn;
    JPanel tablePanel;

    public Search1() {

        setTitle("Search Train Schedules");
        setSize(1100, 500);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ---------------- Top Panel ----------------
        JPanel topPanel = new JPanel();

        sourceBox = new JComboBox<>(new String[]{
            "New Delhi", "Chennai Central", "Jaipur",
            "Sealdah", "Mumbai Central"
        });

        destBox = new JComboBox<>(new String[]{
            "Mumbai Central", "Bangalore City", "Howrah",
            "Delhi Sarai Rohilla", "Patna Junction",
            "Chennai Central"
        });

        dateField = new JTextField(10);
        searchBtn = new JButton("Search");

        topPanel.add(new JLabel("Source:"));
        topPanel.add(sourceBox);
        topPanel.add(new JLabel("Destination:"));
        topPanel.add(destBox);
        topPanel.add(new JLabel("Journey Date:"));
        topPanel.add(dateField);
        topPanel.add(searchBtn);

        add(topPanel, BorderLayout.NORTH);

        // ---------------- Center Panel ----------------
        tablePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 20));
        add(tablePanel, BorderLayout.CENTER);

        searchBtn.addActionListener(e -> doSearch());

        setVisible(true);
    }

    private void doSearch() {

        String source = (String) sourceBox.getSelectedItem();
        String destination = (String) destBox.getSelectedItem();
        String date = dateField.getText();

        List<String[]> results = Search1DAO.search(source, destination, date);

        tablePanel.removeAll();

        if (results.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No trains found");
            tablePanel.revalidate();
            tablePanel.repaint();
            return;
        }

        for (String[] row : results) {

            String[] columns = {"Field", "Value"};

            String[][] data = {
                {"Schedule ID", row[0]},
                {"Train Name", row[1]},
                {"Source", row[2]},
                {"Destination", row[3]},
                {"Journey Date", row[4]},
                {"Departure", row[5]},
                {"Arrival", row[6]},
                {"Available Seats", row[7]},
                {"AC Seats", row[8]},
                {"SL Seats", row[9]},
                {"GN Seats", row[10]}
            };

            JTable miniTable = new JTable(data, columns);
            miniTable.setRowHeight(22);
            miniTable.setShowGrid(true);
            miniTable.setGridColor(Color.BLACK);
            miniTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
            miniTable.setEnabled(false);

            // Column widths
            TableColumn col0 = miniTable.getColumnModel().getColumn(0);
            TableColumn col1 = miniTable.getColumnModel().getColumn(1);
            col0.setPreferredWidth(120);
            col1.setPreferredWidth(160);

            // ---------------- Button Row ----------------
            JButton coachBtn = new JButton("Show Coaches");
            coachBtn.setFocusPainted(false);
            coachBtn.setPreferredSize(new Dimension(240, 18));

            coachBtn.addActionListener(e -> {
                String scheduleId = row[0];
                 new Coach(scheduleId); // your Coach.java
            });

            JPanel buttonRow = new JPanel(new GridBagLayout());
            buttonRow.setBackground(Color.WHITE);
            buttonRow.setBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Color.BLACK)
            );
            buttonRow.add(coachBtn);

            // ---------------- Card Panel ----------------
            JPanel card = new JPanel(new BorderLayout());
            card.setPreferredSize(new Dimension(280, 280));
            card.setBorder(new LineBorder(Color.GRAY, 1, true));

            card.add(miniTable.getTableHeader(), BorderLayout.NORTH);
            card.add(miniTable, BorderLayout.CENTER);
            card.add(buttonRow, BorderLayout.SOUTH);

            tablePanel.add(card);
        }

        tablePanel.revalidate();
        tablePanel.repaint();
    }

    public static void main(String[] args) {
        new Search1();
    }
}
