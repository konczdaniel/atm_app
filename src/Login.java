import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;

public class Login extends JFrame {
    private JTextField userField;
    private JPasswordField passField;
    private JButton registerButton;
    private JButton loginButton;
    private JPanel login;
    private static HashMap<String, String> users = new HashMap<>();
    private static HashMap<String, Double> balances = new HashMap<>();

    public Login() {
        loginInitialize();
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String user = userField.getText();
                String pass = new String(passField.getPassword());

                if (users.containsKey(user) && users.get(user).equals(pass)) {
                    JOptionPane.showMessageDialog(null, "Login Successful!");
                    dispose();
                    new ATM(user, balances);
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid credentials.");
                }
            }
        });
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new Register(users, balances);
            }
        });
    }

    private void loginInitialize(){
        setContentPane(login);
        setTitle("ATM Login");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    public static void main(String[] args) {
        new Login();
    }
}
