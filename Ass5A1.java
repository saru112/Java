package Slip1;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
//slip 12_2
public class Ass5A1 extends JFrame implements ActionListener {

    private JTextField display;
    private String operator = "";
    private double firstNumber = 0;

    public Ass5A1() {
        setTitle("Simple Calculator");
        setSize(300, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

       
        display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 24));
        add(display, BorderLayout.NORTH);

       
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4, 5, 5));

       
        String[] buttonLabels = {
            "7", "8", "9", "+",
            "4", "5", "6", "-",
            "1", "2", "3", "*",
            "C", "0", "=", "%"
        };

        
        for (String label : buttonLabels) {
            JButton button = new JButton(label);
            button.setFont(new Font("Arial", Font.BOLD, 20));
            button.addActionListener(this);
            panel.add(button);
        }

        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String input = e.getActionCommand();

        if (input.matches("\\d")) {  
            display.setText(display.getText() + input);
        } else if (input.matches("[+\\-*/%]")) {  
            try {
                firstNumber = Double.parseDouble(display.getText());
                operator = input;
                display.setText("");
            } catch (NumberFormatException ex) {
                display.setText("Error");
            }
        } else if (input.equals("=")) {
            try {
                double secondNumber = Double.parseDouble(display.getText());
                double result = 0;

                switch (operator) {
                    case "+": result = firstNumber + secondNumber; break;
                    case "-": result = firstNumber - secondNumber; break;
                    case "*": result = firstNumber * secondNumber; break;
                    case "%": result = firstNumber % secondNumber; break;
                    default: display.setText("Error"); return;
                }

                display.setText(String.valueOf(result));
            } catch (NumberFormatException ex) {
                display.setText("Error");
            }
        } else if (input.equals("C")) {
            display.setText("");
            firstNumber = 0;
            operator = "";
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Ass5A1());
    }
}
