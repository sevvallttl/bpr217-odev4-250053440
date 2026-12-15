package model;

import java.util.Objects;

public class Hasta {
    private int hastaNo;
    private String adSoyad;
    private int dogumYili;

    public Hasta(int hastaNo, String adSoyad, int dogumYili) {
        if (hastaNo < 100000 || hastaNo > 999999) {
            throw new IllegalArgumentException("Hasta numarasi 6 haneli olmalidir (100000-999999).");
        }
        if (adSoyad == null || adSoyad.trim().isEmpty()) {
            throw new IllegalArgumentException("Ad soyad bos olamaz.");
        }
        if (dogumYili < 1900 || dogumYili > 2026) {
            throw new IllegalArgumentException("Dogum yili 1900 ile 2026 arasinda olmalidir.");
        }
        this.hastaNo = hastaNo;
        this.adSoyad = adSoyad;
        this.dogumYili = dogumYili;
    }

    public int getHastaNo() {
        return hastaNo;
    }

    public String getAdSoyad() {
        return adSoyad;
    }

    public int getDogumYili() {
        return dogumYili;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Hasta hasta = (Hasta) o;
        return hastaNo == hasta.hastaNo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hastaNo);
    }

    @Override
    public String toString() {
        return hastaNo + " - " + adSoyad + " (" + dogumYili + ")";
    }
}