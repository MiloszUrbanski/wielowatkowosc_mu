import javax.swing.*;
import java.awt.*;

public class GlownyView extends JFrame {
    private JTextField poleLogin;
    private JPasswordField poleHaslo;
    private JButton przyciskZaloguj;
    private JLabel etykietaStatus;

    public GlownyView() {
        super("Asynchroniczne Logowanie MVC");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setSize(350, 250);
        JPanel panelFormularza = new JPanel(new GridLayout(2, 2, 5, 5));
        panelFormularza.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        poleLogin = new JTextField(15);
        poleHaslo = new JPasswordField(15);

        panelFormularza.add(new JLabel("Login:"));
        panelFormularza.add(poleLogin);
        panelFormularza.add(new JLabel("Hasło:"));
        panelFormularza.add(poleHaslo);

        JPanel panelDolny = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
        przyciskZaloguj = new JButton("Zaloguj");
        etykietaStatus = new JLabel("Wprowadź dane.", SwingConstants.CENTER);
        etykietaStatus.setForeground(Color.BLUE);
        etykietaStatus.setPreferredSize(new Dimension(300, 20));

        panelDolny.add(przyciskZaloguj);
        panelDolny.add(etykietaStatus);




        add(panelFormularza, BorderLayout.NORTH);
        add(panelDolny, BorderLayout.CENTER);

        setLocationRelativeTo(null);
        setVisible(true);
    }
    public String getLogin() {
        return poleLogin.getText();
    }
    public String getHaslo() {
        return new String(poleHaslo.getPassword());
    }



    public void ustawStatus(String komunikat, Color kolor) {
        etykietaStatus.setText(komunikat);
        etykietaStatus.setForeground(kolor);
    }

    public JButton getPrzyciskZaloguj() {
        return przyciskZaloguj;
    }
}