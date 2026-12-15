package siralama;

import model.Randevu;
import java.util.Comparator;

public class BolumVeSaateGoreKarsilastirici implements Comparator<Randevu> {
    @Override
    public int compare(Randevu birinci, Randevu ikinci) {
        int bolumFarki = birinci.getBolum().compareTo(ikinci.getBolum());
        if (bolumFarki != 0) {
            return bolumFarki;
        }
        return birinci.getSaat().compareTo(ikinci.getSaat());
    }
}