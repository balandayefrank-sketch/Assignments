
import javax.swing.*;
import java.awt.*;

public class MinicalCalculator extends JFrame {

    private JTextField firstNumber = new JTextField(10);
    private JTextField secondNumber = new JTextField(10);
    private JTextField result = new JTextField(10);
   
// set up new window
    public MinicalCalculator() {
        setTitle("Mini Calculator");
        setSize(300, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5 , 1));

        JLabel title = new JLabel("Mini Calculator" );
        add( createRow(title));
        add( createRow(new JLabel("First Number: "), firstNumber));
        add( createRow(new JLabel("Second Number: "), secondNumber));

        JPanel buttons = new JPanel();

         String[] operations = {"+", "-", "x", "/", "Rem"};

         for (String op : operations) {
            JButton button = new JButton(op);   

            button.setFont(new Font("Arial", Font.PLAIN, 14));
            button.setForeground(Color.BLACK);

            button.addActionListener(e -> calculate(op));
            buttons.add(button);
        }

        add(buttons);
        add(createRow(new JLabel("Result: "), result));

        result.setEditable(false);
        result.setForeground(Color.BLUE);

        setVisible(true);

    }

    private JPanel createRow(JComponent... components) {
        JPanel panel = new JPanel();

        for (JComponent component : components) {
            component.setFont(new Font("Arial", Font.PLAIN, 14));
            component.setForeground(Color.BLACK);
            panel.add(component);

            
        }
            return panel;
    }

    private void calculate(String operation) {

        String first = firstNumber.getText().trim();
        String second = secondNumber.getText().trim();

        double num1;
        double num2;
        double answer = 0;

        result.setText("");

          if (first.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "The first number cannot be blank");
            return;
        }

        if (second.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "The second number cannot be blank");
            return;
        }

        try {
            num1 = Double.parseDouble(first);

            if (!Double.isFinite(num1)) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "The first number must have only digits");
            return;
        }

        try {
            num2 = Double.parseDouble(second);

            if (!Double.isFinite(num2)) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "The second number must have only digits");
            return;
        }

        if ((operation.equals("/") || operation.equals("Rem"))
                && num2 == 0) {
            JOptionPane.showMessageDialog(this,
                    "Cannot divide by zero, change the second number");
            return;
        }

        // Perform the selected operation
        switch (operation) {
            case "+":
                answer = num1 + num2;
                break;
            case "-":
                answer = num1 - num2;
                break;
            case "x":
                answer = num1 * num2;
                break;
            case "/":
                answer = num1 / num2;
                break;
            case "Rem":
                answer = num1 % num2;
                break;
        }

        result.setText(String.valueOf(answer));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MinicalCalculator());
    }
}
        

     
