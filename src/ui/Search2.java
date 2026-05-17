package ui;

import dao.Search2DAO;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.TableColumn;

public class Search2 extends JFrame {

    JTextField trainIdField, trainNameField, scheduleDateField;
    JButton fetchBtn;
    JPanel tablePanel;

    public Search2() {
        setTitle("Fetch Train Schedule");
        setSize(1100, 500);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ---------- Top Panel ----------
        JPanel topPanel = new JPanel();
        trainIdField = new JTextField(6);
        trainNameField = new JTextField(12);
        scheduleDateField = new JTextField(10);
        fetchBtn = new JButton("Fetch");

        topPanel.add(new JLabel("Train ID:"));
        topPanel.add(trainIdField);
        topPanel.add(new JLabel("Train Name:"));
        topPanel.add(trainNameField);
        topPanel.add(new JLabel("Schedule Date (YYYY-MM-DD):"));
        topPanel.add(scheduleDateField);
        topPanel.add(fetchBtn);

        add(topPanel, BorderLayout.NORTH);

        // ---------- Table Panel ----------
        tablePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 20));
        add(new JScrollPane(tablePanel), BorderLayout.CENTER);

        fetchBtn.addActionListener(e -> doFetch());

        setVisible(true);
    }

    private void doFetch() {

        int trainId;
        try {
            trainId = Integer.parseInt(trainIdField.getText());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Train ID must be numeric");
            return;
        }

        String trainName = trainNameField.getText();
        String date = scheduleDateField.getText();

        List<String[]> results = Search2DAO.fetchByTrain(trainId, trainName, date);

        tablePanel.removeAll();

        if (results.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No schedules found");
            tablePanel.revalidate();
            tablePanel.repaint();
            return;
        }

        for (String[] row : results) {

            String scheduleId = row[0];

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

            TableColumn col0 = miniTable.getColumnModel().getColumn(0);
            TableColumn col1 = miniTable.getColumnModel().getColumn(1);
            col0.setPreferredWidth(120);
            col1.setPreferredWidth(160);

            // ---------- Button ----------
            JButton coachBtn = new JButton("Show Coaches");
            coachBtn.setFocusPainted(false);
            coachBtn.setBackground(new Color(70, 130, 180));
            coachBtn.setForeground(Color.WHITE);

            coachBtn.addActionListener(e -> {
                new Coach(scheduleId);
            });

            JPanel btnPanel = new JPanel();
            btnPanel.add(coachBtn);

            JPanel panel = new JPanel(new BorderLayout());
            panel.setPreferredSize(new Dimension(280, 300));
            panel.setBorder(new LineBorder(Color.GRAY, 1, true));

            panel.add(miniTable.getTableHeader(), BorderLayout.NORTH);
            panel.add(miniTable, BorderLayout.CENTER);
            panel.add(btnPanel, BorderLayout.SOUTH);

            tablePanel.add(panel);
        }

        tablePanel.revalidate();
        tablePanel.repaint();
    }

    public static void main(String[] args) {
        new Search2();
    }
}
