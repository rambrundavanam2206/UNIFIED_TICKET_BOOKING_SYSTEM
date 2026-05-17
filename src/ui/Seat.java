package ui;

import dao.SeatDAO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class Seat extends JFrame {

    private int coachId;
    private JPanel mainPanel;

    public Seat(int coachId) {
        this.coachId = coachId;

        setTitle("Seat Selection - Coach " + coachId);
        setSize(700, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        add(scrollPane);

        loadSeats();
        setVisible(true);
    }

    // --------------------------------------------------
    // Load seats and arrange UI
    // --------------------------------------------------
    private void loadSeats() {

        List<String[]> seats = SeatDAO.getSeatsByCoach(coachId);
        int index = 0;

        while (index < seats.size()) {

            int remaining = seats.size() - index;

            JPanel row = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 10));
            row.setBackground(Color.WHITE);

            // ===== NORMAL GROUP (8 seats) =====
            if (remaining >= 8) {

                RoundedPanel left = new RoundedPanel();
                left.setLayout(new GridLayout(2, 3, 15, 10));
                left.setPreferredSize(new Dimension(260, 120));
                left.setBorder(new EmptyBorder(15, 15, 15, 15));

                for (int i = 0; i < 6; i++, index++) {
                    left.add(createSeat(seats.get(index)));
                }

                RoundedPanel right = new RoundedPanel();
                right.setLayout(new GridLayout(2, 1, 10, 10));
                right.setPreferredSize(new Dimension(90, 120));
                right.setBorder(new EmptyBorder(15, 15, 15, 15));

                for (int i = 0; i < 2; i++, index++) {
                    right.add(createSeat(seats.get(index)));
                }

                row.add(left);
                row.add(right);
            }

            // ===== LAST GROUP (4 seats) =====
            else {

                RoundedPanel left = new RoundedPanel();
                left.setLayout(new GridLayout(1, 3, 15, 10));
                left.setPreferredSize(new Dimension(260, 80));
                left.setBorder(new EmptyBorder(15, 15, 15, 15));

                for (int i = 0; i < 3; i++, index++) {
                    left.add(createSeat(seats.get(index)));
                }

                RoundedPanel right = new RoundedPanel();
                right.setLayout(new GridLayout(1, 1));
                right.setPreferredSize(new Dimension(90, 80));
                right.setBorder(new EmptyBorder(15, 15, 15, 15));

                right.add(createSeat(seats.get(index)));
                index++;

                row.add(left);
                row.add(right);
            }

            mainPanel.add(row);
            mainPanel.add(Box.createVerticalStrut(35));
        }
    }

    // --------------------------------------------------
    // Seat checkbox
    // --------------------------------------------------
    private JCheckBox createSeat(String[] seat) {

        String seatNo = seat[0];
        String status = seat[1];

        JCheckBox cb = new JCheckBox(seatNo);
        cb.setFont(new Font("Arial", Font.BOLD, 13));
        cb.setFocusPainted(false);
        cb.setOpaque(true);

        if ("BOOKED".equalsIgnoreCase(status)) {
            cb.setSelected(true);
            cb.setEnabled(false);
            cb.setBackground(new Color(210, 210, 210));
        } else {
            cb.setBackground(new Color(180, 255, 180));
        }

        return cb;
    }

    // --------------------------------------------------
    // Rounded panel
    // --------------------------------------------------
    static class RoundedPanel extends JPanel {

        public RoundedPanel() {
            setOpaque(false);
            setBackground(new Color(245, 245, 245));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);

            g2.setColor(new Color(180, 180, 180));
            g2.drawRoundRect(0, 0,
                    getWidth() - 1, getHeight() - 1, 25, 25);

            g2.dispose();
            super.paintComponent(g);
        }
    }
}
