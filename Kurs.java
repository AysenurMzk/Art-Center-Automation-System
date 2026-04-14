// 21100011064 Aysenur Mazak
package package_odev;

public class Kurs {
    private int kursId;
    private String kursAd;


    public Kurs(int kursId, String kursAd) {
        this.kursId = kursId;
        this.kursAd = kursAd;
    }


    public int getKursId() {
        return kursId;
    }

    public void setKursId(int kursId) {
        this.kursId = kursId;
    }

    public String getKursAd() {
        return kursAd;
    }

    public void setKursAd(String kursAd) {
        this.kursAd = kursAd;
    }

    @Override
    public String toString() {
        return "Kurs ID: " + kursId + ", Kurs Adı: " + kursAd;
    }
}
