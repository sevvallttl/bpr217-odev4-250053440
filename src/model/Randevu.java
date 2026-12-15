package model;

public class Randevu {
    private Hasta hasta;
    private Bolum bolum;
    private String saat;
    private RandevuDurumu durum;

    public Randevu(Hasta hasta, Bolum bolum, String saat) {
        if (hasta == null || bolum == null) {
            throw new IllegalArgumentException("Hasta ve bolum bos olamaz.");
        }
        if (!saatGecerliMi(saat)) {
            throw new IllegalArgumentException("Saat 09:30 biciminde ve 5 karakter olmalidir.");
        }
        this.hasta = hasta;
        this.bolum = bolum;
        this.saat = saat;
        this.durum = RandevuDurumu.BEKLIYOR;
    }

    private boolean saatGecerliMi(String saat) {
        if (saat == null || saat.length() != 5 || saat.charAt(2) != ':') {
            return false;
        }
        char s1 = saat.charAt(0);
        char s2 = saat.charAt(1);
        char d1 = saat.charAt(3);
        char d2 = saat.charAt(4);

        if (!Character.isDigit(s1) || !Character.isDigit(s2) || !Character.isDigit(d1) || !Character.isDigit(d2)) {
            return false;
        }
        int sa = (s1 - '0') * 10 + (s2 - '0');
        int dk = (d1 - '0') * 10 + (d2 - '0');
        return sa >= 0 && sa <= 23 && dk >= 0 && dk <= 59;
    }

    public Hasta getHasta() {
        return hasta;
    }

    public Bolum getBolum() {
        return bolum;
    }

    public String getSaat() {
        return saat;
    }

    public RandevuDurumu getDurum() {
        return durum;
    }

    public void durumGuncelle(RandevuDurumu yeniDurum) {
        if (this.durum.kapandiMi()) {
            throw new IllegalStateException("Kapanmis bir randevunun durumu degistirilemez.");
        }
        this.durum = yeniDurum;
    }

    @Override
    public String toString() {
        return "[" + saat + "] " + bolum + " - " + hasta.getAdSoyad() + " (" + durum + ")";
    }
}