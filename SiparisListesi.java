import java.util.ArrayList;

public class SiparisListesi
{
    private int v_listeNo;
    private String v_olusturulmaTarihi;
    private ArrayList<Siparis> v_siparisler;

    public SiparisListesi(int p_listeNo, String p_olusturulmaTarihi)
    {
        v_listeNo = p_listeNo;
        v_olusturulmaTarihi = p_olusturulmaTarihi;
        v_siparisler = new ArrayList<Siparis>();
    }

    public int getListeNo()
    {
        return v_listeNo;
    }

    public String getOlusturulmaTarihi()
    {
        return v_olusturulmaTarihi;
    }

    public int getSiparisSayisi()
    {
        return v_siparisler.size();
    }

    public ArrayList<Siparis> getSiparisler()
    {
        return v_siparisler;
    }

    public void siparisEkle(Siparis p_siparis)
    {
        if (p_siparis != null)
        {
            v_siparisler.add(p_siparis);
        }
    }

    public void siparisleriListele()
    {
        System.out.println("Liste No: " + v_listeNo);
        System.out.println("Olusturulma Tarihi: " + v_olusturulmaTarihi);
        System.out.println("Siparis Sayisi: " + v_siparisler.size());

        for (Siparis siparis : v_siparisler)
        {
            siparis.siparisBilgisiGoster();
            System.out.println("-------------------");
        }
    }
}