import model.Bolum;
import model.Hasta;
import model.Randevu;
import model.RandevuDurumu;
import yapi.Kuyruk;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Poliklinik {
    private Set<Hasta> kayitliHastalar = new HashSet<>();
    private List<Randevu> randevular = new ArrayList<>();
    private Map<Bolum, Kuyruk<Randevu>> bekleyenler = new HashMap<>();

    public boolean hastaKaydet(Hasta hasta) {
        if (kayitliHastalar.contains(hasta)) {
            return false;
        }
        kayitliHastalar.add(hasta);
        return true;
    }

    public Randevu randevuOlustur(Hasta hasta, Bolum bolum, String saat) {
        if (!kayitliHastalar.contains(hasta)) {
            throw new IllegalArgumentException("Hasta kayitli degil, randevu olusturulamaz: " + hasta.getAdSoyad());
        }
        Randevu yeniRandevu = new Randevu(hasta, bolum, saat);
        randevular.add(yeniRandevu);

        if (!bekleyenler.containsKey(bolum)) {
            bekleyenler.put(bolum, new Kuyruk<>());
        }
        bekleyenler.get(bolum).ekle(yeniRandevu);
        return yeniRandevu;
    }

    public Randevu siradakiniCagir(Bolum bolum) {
        if (!bekleyenler.containsKey(bolum) || bekleyenler.get(bolum).bosMu()) {
            System.out.println(bolum + " bölümünde bekleyen hasta yok");
            return null;
        }
        Randevu siradaki = bekleyenler.get(bolum).siradakiniAl();
        siradaki.durumGuncelle(RandevuDurumu.MUAYENEDE);
        System.out.println(bolum + " bölümüne çağrılan hasta: " + siradaki.getHasta().getAdSoyad());
        return siradaki;
    }

    public Map<Bolum, Integer> bolumBazindaBekleyenSayisi() {
        Map<Bolum, Integer> sayilar = new HashMap<>();
        for (Bolum bolum : Bolum.values()) {
            if (bekleyenler.containsKey(bolum)) {
                sayilar.put(bolum, bekleyenler.get(bolum).boyut());
            } else {
                sayilar.put(bolum, 0);
            }
        }
        return sayilar;
    }

    public Bolum enKalabalikBolum() {
        Map<Bolum, Integer> sayilar = bolumBazindaBekleyenSayisi();
        Bolum enKalabalik = null;
        int enYuksekSayi = 0;

        for (Bolum bolum : Bolum.values()) {
            int mevcutSayi = sayilar.get(bolum);
            if (mevcutSayi > enYuksekSayi) {
                enYuksekSayi = mevcutSayi;
                enKalabalik = bolum;
            }
        }
        return enKalabalik;
    }

    public int tahminiBeklemeDakikasi(Bolum bolum) {
        if (!bekleyenler.containsKey(bolum)) {
            return 0;
        }
        return bekleyenler.get(bolum).boyut() * bolum.getMuayeneDakikasi();
    }

    public void randevulariSiraliYazdir(Comparator<Randevu> karsilastirici) {
        List<Randevu> kopya = new ArrayList<>(randevular);
        kopya.sort(karsilastirici);
        for (int i = 0; i < kopya.size(); i++) {
            System.out.println((i + 1) + ". " + kopya.get(i));
        }
    }

    public Set<Hasta> getKayitliHastalar() {
        return kayitliHastalar;
    }

    public List<Randevu> getRandevular() {
        return randevular;
    }
}