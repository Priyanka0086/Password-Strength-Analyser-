import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CyberPasswordTool {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Cyber Password Security Tool");
        frame.setSize(470,300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        Color bg = new Color(30,30,30);
        Color fg = Color.WHITE;

        JPanel panel = new JPanel(new GridLayout(6,1,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(15,20,15,20));
        panel.setBackground(bg);

        JLabel title = new JLabel("Password Strength Analyzer", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(fg);

        JPanel passPanel = new JPanel(new BorderLayout(10,10));
        passPanel.setBackground(bg);

        JLabel passLabel = new JLabel("Enter Password:");
        passLabel.setForeground(fg);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setBackground(new Color(50,50,50));
        passwordField.setForeground(Color.WHITE);
        passwordField.setCaretColor(Color.WHITE);

        passPanel.add(passLabel, BorderLayout.WEST);
        passPanel.add(passwordField, BorderLayout.CENTER);

        JCheckBox showPassword = new JCheckBox("Show Password");
        showPassword.setBackground(bg);
        showPassword.setForeground(fg);

        JLabel result = new JLabel("Start typing...");
        result.setFont(new Font("Segoe UI", Font.BOLD, 14));
        result.setForeground(Color.LIGHT_GRAY);

        JLabel crackTime = new JLabel("Estimated Crack Time: ");
        crackTime.setForeground(Color.CYAN);

        JTextArea suggestion = new JTextArea();
        suggestion.setEditable(false);
        suggestion.setBackground(bg);
        suggestion.setForeground(Color.LIGHT_GRAY);
        suggestion.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        panel.add(title);
        panel.add(passPanel);
        panel.add(showPassword);
        panel.add(result);
        panel.add(crackTime);
        panel.add(suggestion);

        frame.add(panel);

        // Show / Hide password
        showPassword.addActionListener(e -> {
            if(showPassword.isSelected())
                passwordField.setEchoChar((char)0);
            else
                passwordField.setEchoChar('*');
        });

        passwordField.addKeyListener(new KeyAdapter() {

            public void keyReleased(KeyEvent e) {

                String password = new String(passwordField.getPassword());

                boolean upper=false, lower=false, digit=false, special=false;

                for(char c : password.toCharArray()){

                    if(Character.isUpperCase(c))
                        upper=true;
                    else if(Character.isLowerCase(c))
                        lower=true;
                    else if(Character.isDigit(c))
                        digit=true;
                    else
                        special=true;
                }

                int strength=0;
                StringBuilder tips = new StringBuilder("Suggestions:\n");

                if(upper) strength++; else tips.append("• Add uppercase letter\n");
                if(lower) strength++; else tips.append("• Add lowercase letter\n");
                if(digit) strength++; else tips.append("• Add number\n");
                if(special) strength++; else tips.append("• Add special character\n");

                if(password.length()<8)
                    tips.append("• Use at least 8 characters\n");

                // Strength Result
                if(password.length()<8 || strength<=2){
                    result.setText("Weak Password");
                    result.setForeground(Color.RED);
                }
                else if(strength==3){
                    result.setText("Medium Password");
                    result.setForeground(Color.ORANGE);
                }
                else{
                    result.setText("Strong Password");
                    result.setForeground(Color.GREEN);
                    tips = new StringBuilder("Good password!");
                }

                suggestion.setText(tips.toString());

                // Crack time estimation
                int charset = 0;
                if(lower) charset += 26;
                if(upper) charset += 26;
                if(digit) charset += 10;
                if(special) charset += 32;

                double combinations = Math.pow(charset, password.length());

                double guessesPerSecond = 1e9; // assumed attacker speed
                double seconds = combinations / guessesPerSecond;

                String timeEstimate;

                if(seconds < 60)
                    timeEstimate = "Instantly cracked";
                else if(seconds < 3600)
                    timeEstimate = "Minutes";
                else if(seconds < 86400)
                    timeEstimate = "Hours";
                else if(seconds < 31536000)
                    timeEstimate = "Days";
                else
                    timeEstimate = "Years";

                crackTime.setText("Estimated Crack Time: " + timeEstimate);
            }
        });

        frame.setVisible(true);
    }
}