import model.Bolum;
import model.Hasta;
import model.Randevu;
import model.RandevuDurumu;
import siralama.BolumVeSaateGoreKarsilastirici;
import siralama.SaateGoreKarsilastirici;
import yapi.Yardimci;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // 1. Adim: Kimlik bilgisi
        System.out.println("BPR217 Ödev 4 | Şevval Tutal | 250053440");
        System.out.println("--------------------------------------------------");

        // 2. Adim: Bolumler ve muayene sureleri
        System.out.println("Poliklinik Bölümleri:");
        for (Bolum bolum : Bolum.values()) {
            System.out.println("- " + bolum.getGorunenAd() + " (" + bolum.getMuayeneDakikasi() + " dk)");
        }
        System.out.println("--------------------------------------------------");

        Poliklinik poliklinik = new Poliklinik();

        // 3. Adim: En az 6 hasta kaydi ve ayni numarali hasta denemesi
        Hasta hasta1 = new Hasta(100101, "Ahmet Yılmaz", 1985);
        Hasta hasta2 = new Hasta(100102, "Ayşe Demir", 1992);
        Hasta hasta3 = new Hasta(100103, "Mehmet Kaya", 1978);
        Hasta hasta4 = new Hasta(100104, "Fatma Çelik", 2001);
        Hasta hasta5 = new Hasta(100105, "Caner Şahin", 1995);
        Hasta hasta6 = new Hasta(100106, "Zeynep Arslan", 1989);

        poliklinik.hastaKaydet(hasta1);
        poliklinik.hastaKaydet(hasta2);
        poliklinik.hastaKaydet(hasta3);
        poliklinik.hastaKaydet(hasta4);
        poliklinik.hastaKaydet(hasta5);
        poliklinik.hastaKaydet(hasta6);

        Hasta ayniNumaraliHasta = new Hasta(100101, "Farklı İsim", 1990);
        boolean tekrarKayitSonucu = poliklinik.hastaKaydet(ayniNumaraliHasta);
        System.out.println("Aynı hasta no ile kayıt sonucu: " + tekrarKayitSonucu);
        System.out.println("Kayıtlı hasta kümesinin boyutu: " + poliklinik.getKayitliHastalar().size());
        System.out.println("--------------------------------------------------");

        // 4. Adim: En az 3 farkli bolumde toplam en az 10 randevu + kayitsiz hasta denemesi
        poliklinik.randevuOlustur(hasta1, Bolum.DAHILIYE, "09:30");
        poliklinik.randevuOlustur(hasta2, Bolum.DAHILIYE, "09:00");
        poliklinik.randevuOlustur(hasta3, Bolum.DAHILIYE, "10:15");
        poliklinik.randevuOlustur(hasta4, Bolum.DAHILIYE, "11:00");

        poliklinik.randevuOlustur(hasta5, Bolum.GOZ, "09:45");
        poliklinik.randevuOlustur(hasta6, Bolum.GOZ, "08:30");
        poliklinik.randevuOlustur(hasta1, Bolum.GOZ, "10:30");

        poliklinik.randevuOlustur(hasta2, Bolum.ORTOPEDI, "14:00");
        poliklinik.randevuOlustur(hasta3, Bolum.ORTOPEDI, "13:15");
        poliklinik.randevuOlustur(hasta4, Bolum.KBB, "11:30");

        System.out.println("Toplam 10 randevu oluşturuldu.");

        Hasta kayitsizHasta = new Hasta(999888, "Kayıtsız Kişi", 2000);
        try {
            poliklinik.randevuOlustur(kayitsizHasta, Bolum.KBB, "15:00");
        } catch (IllegalArgumentException e) {
            System.out.println("Yakalanan Hata (Kayıtsız Hasta): " + e.getMessage());
        }
        System.out.println("--------------------------------------------------");

        // 5. Adim: Bolum basina bekleyen sayisi, en kalabalik bolum ve bekleme suresi
        System.out.println("Bölüm Bazında Durum:");
        Map<Bolum, Integer> bekleyenSayilari = poliklinik.bolumBazindaBekleyenSayisi();
        for (Bolum bolum : Bolum.values()) {
            int sayi = bekleyenSayilari.get(bolum);
            int sure = poliklinik.tahminiBeklemeDakikasi(bolum);
            System.out.println("- " + bolum + ": " + sayi + " kişi bekliyor (Tahmini süre: " + sure + " dk)");
        }
        System.out.println("En kalabalık bölüm: " + poliklinik.enKalabalikBolum());
        System.out.println("--------------------------------------------------");

        // 6. Adim: Iki bolumden hasta cagirma, durum guncelleme ve kapanmis randevu hatasi
        Randevu cagirilan1 = poliklinik.siradakiniCagir(Bolum.DAHILIYE);
        Randevu cagirilan2 = poliklinik.siradakiniCagir(Bolum.GOZ);

        if (cagirilan1 != null) {
            cagirilan1.durumGuncelle(RandevuDurumu.TAMAMLANDI);
        }
        if (cagirilan2 != null) {
            cagirilan2.durumGuncelle(RandevuDurumu.GELMEDI);
        }

        try {
            if (cagirilan1 != null) {
                cagirilan1.durumGuncelle(RandevuDurumu.BEKLIYOR);
            }
        } catch (IllegalStateException e) {
            System.out.println("Yakalanan Hata (Kapanmış Randevu): " + e.getMessage());
        }

        System.out.println("\nÇağrılardan Sonra Bölüm Bazında Durum:");
        Map<Bolum, Integer> guncelSayilar = poliklinik.bolumBazindaBekleyenSayisi();
        for (Bolum bolum : Bolum.values()) {
            int sayi = guncelSayilar.get(bolum);
            int sure = poliklinik.tahminiBeklemeDakikasi(bolum);
            System.out.println("- " + bolum + ": " + sayi + " kişi bekliyor (Tahmini süre: " + sure + " dk)");
        }
        System.out.println("En kalabalık bölüm: " + poliklinik.enKalabalikBolum());
        System.out.println("--------------------------------------------------");

        // 7. Adim: Randevulari iki karsilastirici ile ayri ayri sirali yazdirma
        System.out.println("Saate Göre Sıralı Randevular:");
        poliklinik.randevulariSiraliYazdir(new SaateGoreKarsilastirici());

        System.out.println("\nBölüm ve Saate Göre Sıralı Randevular:");
        poliklinik.randevulariSiraliYazdir(new BolumVeSaateGoreKarsilastirici());
        System.out.println("--------------------------------------------------");

        // 8. Adim: Yardimci.listeyiYazdir metodunu List<Hasta> ve List<Randevu> ile cagirma
        List<Hasta> hastaListesi = new ArrayList<>(poliklinik.getKayitliHastalar());
        Yardimci.listeyiYazdir("Kayıtlı Hastalar Listesi", hastaListesi);

        System.out.println();
        Yardimci.listeyiYazdir("Tüm Randevular (Oluşturulma Sırası)", poliklinik.getRandevular());
    }
}