import java.util.ArrayList;

public class Kullanici
{
    private int v_kullaniciNo;
    private String v_adSoyad;
    private String v_kullaniciTuru;
    private ArrayList<Siparis> v_siparisler;

    public Kullanici(int p_kullaniciNo, String p_adSoyad,
                     String p_kullaniciTuru)
    {
        v_kullaniciNo = p_kullaniciNo;
        v_adSoyad = p_adSoyad;
        v_kullaniciTuru = p_kullaniciTuru;
        v_siparisler = new ArrayList<Siparis>();
    }

    public int getKullaniciNo()
    {
        return v_kullaniciNo;
    }

    public String getAdSoyad()
    {
        return v_adSoyad;
    }

    public String getKullaniciTuru()
    {
        return v_kullaniciTuru;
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
        System.out.println("Kullanici: " + v_adSoyad);
        System.out.println("Siparis Sayisi: " + v_siparisler.size());

        for (Siparis siparis : v_siparisler)
        {
            siparis.siparisBilgisiGoster();
            System.out.println("-------------------");
        }
    }

    public void kullaniciBilgisiGoster()
    {
        System.out.println("Kullanici No: " + v_kullaniciNo);
        System.out.println("Ad Soyad: " + v_adSoyad);
        System.out.println("Kullanici Turu: " + v_kullaniciTuru);
    }

    @Override
    public String toString()
    {
        return v_kullaniciTuru + " - " + v_adSoyad;
    }
}