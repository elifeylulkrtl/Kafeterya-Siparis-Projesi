import java.util.ArrayList;

public class Kafeterya
{
    private String v_kafeteryaAdi;
    private String v_konum;
    private ArrayList<Urun> v_urunler;

    public Kafeterya(String p_kafeteryaAdi, String p_konum)
    {
        v_kafeteryaAdi = p_kafeteryaAdi;
        v_konum = p_konum;
        v_urunler = new ArrayList<Urun>();
    }

    public String getKafeteryaAdi()
    {
        return v_kafeteryaAdi;
    }

    public String getKonum()
    {
        return v_konum;
    }

    public ArrayList<Urun> getUrunler()
    {
        return v_urunler;
    }

    public int getUrunSayisi()
    {
        return v_urunler.size();
    }

    public void urunEkle(Urun p_urun)
    {
        if (p_urun != null)
        {
            v_urunler.add(p_urun);
        }
    }

    public void urunleriListele()
    {
        System.out.println("Kafeterya: " + v_kafeteryaAdi);
        System.out.println("Konum: " + v_konum);
        System.out.println("Urun Sayisi: " + v_urunler.size());

        for (Urun urun : v_urunler)
        {
            urun.urunBilgisiGoster();
            System.out.println("----------------");
        }
    }
}