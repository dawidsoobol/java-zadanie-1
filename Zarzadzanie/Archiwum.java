package Zarzadzanie;

import Biuro.Dokument;

public class Archiwum {

    public static final int MAX_DOKUMENTOW = 50;

    private static Dokument[] dokumenty;
    private static int liczbaDokumentow;

    static {
        dokumenty = new Dokument[MAX_DOKUMENTOW];
        liczbaDokumentow = 0;
    }

    public static Dokument[] getDokumenty() {
        return dokumenty;
    }

    public static void setDokumenty(Dokument[] dokumenty) {
        Archiwum.dokumenty = dokumenty;
    }

    public static int getLiczbaDokumentow() {
        return liczbaDokumentow;
    }

    public static void setLiczbaDokumentow(int liczbaDokumentow) {
        Archiwum.liczbaDokumentow = liczbaDokumentow;
    }

    public static void dodajDokument(Dokument dokument) {
        if (dokument != null && liczbaDokumentow < MAX_DOKUMENTOW) {
            dokumenty[liczbaDokumentow] = dokument;
            liczbaDokumentow++;
        }
    }

    public static void usunDokument(Dokument dokumentDoUsuniecia) {
        if (dokumentDoUsuniecia == null) {
            return;
        }

        for (int i = 0; i < liczbaDokumentow; i++) {
            if (dokumenty[i] == dokumentDoUsuniecia || (dokumenty[i] != null && dokumenty[i].equals(dokumentDoUsuniecia))) {
                for (int j = i; j < liczbaDokumentow - 1; j++) {
                    dokumenty[j] = dokumenty[j + 1];
                }
                dokumenty[liczbaDokumentow - 1] = null;
                liczbaDokumentow--;
                break;
            }
        }
    }

    public static void wyswietlDokumenty() {
        System.out.println("--- Dokumenty w archiwum ---");
        for (int i = 0; i < liczbaDokumentow; i++) {
            dokumenty[i].wyswietlDane();
        }
    }
}
