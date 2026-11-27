import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RegistrationForm extends JFrame {

    // Declare components
    JTextField nameField, emailField;
    JPasswordField passwordField;
    JRadioButton male, female, other;
    JComboBox<String> courseBox;
    JButton registerButton, resetButton;

    RegistrationForm() {
        // Frame settings
        setTitle("Registration Form");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(8, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Name
        panel.add(new JLabel("Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        // Email
        panel.add(new JLabel("Email:"));
        emailField = new JTextField();
        panel.add(emailField);

        // Password
        panel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        panel.add(passwordField);

        // Gender
        panel.add(new JLabel("Gender:"));
        JPanel genderPanel = new JPanel();
        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        other = new JRadioButton("Other");

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);
        genderGroup.add(other);

        genderPanel.add(male);
        genderPanel.add(female);
        genderPanel.add(other);
        panel.add(genderPanel);

        // Course
        panel.add(new JLabel("Course:"));
        String courses[] = { "Select Course", "Java", "Python", "Web Development", "Data Science" };
        courseBox = new JComboBox<>(courses);
        panel.add(courseBox);

        // Register button
        registerButton = new JButton("Register");
        panel.add(registerButton);

        // Reset button
        resetButton = new JButton("Reset");
        panel.add(resetButton);

        // Empty spaces for grid
        panel.add(new JLabel(""));
        panel.add(new JLabel(""));

        // Add panel to frame
        add(panel);

        // Register button action
        registerButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String email = emailField.getText();
                String password = new String(passwordField.getPassword());

                String gender = "";
                if (male.isSelected()) {
                    gender = "Male";
                } else if (female.isSelected()) {
                    gender = "Female";
                } else if (other.isSelected()) {
                    gender = "Other";
                }

                String course = (String) courseBox.getSelectedItem();

                if (name.isEmpty() || email.isEmpty() || password.isEmpty() ||
                    gender.isEmpty() || course.equals("Select Course")) {
                    JOptionPane.showMessageDialog(
                        RegistrationForm.this,
                        "Please fill all fields!"
                    );
                } else {
                    JOptionPane.showMessageDialog(
                        RegistrationForm.this,
                        "Registration Successful!\n" +
                        "Name: " + name + "\n" +
                        "Email: " + email + "\n" +
                        "Gender: " + gender + "\n" +
                        "Course: " + course
                    );
                }
            }
        });

        // Reset button action
        resetButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                nameField.setText("");
                emailField.setText("");
                passwordField.setText("");
                genderGroup.clearSelection();
                courseBox.setSelectedIndex(0);
            }
        });

        // Display frame
        setVisible(true);
    }

    public static void main(String[] args) {
        new RegistrationForm();
    }
}
