// 21100011064 Aysenur Mazak
package package_odev;

import java.util.ArrayList;

public class Kursiyer implements Hesaplama {
    private int kursiyerId;
    private String kursiyerAdSoyad;
    private int kursiyerYas;
    public ArrayList<Kurs> alinanKurslar;

 
    public Kursiyer(int kursiyerId, String kursiyerAdSoyad, int kursiyerYas, ArrayList<Kurs> alinanKurslar) {
        this.kursiyerId = kursiyerId;
        this.kursiyerAdSoyad = kursiyerAdSoyad;
        this.kursiyerYas = kursiyerYas;
        this.alinanKurslar = alinanKurslar;
    }


    public int getKursiyerId() {
        return kursiyerId;
    }

    public void setKursiyerId(int kursiyerId) {
        this.kursiyerId = kursiyerId;
    }

    public String getKursiyerAdSoyad() {
        return kursiyerAdSoyad;
    }

    public void setKursiyerAdSoyad(String kursiyerAdSoyad) {
        this.kursiyerAdSoyad = kursiyerAdSoyad;
    }

    public int getKursiyerYas() {
        return kursiyerYas;
    }

    public void setKursiyerYas(int kursiyerYas) {
        this.kursiyerYas = kursiyerYas;
    }

    public ArrayList<Kurs> getAlinanKurslar() {
        return alinanKurslar;
    }

    public void setAlinanKurslar(ArrayList<Kurs> alinanKurslar) {
        this.alinanKurslar = alinanKurslar;
    }


    @Override
    public String toString() {
        String bilgiler = "Kursiyer ID: " + kursiyerId + "\n";
        bilgiler += "Ad Soyad: " + kursiyerAdSoyad + "\n";
        bilgiler += "Yaş: " + kursiyerYas + "\n";
        bilgiler += "Alınan Kurslar: \n";
        
        for (Kurs kurs : alinanKurslar) {
        	bilgiler += "  " + kurs.toString() + "\n"; 
        }

        return bilgiler;
    }

    @Override
    public double BorcHesapla() {
        double toplamBorc = 0.0;
        int kursSayisi = alinanKurslar.size();

        if (kursSayisi == 1) {
            toplamBorc = 500 * 4; 
        } else if (kursSayisi == 2) {
            toplamBorc = (500 * 4) + ((500 * 4) * 0.8);
        } else if (kursSayisi == 3) {
            toplamBorc = (500 * 4) + (500 * 4) + ((500 * 4) * 0.75);
        } else if (kursSayisi > 3) {
            toplamBorc = kursSayisi * (500 * 4 * 0.9); 
        }

        return toplamBorc;
    }
}
