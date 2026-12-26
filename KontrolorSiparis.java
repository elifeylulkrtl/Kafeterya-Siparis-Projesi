import java.util.ArrayList;

public class KontrolorSiparis
{
    private ArrayList<Siparis> v_siparisler;
    private int v_sonUrunNo;

    public KontrolorSiparis()
    {
        v_siparisler = new ArrayList<Siparis>();
        v_sonUrunNo = 0;
    }

    public Siparis siparisOlustur(int p_siparisNo, String p_siparisTarihi)
    {
        if (siparisBul(p_siparisNo) != null)
        {
            return null; 
        }

        Siparis yeniSiparis = new Siparis(p_siparisNo, p_siparisTarihi);
        v_siparisler.add(yeniSiparis);
        return yeniSiparis;
    }

    public boolean sipariseUrunEkle(Siparis p_siparis, Urun p_urun)
    {
        if (p_siparis == null)
        {
            return false;
        }
        return p_siparis.urunEkle(p_urun);
    }


    public boolean sipariseUrunEkle(Siparis p_siparis, Urun p_urun, int p_adet)
    {
        if (p_siparis == null)
        {
            return false;
        }
        return p_siparis.urunEkle(p_urun, p_adet);
    }

  
    public boolean sipariseUrunEkle(Siparis p_siparis, String p_urunAdi, double p_fiyat, int p_adet)
    {
        if (p_siparis == null || p_urunAdi == null || p_urunAdi.trim().isEmpty())
        {
            return false;
        }

        v_sonUrunNo++;
        Urun urun = new Urun(v_sonUrunNo, p_urunAdi.trim(), "Genel", p_fiyat, p_adet,
                p_siparis.getSiparisTarihi());
        return p_siparis.urunEkle(urun, p_adet);
    }

    public void odemeIslemiYap(Siparis p_siparis, int p_odemeNo, String p_odemeTarihi)
    {
        if (p_siparis != null && p_siparis.getToplamTutar() > 0)
        {
            Odeme yeniOdeme = new Odeme(p_odemeNo, p_siparis.getToplamTutar(), p_odemeTarihi);
            yeniOdeme.odemeYap();
            p_siparis.odemeAta(yeniOdeme);

            if (yeniOdeme.isOdemeDurumu())
            {
                p_siparis.durumGuncelle("Odendi");
            }
        }
    }

    public Siparis siparisBul(int p_siparisNo)
    {
        for (Siparis s : v_siparisler)
        {
            if (s.getSiparisNo() == p_siparisNo)
            {
                return s;
            }
        }
        return null;
    }

    public ArrayList<Siparis> getSiparisler()
    {
        return v_siparisler;
    }

    public void siparisleriGoster()
    {
        for (Siparis s : v_siparisler)
        {
            s.siparisBilgisiGoster();
            s.odemeBilgisiGoster();
            System.out.println("---------------------");
        }
    }
}