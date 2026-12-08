import Biuro.Dokument;
import Biuro.Pracownik;
import Zarzadzanie.Archiwum;
import Zarzadzanie.Kadry;

public class Main {

    public static void main(String[] args) {
        Pracownik p1 = new Pracownik("Jan", "Kowalski", "Ksiegowy");
        Pracownik p2 = new Pracownik("Anna", "Nowak", "Asystentka");

        Kadry.dodajPracownika(p1);
        Kadry.dodajPracownika(p2);

        Dokument d1 = new Dokument("Faktura 1", "Tresc faktury", p1, "2026-12-08");
        Dokument d2 = new Dokument("Notatka", "Tresc notatki", p2, "2026-12-08");

        Archiwum.dodajDokument(d1);
        Archiwum.dodajDokument(d2);

        Archiwum.usunDokument(d1);
    }
}
