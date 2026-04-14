// 21100011064 Aysenur Mazak
package package_odev;

import java.io.*;
import java.util.*;

public class Anasayfa {

    private static ArrayList<Kursiyer> kursiyerler = new ArrayList<>();
    private static ArrayList<Kurs> kurslar = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        dosyadanKursOku("C:\\Users\\aysen\\Desktop\\kurs.txt");
        dosyadanKursiyerOku("C:\\Users\\aysen\\Desktop\\kursiyer.txt");

        int secim;
        do {
            System.out.println("\n--- Sanat Merkezi Otomasyonu ---");
            System.out.println("1 - Kurs Ekle");
            System.out.println("2 - Kurs Listele");
            System.out.println("3 - Kurs Ara");
            System.out.println("4 - Kurs Sil");
            System.out.println("5 - Kursiyer Ekle");
            System.out.println("6 - Kursiyer Ara");
            System.out.println("7 - Kursiyer Sil");
            System.out.println("8 - Kursiyerleri Listele");
            System.out.println("9 - Kursiyerleri Ayrıntılı Listele");
            System.out.println("10 - Kursiyerin Ödeyeceği Tutarı Hesapla");
            System.out.println("11 - Çıkış");
            System.out.print("Seçiminizi yapın: ");
            secim = scanner.nextInt();
            scanner.nextLine(); 

            switch (secim) {
                case 1:
                    kursEkle(scanner);
                    break;
                case 2:
                    kursListele();
                    break;
                case 3:
                    kursAra(scanner);
                    break;
                case 4:
                    kursSil(scanner);
                    break;
                case 5:
                    kursiyerEkle(scanner);
                    break;
                case 6:
                    kursiyerAra(scanner);
                    break;
                case 7:
                    kursiyerSil(scanner);
                    break;
                case 8:
                    kursiyerListele();
                    break;
                case 9:
                    kursiyerAyrintiliListele();
                    break;
                case 10:
                	kursiyerinOdeyecegiTutarHesapla(scanner);
                    break;
                case 11:
                    cikis();
                    break;
                default:
                    System.out.println("Seçiminiz geçersiz.");
            }

        } while (secim != 11);

        scanner.close();
    }



    

    private static void kursEkle(Scanner scanner) {
        System.out.print("Kurs ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); 
        System.out.print("Kurs Adı: ");
        String ad = scanner.nextLine();

        for (Kurs k : kurslar) {
            if (k.getKursId() == id) {
                System.out.println("Bu ID de bir kurs var");
                return;
            }
        }

        kurslar.add(new Kurs(id, ad));
        System.out.println("Kurs başarıyla eklendi.");
    }



    private static void kursListele() {
        if (kurslar.isEmpty()) {
            System.out.println("Kurs yok.");
            return;
        }

        
        System.out.printf("%-10s %-20s\n", "Kurs Id", "Kurs Adı");

      
        for (Kurs k : kurslar) {
            System.out.printf("%-10d %-20s\n", k.getKursId(), k.getKursAd());
        }
    }




    private static void kursAra(Scanner scanner) {
        System.out.print(" Kurs Adı: ");
        String ad = scanner.nextLine();

        for (Kurs k : kurslar) {
            if (k.getKursAd().equalsIgnoreCase(ad)) {
                System.out.println(" Kurs: " + k);
                return;
            }
        }

        System.out.println("Kurs bulunamadı.");
    }


    private static void kursSil(Scanner scanner) {
        System.out.print("Silinecek Kurs ID: ");
        int id = scanner.nextInt();

 
        Kurs silinecekKurs = null;
        for (Kurs k : kurslar) {
            if (k.getKursId() == id) {
                silinecekKurs = k;
                break;
            }
        }

        if (silinecekKurs == null) {
            System.out.println("Böyle bir kurs bulunamadı.");
            return;
        }


        for (Kursiyer kursiyer : kursiyerler) {
            for (Kurs kurs : kursiyer.getAlinanKurslar()) {
                if (kurs.getKursId() == id) {
                    System.out.println("Bu kursu alan kursiyerler mevcut. Silme yapılamaz.");
                    return;
                }
            }
        }

        kurslar.remove(silinecekKurs);
        System.out.println("Kurs başarıyla silindi.");
    }


    private static void kursiyerEkle(Scanner scanner) {
        System.out.print("Kursiyer ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        for (Kursiyer k : kursiyerler) {
            if (k.getKursiyerId() == id) {
                System.out.println("Bu ID'ye sahip bir kursiyer zaten mevcut!");
                return;
            }
        }

        System.out.print("Kursiyer Ad Soyad: ");
        String adSoyad = scanner.nextLine();
        System.out.print("Kursiyer Yaş: ");
        int yas = scanner.nextInt();
        scanner.nextLine();

        ArrayList<Kurs> alinanKurslar = new ArrayList<>();
        System.out.print("Kaç kurs alıyor: ");
        int kursSayisi = scanner.nextInt();
        scanner.nextLine();

        int i = 0; 
        while (i < kursSayisi) {
            System.out.print((i + 1) + ". Kurs ID: ");
            int kursId = scanner.nextInt();
            scanner.nextLine();

            boolean kursBulundu = false;
            for (Kurs k : kurslar) {
                if (k.getKursId() == kursId) {
                    alinanKurslar.add(k);
                    kursBulundu = true;
                    i++; 
                    break;
                }
            }

            if (!kursBulundu) {
                System.out.println("Geçersiz Kurs ID: " + kursId + " Lütfen tekrar deneyin.");
            }
        }

        kursiyerler.add(new Kursiyer(id, adSoyad, yas, alinanKurslar));
        System.out.println("Kursiyer başarıyla eklendi.");
    }



    private static void kursiyerAra(Scanner scanner) {
        System.out.print("Aranacak Kursiyer Ad Soyad: ");
        String adSoyad = scanner.nextLine();

        for (Kursiyer kursiyer : kursiyerler) {
            if (kursiyer.getKursiyerAdSoyad().equalsIgnoreCase(adSoyad)) {
             
                System.out.println("Kursiyer Bulundu:");
                System.out.println("ID: " + kursiyer.getKursiyerId());
                System.out.println("Ad Soyad: " + kursiyer.getKursiyerAdSoyad());
                System.out.println("Yaş: " + kursiyer.getKursiyerYas());
                System.out.println("Alınan Kurslar:");
                for (Kurs kurs : kursiyer.getAlinanKurslar()) {
                    System.out.println(" - " + kurs.getKursAd() + " (ID: " + kurs.getKursId() + ")");
                }
                return;
            }
        }

        System.out.println("Kursiyer bulunamadı.");
    }
    private static void kursiyerSil(Scanner scanner) {
        System.out.print("Silinecek Kursiyer ID: ");
        int id = scanner.nextInt();

     
        for (Kursiyer kursiyer : kursiyerler) {
            if (kursiyer.getKursiyerId() == id) {
                kursiyerler.remove(kursiyer);
                System.out.println("Kursiyer başarıyla silindi.");
                return; 
            }
        }

        System.out.println("Kursiyer bulunamadı.");
    }

    private static void kursiyerListele() {
        if (kursiyerler.isEmpty()) {
            System.out.println("Kursiyer yok");
            return;
        }

        System.out.println("Tüm Kursiyerler");
        for (Kursiyer kursiyer : kursiyerler) {
            System.out.println(
                kursiyer.getKursiyerId() + " " + 
                kursiyer.getKursiyerAdSoyad() + " " + 
                kursiyer.getKursiyerYas()
            );
        }
    }
    private static void kursiyerAyrintiliListele() {
        if (kursiyerler.isEmpty()) {
            System.out.println("Henüz eklenmiş bir kursiyer yok.");
            return;
        }

        System.out.println("Tüm Kursiyerler ve Aldıkları Kurslar");
        for (Kursiyer kursiyer : kursiyerler) {

            System.out.println(
                kursiyer.getKursiyerId() + " " + 
                kursiyer.getKursiyerAdSoyad() + " " + 
                kursiyer.getKursiyerYas()
            );


            if (kursiyer.getAlinanKurslar().isEmpty()) {
                System.out.println("  Bu kursiyerin aldığı herhangi bir kurs yok.");
            } else {
                for (Kurs kurs : kursiyer.getAlinanKurslar()) {
                    System.out.println(" " + kurs.getKursId() + " " + kurs.getKursAd());
                }
            }
        }
    }
    private static void kursiyerinOdeyecegiTutarHesapla(Scanner scanner) {
        System.out.print("Kursiyer ID: ");
        int kursiyerId = scanner.nextInt();

        for (Kursiyer kursiyer : kursiyerler) {
            if (kursiyer.getKursiyerId() == kursiyerId) {
                System.out.println("Kursiyer: " + kursiyer.getKursiyerAdSoyad());


                double toplamTutar = kursiyer.BorcHesapla(); 

                System.out.printf("Toplam Ödenecek Tutar: %.2f TL\n", toplamTutar);
                return;
            }
        }

        System.out.println("Kursiyer bulunamadı.");
    }






    private static void dosyadanKursOku(String dosyaAdi) {
        try (BufferedReader br = new BufferedReader(new FileReader(dosyaAdi))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("%");
                int id = Integer.parseInt(parts[0]);
                String ad = parts[1];
                kurslar.add(new Kurs(id, ad));
            }
        } catch (IOException e) {
            System.out.println("Kurs bilgileri okunurken hata oluştu.");
        }
    }

    private static void dosyadanKursiyerOku(String dosyaAdi) {
        try (BufferedReader br = new BufferedReader(new FileReader(dosyaAdi))) {
            String line;
            Kursiyer kursiyer = null;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split("%");
                char type = line.charAt(0);        

                if (type == '*') { 
                    if (kursiyer != null) kursiyerler.add(kursiyer);
                    kursiyer = new Kursiyer(
                        Integer.parseInt(parts[0].substring(1)),
                        parts[1],                                
                        Integer.parseInt(parts[2]),              
                        new ArrayList<>()
                    );
                } else if (type == '+' && kursiyer != null) {
                    kursiyer.getAlinanKurslar().add(new Kurs(
                        Integer.parseInt(parts[0].substring(1)), 
                        parts[1]                                 
                    ));
                }
            }
            if (kursiyer != null) kursiyerler.add(kursiyer); 
        } catch (IOException e) {
            System.out.println(" Kursiyer bilgileri okunurken hata oluştu: " + e.getMessage());
        }
    }



    private static void cikis() {
        try (PrintWriter kursWriter = new PrintWriter(new FileWriter("C:\\Users\\aysen\\Desktop\\kurs.txt", false))) {
            for (Kurs kurs : kurslar) {
                kursWriter.println(kurs.getKursId() + "%" + kurs.getKursAd());
            }
        } catch (IOException e) {
            System.out.println(" Kurs dosyası yazılamadı.");
        }

        try (PrintWriter kursiyerWriter = new PrintWriter(new FileWriter("C:\\Users\\aysen\\Desktop\\kursiyer.txt", false))) {
            for (Kursiyer kursiyer : kursiyerler) {
                kursiyerWriter.println("*" + kursiyer.getKursiyerId() + "%" + kursiyer.getKursiyerAdSoyad() + "%" + kursiyer.getKursiyerYas());

                for (Kurs kurs : kursiyer.getAlinanKurslar()) {
                    kursiyerWriter.println("+" + kurs.getKursId() + "%" + kurs.getKursAd());
                }
            }
        } catch (IOException e) {
            System.out.println(" Kursiyer dosyası yazılırken bir hata oluştu.");
        }

        System.out.println(" Programdan çıkılıyor...");
    }


}

