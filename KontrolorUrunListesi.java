import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;

public class KontrolorUrunListesi
{
    private ArrayList<KafeteryaYoneticisi> v_yoneticiler;
    private ArrayList<UrunListesi> v_urunListeleri;

    public KontrolorUrunListesi()
    {
        v_yoneticiler = new ArrayList<KafeteryaYoneticisi>();
        v_urunListeleri = new ArrayList<UrunListesi>();
    }

    public KafeteryaYoneticisi yoneticiOlustur(int p_yoneticiNo, String p_ad, String p_soyad,
                                               String p_yetki, String p_eposta)
    {
        if (p_ad == null || p_ad.trim().isEmpty() || p_soyad == null || p_soyad.trim().isEmpty())
        {
            return null;
        }

        if (yoneticiBul(p_yoneticiNo) != null)
        {
            return null;
        }

        KafeteryaYoneticisi yeniYonetici = new KafeteryaYoneticisi(p_yoneticiNo, p_ad.trim(),
                p_soyad.trim(), p_yetki, p_eposta);
        v_yoneticiler.add(yeniYonetici);
        return yeniYonetici;
    }

    public KafeteryaYoneticisi yoneticiBul(int p_yoneticiNo)
    {
        for (KafeteryaYoneticisi yonetici : v_yoneticiler)
        {
            if (yonetici.getYoneticiNo() == p_yoneticiNo)
            {
                return yonetici;
            }
        }
        return null;
    }

    public UrunListesi urunListesiOlustur(KafeteryaYoneticisi p_yonetici, int p_listeNo, String p_listeTarihi)
    {
        if (p_yonetici == null || p_listeTarihi == null || p_listeTarihi.trim().isEmpty())
        {
            return null;
        }

        if (urunListesiBul(p_listeNo) != null)
        {
            return null;
        }

        UrunListesi yeniListe = new UrunListesi(p_listeNo, p_listeTarihi.trim());
        v_urunListeleri.add(yeniListe);
        return yeniListe;
    }

    public UrunListesi urunListesiBul(int p_listeNo)
    {
        for (UrunListesi liste : v_urunListeleri)
        {
            if (liste.getListeNo() == p_listeNo)
            {
                return liste;
            }
        }
        return null;
    }

    public boolean listeyeUrunEkle(KafeteryaYoneticisi p_yonetici, UrunListesi p_liste, Urun p_urun)
    {
        if (p_yonetici == null || p_liste == null || p_urun == null)
        {
            return false;
        }

        for (Urun urun : p_liste.getUrunler())
        {
            if (urun.getUrunNo() == p_urun.getUrunNo())
            {
                return false; 
            }
        }

        p_liste.urunEkle(p_urun);
        p_yonetici.urunEkle(p_urun);
        return true;
    }

    public boolean listeyeUrunEkle(KafeteryaYoneticisi p_yonetici, UrunListesi p_liste,
                                   int p_urunNo, String p_urunAdi, String p_kategori,
                                   double p_fiyat, int p_stok, String p_tarih)
    {
        if (p_urunAdi == null || p_urunAdi.trim().isEmpty() || p_fiyat <= 0)
        {
            return false;
        }

        Urun yeniUrun = new Urun(p_urunNo, p_urunAdi.trim(), p_kategori, p_fiyat, p_stok, p_tarih);
        return listeyeUrunEkle(p_yonetici, p_liste, yeniUrun);
    }

    public ArrayList<Urun> urunSorgula(UrunListesi p_liste, String p_tarih)
    {
        if (p_liste == null)
        {
            return new ArrayList<Urun>();
        }
        return p_liste.urunSorgula(p_tarih);
    }

    public ArrayList<Urun> urunSorgula(UrunListesi p_liste, String p_tarih, String p_kategori)
    {
        if (p_liste == null)
        {
            return new ArrayList<Urun>();
        }
        return p_liste.urunSorgula(p_tarih, p_kategori);
    }

    public void urunListesiniGoster(UrunListesi p_liste)
    {
        if (p_liste != null)
        {
            p_liste.urunleriListele();
        }
    }


    public boolean yoneticiyeSiparisKaydet(KafeteryaYoneticisi p_yonetici, Siparis p_siparis)
    {
        if (p_yonetici == null || p_siparis == null || p_siparis.getUrunler().isEmpty())
        {
            return false;
        }

        for (Siparis s : p_yonetici.getSiparisler())
        {
            if (s.getSiparisNo() == p_siparis.getSiparisNo())
            {
                return false; 
            }
        }

        p_yonetici.siparisEkle(p_siparis);
        return true;
    }

    
    public Siparis yoneticiyeSiparisKaydet(KafeteryaYoneticisi p_yonetici, UrunListesi p_liste,
                                           int p_siparisNo, String p_siparisTarihi,
                                           int p_urunNo, int p_adet)
    {
        if (p_yonetici == null || p_liste == null || p_adet <= 0)
        {
            return null;
        }

        Urun secilenUrun = null;
        for (Urun urun : p_liste.getUrunler())
        {
            if (urun.getUrunNo() == p_urunNo)
            {
                secilenUrun = urun;
            }
        }

        if (secilenUrun == null || secilenUrun.getStok() < p_adet)
        {
            return null; 
        }

        Siparis yeniSiparis = new Siparis(p_siparisNo, p_siparisTarihi);
        yeniSiparis.urunEkle(secilenUrun, p_adet);

        if (!yoneticiyeSiparisKaydet(p_yonetici, yeniSiparis))
        {
            return null;
        }

        secilenUrun.stokGuncelle(secilenUrun.getStok() - p_adet);
        return yeniSiparis;
    }

    public String siparisRaporuOlustur(KafeteryaYoneticisi p_yonetici)
    {
        if (p_yonetici == null)
        {
            return "Yonetici secilmedi.";
        }
        return p_yonetici.siparisRaporuOlustur();
    }

    public boolean siparisRaporuKaydet(KafeteryaYoneticisi p_yonetici, String p_dosyaAdi)
    {
        if (p_yonetici == null || p_dosyaAdi == null || p_dosyaAdi.trim().isEmpty())
        {
            return false;
        }

        try
        {
            FileWriter yazici = new FileWriter(p_dosyaAdi.trim());
            yazici.write(siparisRaporuOlustur(p_yonetici));
            yazici.close();
            return true;
        }
        catch (IOException e)
        {
            return false;
        }
    }

    public ArrayList<KafeteryaYoneticisi> getYoneticiler()
    {
        return v_yoneticiler;
    }

    public ArrayList<UrunListesi> getUrunListeleri()
    {
        return v_urunListeleri;
    }
}