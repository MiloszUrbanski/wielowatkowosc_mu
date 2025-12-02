public class UzytkownikModel {


    public boolean walidujLogowanie(String login, String haslo) {
        System.out.println("Weryfikowanie danych");
        try {
            Thread.sleep(2500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
        boolean poprawnyLogin = "admin".equals(login);
        boolean poprawneHaslo = "haslo123".equals(haslo);
        System.out.println("Model: Zakończono weryfikację. Wynik: " + (poprawnyLogin && poprawneHaslo));
        return poprawnyLogin && poprawneHaslo;
    }
}