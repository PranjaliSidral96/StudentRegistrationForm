# StudentRegistrationForm

# Java Swing Registration Form

A simple desktop GUI Registration Form built with Java Swing (`javax.swing` and `java.awt`).

## Features

- **User Input Fields**:
  - **Name** (`JTextField`)
  - **Email** (`JTextField`)
  - **Password** (`JPasswordField`)
  - **Gender Selection** (`JRadioButton` grouped with `ButtonGroup`: Male, Female, Other)
  - **Course Selection** (`JComboBox`: Java, Python, Web Development, Data Science)
- **Form Validation**: Ensures all fields are filled and a valid course is selected before registration.
- **Interactive Popups**: Displays confirmation or warning messages using `JOptionPane`.
- **Reset Functionality**: Clears all inputs and resets selections to their default states.

## Prerequisites

- **Java Development Kit (JDK)** 8 or higher installed on your system.
- Verify installation by running:
  ```bash
  java -version
  javac -version
  ```

## How to Compile and Run

1. Open a terminal or command prompt in the project directory containing `RegistrationForm.java`.
2. Compile the Java source file:
   ```bash
   javac RegistrationForm.java
   ```
3. Run the compiled program:
   ```bash
   java RegistrationForm
   ```

## Project Structure

```text
.
├── RegistrationForm.java   # Main application source code
└── README.md               # Project documentation
```

