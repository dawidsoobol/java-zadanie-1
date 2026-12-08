import Biuro.Dokument;
import Biuro.Pracownik;
import Zarzadzanie.Archiwum;
import Zarzadzanie.Kadry;

public class Start {

    public static void main(String[] args) {
        Pracownik p1 = new Pracownik("Jan", "Kowalski", "Ksiegowy");
        Pracownik p2 = new Pracownik("Anna", "Nowak", "Asystentka");
        Pracownik p3 = new Pracownik("Piotr", "Zielinski", "Stazysta");

        Kadry.dodajPracownika(p1);
        Kadry.dodajPracownika(p2);
        Kadry.dodajPracownika(p3);

        p1.dodajDokumentDoArchiwum("Faktura 1/2026", "Rozliczenie uslugi", "2026-12-08");
        p2.dodajDokumentDoArchiwum("Notatka sluzbowa", "Podsumowanie spotkania", "2026-12-08");

        Kadry.wyswietlPracownikow();
        Archiwum.wyswietlDokumenty();
        Kadry.wyswietlBezDokumentow();

        Dokument pierwszy = Archiwum.getDokumenty()[0];
        Archiwum.usunDokument(pierwszy);

        System.out.println("Po usunieciu pierwszego dokumentu:");
        Archiwum.wyswietlDokumenty();
    }
}
