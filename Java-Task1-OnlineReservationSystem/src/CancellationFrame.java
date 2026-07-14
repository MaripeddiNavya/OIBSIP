import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class CancellationFrame extends JFrame {


    JTextField pnrField;
    JButton cancelButton;


    public CancellationFrame(){


        setTitle("Cancel Ticket");
        setSize(400,250);
        setLayout(null);
        setLocationRelativeTo(null);



        JLabel label = new JLabel("Enter PNR:");

        label.setBounds(50,50,100,25);

        add(label);



        pnrField = new JTextField();

        pnrField.setBounds(150,50,150,25);

        add(pnrField);



        cancelButton = new JButton("Cancel Ticket");

        cancelButton.setBounds(120,110,150,40);

        add(cancelButton);




        cancelButton.addActionListener(new ActionListener(){


            public void actionPerformed(ActionEvent e){


                String pnr = pnrField.getText();



                try{


                    Connection con =
                            DatabaseConnection.getConnection();



                    String query =
                    "DELETE FROM reservations WHERE pnr=?";



                    PreparedStatement ps =
                            con.prepareStatement(query);



                    ps.setString(1,pnr);



                    int result =
                            ps.executeUpdate();




                    if(result>0){


                        JOptionPane.showMessageDialog(
                                null,
                                "Ticket Cancelled Successfully"
                        );


                    }
                    else{


                        JOptionPane.showMessageDialog(
                                null,
                                "PNR Not Found"
                        );


                    }



                }
                catch(Exception ex){


                    ex.printStackTrace();


                    JOptionPane.showMessageDialog(
                            null,
                            "Cancellation Failed"
                    );


                }


            }


        });



        setVisible(true);

    }


}