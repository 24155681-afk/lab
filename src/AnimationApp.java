import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AnimationApp extends JFrame implements ActionListener {

    JButton startBtn, stopBtn;
    JLabel messageLabel, imageLabel;

    String messages[] = {"Welcome", "Enjoy", "Thanks", "Visit Again"};
    int msgIndex = 0;

    ImageIcon images[];
    int imgIndex = 0;

    int x = 50, y = 50;
    boolean running = false;

    Thread t;

    AnimationApp() {
        setTitle("Animation");
        setSize(600, 500);
        setLayout(null);
        getContentPane().setBackground(Color.YELLOW);

        messageLabel = new JLabel("Welcome");
        messageLabel.setBounds(250, 50, 200, 30);
        add(messageLabel);

        // Load images (Place images in project folder)
        images = new ImageIcon[] {
                new ImageIcon("img1.png"),
                new ImageIcon("img2.png"),
                new ImageIcon("img3.png"),
                new ImageIcon("img4.png")
        };

        imageLabel = new JLabel(images[0]);
        imageLabel.setBounds(x, y, 100, 100);
        add(imageLabel);

        startBtn = new JButton("Start Animation");
        startBtn.setBounds(150, 350, 150, 30);
        add(startBtn);

        stopBtn = new JButton("Stop Animation");
        stopBtn.setBounds(320, 350, 150, 30);
        add(stopBtn);

        startBtn.addActionListener(this);
        stopBtn.addActionListener(this);

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == startBtn) {
            running = true;
            t = new Thread(() -> animate());
            t.start();
        } else if (e.getSource() == stopBtn) {
            running = false;
        }
    }

    void animate() {
        while (running) {
            try {
                // Move in square
                for (int i = 0; i < 100 && running; i++) { x++; update(); }
                for (int i = 0; i < 100 && running; i++) { y++; update(); }
                for (int i = 0; i < 100 && running; i++) { x--; update(); }
                for (int i = 0; i < 100 && running; i++) { y--; update(); }

            } catch (Exception e) {}
        }
    }

    void update() throws InterruptedException {
        // Move image
        imageLabel.setLocation(x, y);

        // Change image
        imgIndex = (imgIndex + 1) % images.length;
        imageLabel.setIcon(images[imgIndex]);

        // Change message
        msgIndex = (msgIndex + 1) % messages.length;
        messageLabel.setText(messages[msgIndex]);

        Thread.sleep(10);
    }

    public static void main(String[] args) {
        new AnimationApp();
    }
}