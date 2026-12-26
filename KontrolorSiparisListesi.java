import java.util.ArrayList;

public class KontrolorSiparisListesi
{
    private ArrayList<Kullanici> v_kullanicilar;
    private ArrayList<SiparisListesi> v_siparisListeleri;
    private int v_sonUrunNo;

    public KontrolorSiparisListesi()
    {
        v_kullanicilar = new ArrayList<Kullanici>();
        v_siparisListeleri = new ArrayList<SiparisListesi>();
        v_sonUrunNo = 0;
    }

    public Kullanici kullaniciOlustur(int p_kullaniciNo, String p_adSoyad, String p_kullaniciTuru)
    {
        if (p_adSoyad == null || p_adSoyad.trim().isEmpty())
        {
            return null;
        }

        if (kullaniciBul(p_kullaniciNo) != null)
        {
            return null; 
        }

        Kullanici yeniKullanici = new Kullanici(p_kullaniciNo, p_adSoyad.trim(), p_kullaniciTuru);
        v_kullanicilar.add(yeniKullanici);
        return yeniKullanici;
    }

    public Kullanici kullaniciBul(int p_kullaniciNo)
    {
        for (Kullanici kullanici : v_kullanicilar)
        {
            if (kullanici.getKullaniciNo() == p_kullaniciNo)
            {
                return kullanici;
            }
        }
        return null;
    }

    public boolean kullaniciyaSiparisEkle(Kullanici p_kullanici, Siparis p_siparis)
    {
        if (p_kullanici == null || p_siparis == null)
        {
            return false;
        }

        if (p_kullanici.getSiparisler().contains(p_siparis))
        {
            return false;
        }

        p_kullanici.siparisEkle(p_siparis);
        return true;
    }


    public Siparis kullaniciyaSiparisEkle(Kullanici p_kullanici, int p_siparisNo, String p_siparisTarihi,
                                          String p_urunAdi, double p_fiyat, int p_adet)
    {
        if (p_kullanici == null || p_urunAdi == null || p_urunAdi.trim().isEmpty())
        {
            return null;
        }

        v_sonUrunNo++;
        Urun urun = new Urun(v_sonUrunNo, p_urunAdi.trim(), "Genel", p_fiyat, p_adet, p_siparisTarihi);
        Siparis yeniSiparis = new Siparis(p_siparisNo, p_siparisTarihi);

        if (!yeniSiparis.urunEkle(urun, p_adet))
        {
            return null; 
        }

        p_kullanici.siparisEkle(yeniSiparis);
        return yeniSiparis;
    }

    public SiparisListesi siparisListesiOlustur(int p_listeNo, String p_olusturulmaTarihi)
    {
        if (p_olusturulmaTarihi == null || p_olusturulmaTarihi.trim().isEmpty())
        {
            return null;
        }

        if (siparisListesiBul(p_listeNo) != null)
        {
            return null;
        }

        SiparisListesi yeniListe = new SiparisListesi(p_listeNo, p_olusturulmaTarihi.trim());
        v_siparisListeleri.add(yeniListe);
        return yeniListe;
    }

    public SiparisListesi siparisListesiBul(int p_listeNo)
    {
        for (SiparisListesi liste : v_siparisListeleri)
        {
            if (liste.getListeNo() == p_listeNo)
            {
                return liste;
            }
        }
        return null;
    }

    public boolean listeyeSiparisEkle(SiparisListesi p_liste, Siparis p_siparis)
    {
        if (p_liste == null || p_siparis == null)
        {
            return false;
        }

        if (p_liste.getSiparisler().contains(p_siparis))
        {
            return false; 
        }

        p_liste.siparisEkle(p_siparis);
        return true;
    }

    
    public int listeyeSiparisEkle(SiparisListesi p_liste, Kullanici p_kullanici)
    {
        int eklenenSayisi = 0;

        if (p_liste == null || p_kullanici == null)
        {
            return eklenenSayisi;
        }

        for (Siparis siparis : p_kullanici.getSiparisler())
        {
            if (listeyeSiparisEkle(p_liste, siparis))
            {
                eklenenSayisi++;
            }
        }
        return eklenenSayisi;
    }

    public double listeToplamTutari(SiparisListesi p_liste)
    {
        double toplam = 0.0;

        if (p_liste == null)
        {
            return toplam;
        }

        for (Siparis siparis : p_liste.getSiparisler())
        {
            toplam += siparis.getToplamTutar();
        }
        return toplam;
    }

    public void siparisListesiniGoster(SiparisListesi p_liste)
    {
        if (p_liste != null)
        {
            p_liste.siparisleriListele();
            System.out.println("Liste Toplam Tutari: " + listeToplamTutari(p_liste) + " TL");
        }
    }

    public ArrayList<Kullanici> getKullanicilar()
    {
        return v_kullanicilar;
    }

    public ArrayList<SiparisListesi> getSiparisListeleri()
    {
        return v_siparisListeleri;
    }
}