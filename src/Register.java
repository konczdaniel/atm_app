import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;

public class Register extends JFrame{
    private JTextField userField;
    private JPasswordField passField;
    private JButton registerButton;
    private JButton backButton;
    private JPanel register;
    private HashMap<String, String> users;
    private HashMap<String, Double> balances;

    public Register(HashMap<String, String> users, HashMap<String, Double> balances) {

        this.users = users;
        this.balances = balances;
        registerInitializer();
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String user = userField.getText();
                String pass = new String(passField.getPassword());

                if (users.containsKey(user)) {
                    JOptionPane.showMessageDialog(null, "Username already exists!");
                } else {
                    users.put(user, pass);
                    balances.put(user, 0.0);
                    JOptionPane.showMessageDialog(null, "Registration Successful!");
                    dispose();
                    new Login();
                }
            }
        });
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new Login();
            }
        });
    }
    private void registerInitializer(){
        setContentPane(register);
        setTitle("ATM Login");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }


}
