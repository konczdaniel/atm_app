import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ATM extends JFrame {
    private JLabel balanceLabel;
    private JTextField amountField;
    private JButton depositButtonn1;
    private JButton withdrawButton;
    private JButton tranzactions;
    private JButton logout;
    private JPanel atm;
    private String user;
    private HashMap<String, Double> balances;
    private List<Tranzaction> tranzactii = new ArrayList<>();

    public ATM(String user, HashMap<String, Double> balances) {
        this.user = user;
        this.balances = balances;
        atmInitializer();

        depositButtonn1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double amount = Double.parseDouble(amountField.getText());
                    double currentBalance = balances.get(user);
                    balances.put(user, currentBalance + amount);
                    balanceLabel.setText("Current Balance: $" + balances.get(user));
                    JOptionPane.showMessageDialog(null, "Deposited $" + amount);
                    amountField.setText("");
                    //salvare fisier
                    tranzactii.add(new Tranzaction("Depunere", amount));
                    SaveTXT savetxt = new SaveTXT();
                    savetxt.salveazaTranzactie(new Tranzaction("Depunere", amount), "tranzactii-" + user + ".txt");

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Invalid amount!");
                }
            }
        });

        withdrawButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double amount = Double.parseDouble(amountField.getText());
                    double currentBalance = balances.get(user);
                    if (amount > currentBalance) {
                        JOptionPane.showMessageDialog(null, "Insufficient funds!");
                    } else {
                        balances.put(user, currentBalance - amount);
                        balanceLabel.setText("Current Balance: $" + balances.get(user));
                        JOptionPane.showMessageDialog(null, "Withdrew $" + amount);
                        amountField.setText("");
                        // salvare fisier
                        tranzactii.add(new Tranzaction("Retragere", amount));
                        SaveTXT savetxt = new SaveTXT();
                        savetxt.salveazaTranzactie(new Tranzaction("Retragere", amount), "tranzactii-" + user + ".txt");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Invalid amount!");
                }
            }
        });

        tranzactions.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    java.nio.file.Path path = java.nio.file.Paths.get("tranzactii-" + user + ".txt");
                    if (!java.nio.file.Files.exists(path)) {
                        JOptionPane.showMessageDialog(null, "Nu există tranzacții salvate încă.");
                        return;
                    }

                    String content = new String(java.nio.file.Files.readAllBytes(path));
                    JTextArea textArea = new JTextArea(content);
                    textArea.setEditable(false);
                    JScrollPane scrollPane = new JScrollPane(textArea);
                    scrollPane.setPreferredSize(new java.awt.Dimension(350, 200));
                    JOptionPane.showMessageDialog(null, scrollPane, "Istoric tranzacții", JOptionPane.INFORMATION_MESSAGE);

                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Eroare la citirea tranzacțiilor!");
                }
            }
        });
        logout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new Login();
            }
        });
    }

    private void atmInitializer(){
        setContentPane(atm);
        setTitle("ATM - Welcome " + user);
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        // Initialize balance label
        balanceLabel.setText("Current Balance: $" + balances.get(user));
    }
}
