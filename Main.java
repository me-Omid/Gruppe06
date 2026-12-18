import javax.swing.*;
import java.awt.*;
import memx.Start;

public class Main {

    public Main(String name) {

        JFrame frame = new JFrame("Gruppe Zächs");
        frame.setSize(600, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JLabel titel = new JLabel("Gruppe Zächs");
        titel.setFont(new Font("Arial", Font.BOLD, 30));
        titel.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel menuPanel = new JPanel(new GridLayout(2, 3, 15, 15));


        // Omid
        JButton memx = new JButton("MemX");
        memx.setFont(new Font("Arial", Font.BOLD, 18));

        memx.addActionListener(e -> {
            new Start();
        });

         menuPanel.add(memx);
         // Mohamed
        JButton phishing = new JButton("Phishing-Jäger");
        phishing.setFont(new Font("Arial", Font.BOLD, 18));

        phishing.addActionListener(e -> {
            app.Main.main(new String[0]);
        });
        menuPanel.add(phishing);

        // Siele hier Eintragen
        /*
         
        // name
        JButton memx = new JButton("MemX");
        memx.setFont(new Font("Arial", Font.BOLD, 18));

        memx.addActionListener(e -> {
            new Start(name);
        });
        menuPanel.add(memx);

                // name
        JButton memx = new JButton("MemX");
        memx.setFont(new Font("Arial", Font.BOLD, 18));

        memx.addActionListener(e -> {
            new Start(name);
        });
        menuPanel.add(memx);

                // name
        JButton memx = new JButton("MemX");
        memx.setFont(new Font("Arial", Font.BOLD, 18));

        memx.addActionListener(e -> {
            new Start(name);
        });
        menuPanel.add(memx);

        // name
        JButton memx = new JButton("MemX");
        memx.setFont(new Font("Arial", Font.BOLD, 18));

        memx.addActionListener(e -> {
            new Start(name);
        });
        menuPanel.add(memx);

        // name
        JButton memx = new JButton("MemX");
        memx.setFont(new Font("Arial", Font.BOLD, 18));

        memx.addActionListener(e -> {
            new Start(name);
        });
        menuPanel.add(memx);

        */


        JPanel panel = new JPanel(new BorderLayout(20, 40));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 40, 40));

        panel.add(titel, BorderLayout.NORTH);
        panel.add(menuPanel, BorderLayout.CENTER);

        frame.add(panel);
        frame.setVisible(true);
    }
}