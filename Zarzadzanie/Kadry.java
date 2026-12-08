package Zarzadzanie;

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
}
