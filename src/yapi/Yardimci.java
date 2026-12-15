package yapi;

import java.util.List;

public class Yardimci {
    public static <T> void listeyiYazdir(String baslik, List<T> liste) {
        System.out.println("=== " + baslik + " ===");
        for (int i = 0; i < liste.size(); i++) {
            System.out.println((i + 1) + ". " + liste.get(i));
        }
    }
}