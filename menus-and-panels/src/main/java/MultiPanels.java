import javax.swing.*;
import java.awt.*;

public class MultiPanels {
    public JPanel createHomePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.LIGHT_GRAY);

        JLabel label = new JLabel("WELCOME THIS IS THE HOMEPAGE", JLabel.CENTER);
        label.setFont(new Font("Arial", Font.BOLD,20));

        panel.add(label,BorderLayout.CENTER);
        return panel;
    }

    public JPanel createSettingPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.lightGray);
        panel.setLayout(new GridLayout(3,2,10,10));

        panel.add(new JLabel("User Name:"));
        panel.add(new JTextField());

        panel.add(new JLabel("Password:"));
        panel.add(new JTextField());

        panel.add(new JLabel("Notifications:"));
        panel.add(new JCheckBox("Enable"));

        return panel;
    }

    public JPanel createAboutPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);

        JTextArea textArea = new JTextArea(
                "This is a sample Java Swing Application.\n\n" +
                        "It demonstrates:\n" +
                        "- JMenu usage\n" +
                        "- JPanel organization\n" +
                        "- Navigation using CardLayout"
        );
        textArea.setEditable(false);

        panel.add(textArea);

        return panel;
    }
}