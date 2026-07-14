import javax.swing.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;


public class ReservationFrame extends JFrame {

    JTextField nameField, ageField, fromField, toField;

    JComboBox<String> genderBox;
    JComboBox<String> trainBox;

    JButton bookButton;
    JButton cancelButton;


    public ReservationFrame() {


        setTitle("Online Reservation System");
        setSize(500,500);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);



        JLabel title = new JLabel("Train Reservation Form");
        title.setBounds(150,20,250,30);
        add(title);



        JLabel nameLabel = new JLabel("Passenger Name:");
        nameLabel.setBounds(50,80,120,25);
        add(nameLabel);


        nameField = new JTextField();
        nameField.setBounds(200,80,200,25);
        add(nameField);




        JLabel ageLabel = new JLabel("Age:");
        ageLabel.setBounds(50,120,120,25);
        add(ageLabel);


        ageField = new JTextField();
        ageField.setBounds(200,120,200,25);
        add(ageField);




        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(50,160,120,25);
        add(genderLabel);


        String genders[] = {
                "Male",
                "Female",
                "Other"
        };


        genderBox = new JComboBox<>(genders);
        genderBox.setBounds(200,160,200,25);
        add(genderBox);





        JLabel trainLabel = new JLabel("Train Name:");
        trainLabel.setBounds(50,200,120,25);
        add(trainLabel);



        String trains[] = {
                "Rajdhani Express",
                "Godavari Express",
                "Charminar Express"
        };


        trainBox = new JComboBox<>(trains);
        trainBox.setBounds(200,200,200,25);
        add(trainBox);






        JLabel fromLabel = new JLabel("From:");
        fromLabel.setBounds(50,240,120,25);
        add(fromLabel);



        fromField = new JTextField();
        fromField.setBounds(200,240,200,25);
        add(fromField);






        JLabel toLabel = new JLabel("To:");
        toLabel.setBounds(50,280,120,25);
        add(toLabel);



        toField = new JTextField();
        toField.setBounds(200,280,200,25);
        add(toField);







        bookButton = new JButton("Book Ticket");
        bookButton.setBounds(80,350,130,40);
        add(bookButton);



        cancelButton = new JButton("Cancel Ticket");
        cancelButton.setBounds(250,350,130,40);
        add(cancelButton);





        // BOOK TICKET BUTTON

        bookButton.addActionListener(new ActionListener(){


            public void actionPerformed(ActionEvent e){


                String name = nameField.getText();
                String ageText = ageField.getText();

                String gender =
                        genderBox.getSelectedItem().toString();

                String train =
                        trainBox.getSelectedItem().toString();

                String source =
                        fromField.getText();

                String destination =
                        toField.getText();




                if(name.isEmpty() ||
                        ageText.isEmpty() ||
                        source.isEmpty() ||
                        destination.isEmpty()){


                    JOptionPane.showMessageDialog(
                            null,
                            "Please fill all fields"
                    );

                    return;

                }




                try{


                    int age =
                            Integer.parseInt(ageText);



                    String pnr =
                            "PNR" + System.currentTimeMillis();



                    Connection con =
                            DatabaseConnection.getConnection();



                    String query =
                    "INSERT INTO reservations " +
                    "(pnr, passenger_name, age, gender, train_name, source, destination) " +
                    "VALUES(?,?,?,?,?,?,?)";



                    PreparedStatement ps =
                            con.prepareStatement(query);



                    ps.setString(1,pnr);
                    ps.setString(2,name);
                    ps.setInt(3,age);
                    ps.setString(4,gender);
                    ps.setString(5,train);
                    ps.setString(6,source);
                    ps.setString(7,destination);



                    ps.executeUpdate();




                    JOptionPane.showMessageDialog(
                            null,
                            "Ticket Booked Successfully\nPNR : "
                            + pnr
                    );



                    nameField.setText("");
                    ageField.setText("");
                    fromField.setText("");
                    toField.setText("");



                }
                catch(NumberFormatException ex){


                    JOptionPane.showMessageDialog(
                            null,
                            "Age must be numeric"
                    );


                }
                catch(Exception ex){


                    ex.printStackTrace();


                    JOptionPane.showMessageDialog(
                            null,
                            "Booking Failed"
                    );

                }


            }


        });






        // CANCEL BUTTON

        cancelButton.addActionListener(new ActionListener(){


            public void actionPerformed(ActionEvent e){


                new CancellationFrame();


            }


        });




        setVisible(true);


    }

}