import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Locale;

public class WielkieLitery {
    public static void main(String[] args) {
        JFrame ramka = new JFrame("WielkieLitery");
        ramka.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        JTextField poleTekstowe = new JTextField(20);
        JLabel wynik = new JLabel("Tu pojawi się wynik");
        JButton konwertuj = new JButton("Konwertuj");

        panel.add(poleTekstowe);
        panel.add(wynik);
        panel.add(konwertuj);
        ramka.add(panel);
        ramka.pack();
        ramka.setLocationRelativeTo(null);
        ramka.setVisible(true);

        konwertuj.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String tekst = poleTekstowe.getText();
                tekst = tekst.toUpperCase(Locale.ROOT);
                wynik.setText(tekst);
            }
        });
    }
}