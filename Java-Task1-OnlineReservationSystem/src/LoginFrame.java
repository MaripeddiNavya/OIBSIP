import javax.swing.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;
    JButton loginButton;

    public LoginFrame() {

        setTitle("Online Reservation System - Login");
        setSize(400,300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);


        JLabel title = new JLabel("Login Page");
        title.setBounds(160,30,100,30);
        add(title);


        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(50,80,100,25);
        add(usernameLabel);


        usernameField = new JTextField();
        usernameField.setBounds(150,80,150,25);
        add(usernameField);



        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50,120,100,25);
        add(passwordLabel);


        passwordField = new JPasswordField();
        passwordField.setBounds(150,120,150,25);
        add(passwordField);



        loginButton = new JButton("Login");
        loginButton.setBounds(140,170,100,35);
        add(loginButton);



        loginButton.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent e){

                String username = usernameField.getText();

                String password = new String(passwordField.getPassword());


                // Temporary login validation
                // Later we will replace this with MySQL checking

                if(username.equals("admin") && password.equals("1234"))
                {

                    JOptionPane.showMessageDialog(
                            null,
                            "Login Successful"
                    );


                    // Open Reservation Form
                    new ReservationFrame();


                    // Close Login Window
                    dispose();

                }
                else
                {

                    JOptionPane.showMessageDialog(
                            null,
                            "Invalid Username or Password"
                    );

                }

            }

        });


        setVisible(true);

    }



    public static void main(String args[]){

        new LoginFrame();

    }

}