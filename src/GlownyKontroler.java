import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.Console;

public class GlownyKontroler {

    private UzytkownikModel model;
    private GlownyView view;
    public GlownyKontroler(GlownyView view, UzytkownikModel model) {
        this.view = view;
        this.model = model;
        this.view.getPrzyciskZaloguj().addActionListener(this::obslugaLogowania);
    }

    private void obslugaLogowania(ActionEvent e) {
        String login = view.getLogin();
        String haslo = view.getHaslo();

        view.getPrzyciskZaloguj().setEnabled(false);
        view.ustawStatus("Trwa weryfikacja danych...", Color.ORANGE);
        System.out.println("Kontroler: Przycisk Zaloguj wyłączony, uruchamiam zadanie...");

        new WalidacjaSwingWorker(login, haslo).execute();
    }
    private class WalidacjaSwingWorker extends SwingWorker<Boolean, Void> {

        private final String login;
        private final String haslo;

        public WalidacjaSwingWorker(String login, String haslo) {
            this.login = login;
            this.haslo = haslo;
        }
        @Override
        protected Boolean doInBackground() throws Exception {
            return model.walidujLogowanie(login, haslo);
        }

        @Override
        protected void done() {
            view.getPrzyciskZaloguj().setEnabled(true);

            try {
                Boolean czyZalogowano = get();

                if (czyZalogowano) {
                    view.ustawStatus("Logowanie pomyslne!", Color.GREEN.darker());
                } else {
                    view.ustawStatus("Błędny login lub haslo", Color.RED);
                }

            } catch (Exception ex) {
                view.ustawStatus("Błąd w trakcie logowania: " + ex.getMessage(), Color.MAGENTA);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GlownyView widok = new GlownyView();
            UzytkownikModel mod = new UzytkownikModel();
            new GlownyKontroler(widok, mod);
        });
    }
}