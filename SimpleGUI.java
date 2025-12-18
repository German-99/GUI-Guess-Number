import javax.swing.*;
import java.util.Random;

public class SimpleGUI {
  public static void main(String[] args) {

  // Create a new window (JFrame)
  JFrame frame = new JFrame("My First GUI");
  frame.setSize(300, 150);
  frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  frame.setLayout(null); // absolute positioning

  frame.setVisible(true);

JLabel label2 = new JLabel("Choice a number between 1 and 10:");
label2.setBounds(5, 1, 250, 25);

  // text field
JTextField textField = new JTextField();
textField.setBounds(20, 20, 150, 25);

// button
JButton button = new JButton("Click Me");
button.setBounds(180, 20, 90, 25);

// label
JLabel label = new JLabel("Hello!");
label.setBounds(20, 60, 250, 25);


// Add components to the frame
frame.add(label2);
frame.add(textField);
frame.add(button);
frame.add(label);

button.addActionListener(e -> {
    Random rand = new Random();
    int guess = rand.nextInt(11) + 1; 

    try {
      String number = textField.getText();
      int num = Integer.parseInt(number);

      if (guess == num) {
      label.setText("Correct the number is " + num);
    } else {
      label.setText("Incorrect number");
      }
    } catch  (NumberFormatException ex) {
      label.setText("Please enter a valid number");
    }

    
});
  }
}