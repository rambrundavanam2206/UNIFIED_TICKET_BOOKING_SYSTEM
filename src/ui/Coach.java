package ui;

import dao.CoachDAO;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Coach extends JFrame {

    int scheduleId;
    JPanel coachPanel;

    public Coach(String scheduleId) {

        this.scheduleId = Integer.parseInt(scheduleId);

        setTitle("Select Coach");
        setSize(820, 460);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // ---------- Title ----------
        JLabel title = new JLabel(
                "Available Coaches for Schedule ID : " + scheduleId,
                JLabel.CENTER
        );
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBorder(new EmptyBorder(15, 10, 15, 10));
        add(title, BorderLayout.NORTH);

        // ---------- Coach Panel ----------
        coachPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 25));
        coachPanel.setBackground(Color.WHITE);
        add(coachPanel, BorderLayout.CENTER);

        loadCoaches();

        setVisible(true);
    }

    private void loadCoaches() {

        List<String[]> coaches = CoachDAO.getCoachesBySchedule(scheduleId);

        if (coaches.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No coaches available");
            return;
        }

        for (String[] c : coaches) {

            String coachId = c[0];
            String type = c[1];
            String seats = c[2];

            RoundedButton btn = new RoundedButton(
                    "<html><center>" +
                            "<b>Coach " + coachId + "</b><br>" +
                            "Class : " + type + "<br>" +
                            "Seats : " + seats +
                            "</center></html>"
            );

            btn.setPreferredSize(new Dimension(170, 95));
            btn.setFont(new Font("Arial", Font.BOLD, 13));

            // Color by class
            if (type.equalsIgnoreCase("AC")) {
                btn.setBackground(new Color(173, 216, 230));
            } else if (type.equalsIgnoreCase("SL")) {
                btn.setBackground(new Color(144, 238, 144));
            } else {
                btn.setBackground(new Color(255, 228, 181));
            }

            btn.addActionListener(e -> {
                int selectedCoachId = Integer.parseInt(coachId);
                new Seat(selectedCoachId);
            });

            coachPanel.add(btn);
        }
    }

    // ---------- Rounded Button ----------
    class RoundedButton extends JButton {

        public RoundedButton(String text) {
            super(text);
            setFocusPainted(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(getModel().isPressed()
                    ? getBackground().darker()
                    : getBackground());

            g2.fill(new RoundRectangle2D.Double(
                    0, 0, getWidth(), getHeight(), 30, 30));

            super.paintComponent(g);
            g2.dispose();
        }
    }

    public static void main(String[] args) {
        new Coach("201");
    }
}
