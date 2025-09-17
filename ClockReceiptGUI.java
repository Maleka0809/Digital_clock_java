import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ClockReceiptGUI extends JFrame {
    private ClockDisplay clock;
    private JTextArea textArea;
    private Timer timer;

    public ClockReceiptGUI() {
        clock = new ClockDisplay();

        setTitle("Clock Receipt");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 16));

        add(new JScrollPane(textArea));


        timer = new Timer(1000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clock.timeTick();
                updateText();
            }
        });
        timer.start();

        updateText();
    }

    private void updateText() {
        textArea.setText(
            "===== CLOCK =====\n" +
            "Date : " + clock.getDate() + "\n" +
            "Time : " + clock.getTime() + "\n" +
            "================="
        );
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ClockReceiptGUI().setVisible(true);
        });
    }
}
