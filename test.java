import javax.swing.*;
import java.awt.*;

public class test {
        public static void main(String[] args) {

            JFrame frame = new JFrame("Minecraft");

            frame.setSize(800, 500);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(null);
            frame.getContentPane().setBackground(new Color(75, 110, 45));

            JLabel title = new JLabel("MINECRAFT");
            title.setFont(new Font("Arial", Font.BOLD, 50));
            title.setForeground(Color.WHITE);
            title.setBounds(240, 50, 400, 80);

            JButton play = new JButton("Singleplayer");
            play.setBounds(250, 170, 300, 50);

            JButton multiplayer = new JButton("Multiplayer");
            multiplayer.setBounds(250, 230, 300, 50);

            JButton quit = new JButton("Quit Game");
            quit.setBounds(250, 290, 300, 50);

            quit.addActionListener(e -> System.exit(0));
            play.addActionListener(e -> {
                JOptionPane.showMessageDialog(frame, "Welcome to Minecraft!");});

            frame.add(title);
            frame.add(play);
            frame.add(multiplayer);
            frame.add(quit);

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        }
    }

