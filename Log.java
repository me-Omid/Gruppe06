import javax.swing.*;
import java.awt.*;

public class Log {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Login");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JLabel titel = new JLabel("Gruppe Zächs");
        

        JTextField nameInput = new JTextField();
        nameInput.setPreferredSize(new Dimension(250, 35));

        JButton weiterButton = new JButton("Weiter");
        weiterButton.setPreferredSize(new Dimension(250, 35));

        weiterButton.addActionListener(e -> {

            new Main(nameInput.getText());

        });

        JPanel panel = new JPanel();


        titel.setAlignmentX(Component.CENTER_ALIGNMENT);
        nameInput.setMaximumSize(new Dimension(250, 35));
        weiterButton.setMaximumSize(new Dimension(250, 35));


        panel.add(titel);

        panel.add(nameInput);

        panel.add(weiterButton);


        frame.add(panel);
        frame.setVisible(true);
    }
}