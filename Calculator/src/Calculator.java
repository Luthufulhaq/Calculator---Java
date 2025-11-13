import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class Calculator implements ActionListener {

    boolean isOperatorClicked = false;
    String operator = "";
    String oldValue = "";

    JFrame jf;
    JLabel displayLabel;

    JButton sevenButton, eightButton, nineButton;
    JButton fourButton, fiveButton, sixButton;
    JButton oneButton, twoButton, threeButton;
    JButton dotButton, zeroButton, equalButton;
    JButton divButton, mulButton, minusButton, plusButton;
    JButton clearButton;

    public Calculator() {
        jf = new JFrame("Calculator");
        jf.setLayout(null);
        jf.setSize(450, 600);
        jf.setLocation(500, 150);
        jf.setResizable(false);

        displayLabel = new JLabel();
        displayLabel.setFont(new Font("Mono", Font.PLAIN, 30));
        displayLabel.setBounds(30, 40, 380, 60);
        displayLabel.setBackground(Color.DARK_GRAY);
        displayLabel.setOpaque(true);
        displayLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        displayLabel.setForeground(Color.WHITE);
        jf.add(displayLabel);

        // Number buttons
        String[] numbers = { "7", "8", "9", "4", "5", "6", "1", "2", "3", ".", "0", "=" };
        JButton[] numButtons = new JButton[numbers.length];
        int x = 30, y = 130, index = 0;

        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 3; col++) {
                numButtons[index] = new JButton(numbers[index]);
                numButtons[index].setBounds(x + col * 100, y + row * 100, 80, 80);
                numButtons[index].setFont(new Font("Arial", Font.BOLD, 30));
                numButtons[index].addActionListener(this);
                jf.add(numButtons[index]);
                index++;
            }
        }

        sevenButton = numButtons[0];
        eightButton = numButtons[1];
        nineButton = numButtons[2];
        fourButton = numButtons[3];
        fiveButton = numButtons[4];
        sixButton = numButtons[5];
        oneButton = numButtons[6];
        twoButton = numButtons[7];
        threeButton = numButtons[8];
        dotButton = numButtons[9];
        zeroButton = numButtons[10];
        equalButton = numButtons[11];

        // Operator buttons
        clearButton = new JButton("Clr");
        clearButton.setBounds(330, 130, 80, 60);
        clearButton.setFont(new Font("Arial", Font.BOLD, 25));
        clearButton.addActionListener(this);
        jf.add(clearButton);

        divButton = new JButton("/");
        divButton.setBounds(330, 210, 80, 60);
        divButton.setFont(new Font("Arial", Font.BOLD, 30));
        divButton.addActionListener(this);
        jf.add(divButton);

        mulButton = new JButton("*");
        mulButton.setBounds(330, 290, 80, 60);
        mulButton.setFont(new Font("Arial", Font.BOLD, 30));
        mulButton.addActionListener(this);
        jf.add(mulButton);

        minusButton = new JButton("-");
        minusButton.setBounds(330, 370, 80, 60);
        minusButton.setFont(new Font("Arial", Font.BOLD, 30));
        minusButton.addActionListener(this);
        jf.add(minusButton);

        plusButton = new JButton("+");
        plusButton.setBounds(330, 450, 80, 60);
        plusButton.setFont(new Font("Arial", Font.BOLD, 30));
        plusButton.addActionListener(this);
        jf.add(plusButton);

        jf.setVisible(true);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if (command.matches("[0-9]") || command.equals(".")) {
            if (isOperatorClicked) {
                displayLabel.setText(command);
                isOperatorClicked = false;
            } else {
                displayLabel.setText(displayLabel.getText() + command);
            }
        } else if (command.equals("+") || command.equals("-") ||
                   command.equals("*") || command.equals("/")) {

            isOperatorClicked = true;
            oldValue = displayLabel.getText();
            operator = command;

        } else if (command.equals("=")) {
            String newValue = displayLabel.getText();
            if (oldValue.isEmpty() || newValue.isEmpty()) return;

            double result = 0.0;
            double oldVal = Double.parseDouble(oldValue);
            double newVal = Double.parseDouble(newValue);

            switch (operator) {
                case "+": result = oldVal + newVal; break;
                case "-": result = oldVal - newVal; break;
                case "*": result = oldVal * newVal; break;
                case "/":
                    if (newVal == 0) {
                        displayLabel.setText("Error");
                        return;
                    }
                    result = oldVal / newVal;
                    break;
                default: return;
            }

            displayLabel.setText(String.valueOf(result));
            isOperatorClicked = true;
            oldValue = "";
            operator = "";

        } else if (command.equals("Clr")) {
            displayLabel.setText("");
            oldValue = "";
            operator = "";
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}
