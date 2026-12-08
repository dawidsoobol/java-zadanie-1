package Zarzadzanie;

import Biuro.Dokument;
import Biuro.Pracownik;

public class Kadry {

    public static final int MAX_PRACOWNIKOW = 20;

    private static Pracownik[] pracownicy;
    private static int liczbaPracownikow;

    static {
        pracownicy = new Pracownik[MAX_PRACOWNIKOW];
        liczbaPracownikow = 0;
    }

    public static Pracownik[] getPracownicy() {
        return pracownicy;
    }

    public static void setPracownicy(Pracownik[] pracownicy) {
        Kadry.pracownicy = pracownicy;
    }

    public static int getLiczbaPracownikow() {
        return liczbaPracownikow;
    }

    public static void setLiczbaPracownikow(int liczbaPracownikow) {
        Kadry.liczbaPracownikow = liczbaPracownikow;
    }

    public static void dodajPracownika(Pracownik pracownik) {
        if (pracownik != null && liczbaPracownikow < MAX_PRACOWNIKOW) {
            pracownicy[liczbaPracownikow] = pracownik;
            liczbaPracownikow++;
        }
    }

    public static void wyswietlPracownikow() {
        System.out.println("--- Lista pracownikow ---");
        for (int i = 0; i < liczbaPracownikow; i++) {
            pracownicy[i].wyswietlDane();
        }
    }

    public static void wyswietlBezDokumentow() {
        System.out.println("--- Pracownicy bez zadnych dokumentow ---");
        Dokument[] dokumenty = Archiwum.getDokumenty();
        int liczbaDokumentow = Archiwum.getLiczbaDokumentow();

        for (int i = 0; i < liczbaPracownikow; i++) {
            Pracownik p = pracownicy[i];
            boolean maDokument = false;

            for (int j = 0; j < liczbaDokumentow; j++) {
                if (dokumenty[j] != null && dokumenty[j].getAutor() == p) {
                    maDokument = true;
                    break;
                }
            }

            if (!maDokument) {
                p.wyswietlDane();
            }
        }
    }
}
