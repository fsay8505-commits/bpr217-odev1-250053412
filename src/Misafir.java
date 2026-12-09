public class Misafir {
    private String Ad;
    private String Soyad;
    private String Telefon;

    public Misafir(String Ad, String Soyad, String Telefon) {
        if (Ad == null || Ad.isBlank()) {
            throw new IllegalArgumentException("Adını gir kimsin necisin belli değil");
        }
        if (Soyad == null || Soyad.isBlank()) {
            throw new IllegalArgumentException("Soyadını yaz bakayım bide");
        }
        telefonKontrol(Telefon);
        this.Ad = Ad;
        this.Soyad = Soyad;
        this.Telefon = Telefon;
    }

    private void telefonKontrol(String Telefon) {
        if (Telefon == null || (Telefon.length() != 10 && Telefon.length() != 11)) {
            throw new IllegalArgumentException("Telefon numaran 10 yada 11 olacak adamım doğru gir şunu ");
        }
        for (int i = 0; i < Telefon.length(); i++) {
            char kr = Telefon.charAt(i);
            if (kr <'0'|| kr >'9') {
                throw new IllegalArgumentException("Telefon numaranda harf olmaz sayı gircen");
            }
        }
    }
    public String getAd() {
        return Ad;
    }
    public String getSoyad() {
        return Soyad;
    }
    public String getTelefon() {
        return Telefon;
    }
    public void setTelefon(String Telefon) {
        telefonKontrol(Telefon);
        this.Telefon = Telefon;
    }
    public String tamAd() {
        return Ad +""+ Soyad;
    }
}
