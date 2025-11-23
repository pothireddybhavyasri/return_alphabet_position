import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AlphabetPositionGUI extends JFrame implements ActionListener {

    JTextField inputField;
    JTextArea outputArea;
    JButton convertBtn, clearBtn;

    public AlphabetPositionGUI() {

        setTitle("Alphabet Position Finder");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // MAIN PANEL WITH GRADIENT BACKGROUND
        JPanel mainPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(255, 170, 170),
                        0, getHeight(), new Color(120, 180, 255));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(null);

        JLabel title = new JLabel("Alphabet Position Finder");
        title.setBounds(90, 20, 350, 35);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        mainPanel.add(title);

        JLabel inputLabel = new JLabel("Enter text:");
        inputLabel.setBounds(40, 80, 150, 30);
        inputLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        inputLabel.setForeground(Color.WHITE);
        mainPanel.add(inputLabel);

        inputField = new JTextField();
        inputField.setBounds(140, 80, 300, 30);
        inputField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        inputField.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        mainPanel.add(inputField);

        convertBtn = new JButton("Convert");
        convertBtn.setBounds(120, 130, 110, 35);
        convertBtn.setBackground(new Color(0, 150, 136));
        convertBtn.setForeground(Color.WHITE);
        convertBtn.setFocusPainted(false);
        convertBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        convertBtn.addActionListener(this);
        mainPanel.add(convertBtn);

        clearBtn = new JButton("Clear");
        clearBtn.setBounds(260, 130, 110, 35);
        clearBtn.setBackground(new Color(244, 67, 54));
        clearBtn.setForeground(Color.WHITE);
        clearBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        clearBtn.setFocusPainted(false);
        clearBtn.addActionListener(this);
        mainPanel.add(clearBtn);

        outputArea = new JTextArea();
        outputArea.setFont(new Font("Consolas", Font.PLAIN, 16));
        outputArea.setEditable(false);
        outputArea.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
        outputArea.setBackground(new Color(255, 255, 255, 230));

        JScrollPane sp = new JScrollPane(outputArea);
        sp.setBounds(40, 190, 400, 140);
        sp.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        mainPanel.add(sp);

        add(mainPanel);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == convertBtn) {
            String text = inputField.getText();
            StringBuilder sb = new StringBuilder();

            for (char ch : text.toCharArray()) {
                if (Character.isLetter(ch)) {
                    int pos = Character.toLowerCase(ch) - 'a' + 1;
                    sb.append(ch).append(" → ").append(pos).append("\n");
                }
            }

            outputArea.setText(sb.length() == 0 ? "No alphabets found." : sb.toString());
        }

        if (e.getSource() == clearBtn) {
            inputField.setText("");
            outputArea.setText("");
        }
    }

    public static void main(String[] args) {
        new AlphabetPositionGUI();
    }
}
