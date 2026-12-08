package Biuro;

public class Dokument {

    private String nazwa;
    private String tresc;
    private Pracownik autor;
    private String dataUtworzenia;

    public Dokument() {
    }

    public Dokument(String nazwa, String tresc, Pracownik autor, String dataUtworzenia) {
        this.nazwa = nazwa;
        this.tresc = tresc;
        this.autor = autor;
        this.dataUtworzenia = dataUtworzenia;
    }

    public String getNazwa() {
        return nazwa;
    }

    public void setNazwa(String nazwa) {
        this.nazwa = nazwa;
    }

    public String getTresc() {
        return tresc;
    }

    public void setTresc(String tresc) {
        this.tresc = tresc;
    }

    public Pracownik getAutor() {
        return autor;
    }

    public void setAutor(Pracownik autor) {
        this.autor = autor;
    }

    public String getDataUtworzenia() {
        return dataUtworzenia;
    }

    public void setDataUtworzenia(String dataUtworzenia) {
        this.dataUtworzenia = dataUtworzenia;
    }

    public void wyswietlDane() {
        String autorInfo = (autor != null) ? (autor.getImie() + " " + autor.getNazwisko()) : "brak";
        System.out.println("Dokument: " + nazwa + " | autor: " + autorInfo + " | data: " + dataUtworzenia + " | tresc: " + tresc);
    }
}
