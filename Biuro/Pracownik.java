package Biuro;

import Zarzadzanie.Archiwum;

public class Pracownik {

    private String imie;
    private String nazwisko;
    private String stanowisko;

    public Pracownik() {
    }

    public Pracownik(String imie, String nazwisko, String stanowisko) {
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.stanowisko = stanowisko;
    }

    public String getImie() {
        return imie;
    }

    public void setImie(String imie) {
        this.imie = imie;
    }

    public String getNazwisko() {
        return nazwisko;
    }

    public void setNazwisko(String nazwisko) {
        this.nazwisko = nazwisko;
    }

    public String getStanowisko() {
        return stanowisko;
    }

    public void setStanowisko(String stanowisko) {
        this.stanowisko = stanowisko;
    }

    public void dodajDokumentDoArchiwum(String nazwa, String tresc, String dataUtworzenia) {
        Dokument nowyDokument = new Dokument(nazwa, tresc, this, dataUtworzenia);
        Archiwum.dodajDokument(nowyDokument);
    }

    public void wyswietlDane() {
        System.out.println("Pracownik: " + imie + " " + nazwisko + ", stanowisko: " + stanowisko);
    }
}
