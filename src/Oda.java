public class Oda {
    private int odaNo;
    private double gecelikFiyat;
    private boolean musait;

    public Oda(int odaNo, double gecelikFiyat) {
        if (odaNo <= 0) {
            throw new IllegalArgumentException("Oda numarasi 0danbüyük olmalidir");
        }
        if (gecelikFiyat <= 0) {
            throw new IllegalArgumentException("Gecelik fiyat 0 danbüyük olmalidir");
        }
        this.odaNo = odaNo;
        this.gecelikFiyat = gecelikFiyat;
        this.musait = true;
    }

    public int getOdaNo() {
        return odaNo;
    }

    public double getGecelikFiyat() {
        return gecelikFiyat;
    }

    public boolean isMusait() {
        return musait;
    }

    public void setGecelikFiyat(double gecelikFiyat) {
        if (gecelikFiyat <= 0) {
            throw new IllegalArgumentException("Gecelik fiyat 0danbüyük olmalidir");
        }
        this.gecelikFiyat = gecelikFiyat;
    }

    public void setMusait(boolean musait) {
        this.musait = musait;
    }
}
