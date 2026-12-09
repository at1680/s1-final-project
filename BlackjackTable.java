import javax.swing.*;
import java.awt.*;
import java.io.File;
import javax.imageio.ImageIO;
import java.io.IOException;

public class BlackjackTable extends JFrame {
    private JLabel messageLabel;
    private Image backgroundImage;
    private JPanel backgroundPanel;
    private Timer messageTimer;

    // Constructor: Sets up the window, background image, and text label
    public BlackjackTable(String title, String imagePath, int width, int height) {
        setTitle(title);
        setSize(width, height);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centers the window on your screen

        // Load the background image from your computer
        try {
            backgroundImage = ImageIO.read(new File(imagePath));
        } catch (IOException e) {
            System.err.println("Could not load image at: " + imagePath);
            e.printStackTrace();
        }

        // Create a custom JPanel that draws the image stretched to fit the window
        backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        backgroundPanel.setLayout(new BorderLayout()); // Helps center the text

        // Set up the label to display your messages
        messageLabel = new JLabel();
        messageLabel.setFont(new Font("Arial", Font.BOLD, 15));
        messageLabel.setForeground(Color.WHITE); // Text color
        
        // Add a semi-transparent dark box behind the text so it's readable on any image
        messageLabel.setOpaque(true);
        messageLabel.setBackground(new Color(0, 0, 0, 150)); 
        messageLabel.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));

        JPanel messagePanel = new JPanel();
        messagePanel.setOpaque(false);
        messagePanel.setLayout(new FlowLayout(FlowLayout.CENTER));

        messagePanel.add(messageLabel);

        backgroundPanel.add(messagePanel, BorderLayout.SOUTH);
        setContentPane(backgroundPanel);
        setVisible(true);
    }

    public void changeBackground(String imagePath) {
        try {
            Image newImage = ImageIO.read(new File(imagePath));

            if (newImage == null) {
                System.out.println("Image could not be found or is not a supported format.");
                return;
            }

            SwingUtilities.invokeLater(() -> {
                backgroundImage = newImage;
                backgroundPanel.repaint();
            });

        } catch (IOException e) {
            System.out.println("Could not load image: " + imagePath);
            e.printStackTrace();
        }
    }

    // Call this method whenever you want to print a message to the frame
    public void displayMessage(String message) {
        SwingUtilities.invokeLater(() -> {

        if (messageTimer != null) {
            messageTimer.stop();
        }

        messageLabel.setText("<html><div style='text-align: center;'>"
            + message + "</div></html>");

        messageTimer = new Timer(2000, e -> {
            messageLabel.setText("");
        });

        messageTimer.setRepeats(false);
        messageTimer.start();
    });
    }
}