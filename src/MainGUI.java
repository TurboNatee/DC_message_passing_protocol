import javax.swing.*;
import java.awt.*;

public class MainGUI {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Secure SMP System - Server and Client");
        frame.setSize(900, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setLayout(new GridLayout(1, 2, 10, 0));
        frame.setLocationRelativeTo(null);

        JPanel serverPanel = new JPanel(new BorderLayout());
        serverPanel.setBorder(BorderFactory.createTitledBorder("Server Console"));

        JTextArea serverOutput = new JTextArea();
        serverOutput.setEditable(false);
        serverOutput.setBackground(Color.BLACK);
        serverOutput.setForeground(Color.GREEN);
        serverOutput.setLineWrap(true);

        JButton startServerBtn = new JButton("Start Server");
        startServerBtn.addActionListener(e -> {StartServer();});
        startServerBtn.setPreferredSize(new Dimension(150, 40));

        JPanel serverButtonContainer = new JPanel();
        serverButtonContainer.add(startServerBtn);

        serverPanel.add(new JScrollPane(serverOutput), BorderLayout.CENTER);
        serverPanel.add(serverButtonContainer, BorderLayout.SOUTH);

        JPanel clientPanel = new JPanel(new BorderLayout());
        clientPanel.setBorder(BorderFactory.createTitledBorder("Client Console"));

        JTextArea clientOutput = new JTextArea();
        clientOutput.setEditable(false);
        clientOutput.setBackground(new Color(30, 30, 30));
        clientOutput.setForeground(Color.WHITE);
        clientOutput.setLineWrap(true);

        JButton startClientBtn = new JButton("Start Client");
        startClientBtn.addActionListener(e -> {StartClient();});
        startClientBtn.setPreferredSize(new Dimension(150, 40));

        JPanel clientButtonContainer = new JPanel();
        clientButtonContainer.add(startClientBtn);

        clientPanel.add(new JScrollPane(clientOutput), BorderLayout.CENTER);
        clientPanel.add(clientButtonContainer, BorderLayout.SOUTH);

        frame.add(serverPanel);
        frame.add(clientPanel);

        frame.setVisible(true);

        serverOutput.append("System: Waiting to initialize SSL Server...\n");
        clientOutput.append("System: Client ready to connect...\n");
    }

    public static void StartServer() {
        new Thread(() -> {
            EchoServer3.main(new String[0]);
        }).start();
    }

    public static void StartClient() {
        new Thread(() -> {
            try {
                EchoClient2.main(new String[0]);
            } catch (Exception e) {
                System.out.println("Client Error: " + e.getMessage());
            }
        }).start();
    }
}