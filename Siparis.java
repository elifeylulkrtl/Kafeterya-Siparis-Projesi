import java.util.ArrayList;

public class Siparis
{
    private int v_siparisNo;
    private String v_siparisTarihi;
    private String v_siparisDurumu;
    private double v_toplamTutar;
    private ArrayList<Urun> v_urunler;
    private Odeme v_odeme;

    public Siparis(int p_siparisNo, String p_siparisTarihi)
    {
        v_siparisNo = p_siparisNo;
        v_siparisTarihi = p_siparisTarihi;
        v_siparisDurumu = "Olusturuldu";
        v_toplamTutar = 0.0;
        v_urunler = new ArrayList<Urun>();
        v_odeme = null;
    }

    public int getSiparisNo()
    {
        return v_siparisNo;
    }

    public String getSiparisTarihi()
    {
        return v_siparisTarihi;
    }

    public String getSiparisDurumu()
    {
        return v_siparisDurumu;
    }

    public double getToplamTutar()
    {
        return v_toplamTutar;
    }

    public ArrayList<Urun> getUrunler()
    {
        return v_urunler;
    }

    public Odeme getOdeme()
    {
        return v_odeme;
    }

    public boolean urunEkle(Urun p_urun)
    {
        return urunEkle(p_urun, 1);
    }


    public boolean urunEkle(Urun p_urun, int p_adet)
    {
        if (p_urun == null || p_urun.getFiyat() <= 0 || p_adet <= 0)
        {
            return false;
        }

        if (v_siparisDurumu.equals("Odendi"))
        {
            return false; 
        }

        for (int i = 0; i < p_adet; i++)
        {
            v_urunler.add(p_urun);
            v_toplamTutar += p_urun.getFiyat();
        }
        return true;
    }

    public void durumGuncelle(String p_yeniDurum)
    {
        v_siparisDurumu = p_yeniDurum;
    }

    public void siparisBilgisiGoster()
    {
        System.out.println("Siparis No: " + v_siparisNo);
        System.out.println("Siparis Tarihi: " + v_siparisTarihi);
        System.out.println("Siparis Durumu: " + v_siparisDurumu);
        System.out.println("Toplam Tutar: " + v_toplamTutar + " TL");
        System.out.println("Urun Sayisi: " + v_urunler.size());
    }

    public void odemeAta(Odeme p_odeme)
    {
        v_odeme = p_odeme;
    }

    public void odemeBilgisiGoster()
    {
        if (v_odeme != null)
        {
            v_odeme.odemeBilgisiGoster();
        }
        else
        {
            System.out.println("Bu siparis icin odeme kaydi bulunmuyor.");
        }
    }
}