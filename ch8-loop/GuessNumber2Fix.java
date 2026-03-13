import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class GuessNumber2Fix extends JFrame {
    private int targetNumber;
    private int score = 100;
    private int attempts = 0;
    
    // UI Components
    private JTextField inputField;
    private JLabel statusLabel;
    private JLabel scoreLabel;
    private JButton guessButton;
    private JPanel mainPanel;

    public GuessNumber2Fix() {
        // ตั้งค่าพื้นฐานของ Window
        setTitle("Ultimate Guess Number - God Mode");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // ให้อยู่กลางจอ

        initGame();
        initUI();
    }

    private void initGame() {
        targetNumber = new Random().nextInt(100);
        score = 100;
        attempts = 0;
    }

    private void initUI() {
        mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(44, 62, 80)); // สี Dark Blue Slate
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // หัวข้อ
        JLabel titleLabel = new JLabel("ทายตัวเลข (0-99)");
        titleLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        mainPanel.add(titleLabel, gbc);

        // ช่องกรอกเลข
        inputField = new JTextField(5);
        inputField.setFont(new Font("Tahoma", Font.PLAIN, 24));
        inputField.setHorizontalAlignment(JTextField.CENTER);
        gbc.gridy = 1; gbc.gridwidth = 1;
        mainPanel.add(inputField, gbc);

        // ปุ่มกดทาย
        guessButton = new JButton("GUESS!");
        guessButton.setBackground(new Color(46, 204, 113));
        guessButton.setForeground(Color.WHITE);
        guessButton.setFocusPainted(false);
        gbc.gridx = 1;
        mainPanel.add(guessButton, gbc);

        // ป้ายบอกสถานะ
        statusLabel = new JLabel("ป้อนตัวเลขแล้วกด Guess!");
        statusLabel.setForeground(new Color(236, 240, 241));
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        mainPanel.add(statusLabel, gbc);

        // ป้ายบอกคะแนน
        scoreLabel = new JLabel("Score: 100 | Attempts: 0");
        scoreLabel.setForeground(new Color(241, 196, 15));
        gbc.gridy = 3;
        mainPanel.add(scoreLabel, gbc);

        // ปุ่มกดเช็คเงื่อนไข
        guessButton.addActionListener(e -> checkGuess());
        
        // ให้กด Enter ในช่อง Text ได้เลย
        inputField.addActionListener(e -> checkGuess());

        add(mainPanel);
    }

    private void checkGuess() {
        try {
            int guess = Integer.parseInt(inputField.getText());
            attempts++;
            
            if (guess > targetNumber) {
                statusLabel.setText("📈 มากเกินไป! (Too High)");
                mainPanel.setBackground(new Color(192, 57, 43)); // เปลี่ยนเป็นสีแดง
                score -= 5;
            } else if (guess < targetNumber) {
                statusLabel.setText("📉 น้อยเกินไป! (Too Low)");
                mainPanel.setBackground(new Color(41, 128, 185)); // เปลี่ยนเป็นสีฟ้า
                score -= 5;
            } else {
                handleWin();
            }

            scoreLabel.setText("Score: " + Math.max(0, score) + " | Attempts: " + attempts);
            inputField.setText("");
            inputField.requestFocus();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "กรุณาใส่เฉพาะตัวเลข!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleWin() {
        mainPanel.setBackground(new Color(39, 174, 96)); // สีเขียวชนะ
        String rank = (score > 80) ? "S (God)" : (score > 50) ? "A (Pro)" : "B (Normal)";
        
        JOptionPane.showMessageDialog(this, 
            "ยินดีด้วย! คุณชนะแล้ว\nตัวเลขคือ: " + targetNumber + 
            "\nคะแนน: " + score + "\nRank: " + rank);
        
        // ถามว่าจะเล่นใหม่ไหม
        int choice = JOptionPane.showConfirmDialog(this, "เล่นใหม่อีกรอบไหม?", "New Game", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            initGame();
            statusLabel.setText("เริ่มเกมใหม่แล้ว! ทายมาเลย");
            scoreLabel.setText("Score: 100 | Attempts: 0");
            mainPanel.setBackground(new Color(44, 62, 80));
        } else {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        // รัน UI บน Event Dispatch Thread (Thread-safe)
        SwingUtilities.invokeLater(() -> {
            new GuessNumber2Fix().setVisible(true);
        });
    }
}