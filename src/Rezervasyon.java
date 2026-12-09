public class Rezervasyon {
    private Misafir misafir;
    private Oda oda;
    private int geceSayisi;

    public Rezervasyon(Misafir misafir, Oda oda, int geceSayisi) {
        if (misafir == null) {
            throw new IllegalArgumentException("Misafir boş olmaz");
        }
        if (oda == null) {
            throw new IllegalArgumentException("Oda boş olmaz");
        }
        if (!oda.isMusait()) {
            throw new IllegalArgumentException("Oda müsait degil");
        }
        if (geceSayisi <= 0) {
            throw new IllegalArgumentException("Gece sayisi pozitif olacak:)");
        }
        this.misafir = misafir;
        this.oda = oda;
        this.geceSayisi = geceSayisi;
        this.oda.setMusait(false);
    }

    public Misafir getMisafir() {
        return misafir;
    }

    public Oda getOda() {
        return oda;
    }

    public int getGeceSayisi() {
        return geceSayisi;
    }

    public double toplamTutar() {
        return oda.getGecelikFiyat() * geceSayisi;
    }

    public void iptalEt() {
        oda.setMusait(true);
    }
}
