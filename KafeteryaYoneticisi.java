import java.util.ArrayList;

public class KafeteryaYoneticisi extends Kullanici
{
    private String v_ad;
    private String v_soyad;
    private String v_yetki;
    private String v_eposta;
    private ArrayList<Urun> v_urunler;

    public KafeteryaYoneticisi(int p_yoneticiNo, String p_ad,
                               String p_soyad, String p_yetki,
                               String p_eposta)
    {
        super(p_yoneticiNo, p_ad + " " + p_soyad, "Kafeterya Yoneticisi");
        v_ad = p_ad;
        v_soyad = p_soyad;
        v_yetki = p_yetki;
        v_eposta = p_eposta;
        v_urunler = new ArrayList<Urun>();
    }

    public int getYoneticiNo()
    {
        return getKullaniciNo();
    }

    public String getAd()
    {
        return v_ad;
    }

    public String getSoyad()
    {
        return v_soyad;
    }

    public String getYetki()
    {
        return v_yetki;
    }

    public String getEposta()
    {
        return v_eposta;
    }

    public ArrayList<Urun> getUrunler()
    {
        return v_urunler;
    }

    public void urunEkle(Urun p_urun)
    {
        if (p_urun != null)
        {
            v_urunler.add(p_urun);
            System.out.println("Urun listeye eklendi.");
        }
    }

    public void urunleriListele()
    {
        System.out.println("Kafeterya Urun Listesi:");

        if (v_urunler.isEmpty())
        {
            System.out.println("Listede urun bulunmuyor.");
        }
        else
        {
            for (Urun urun : v_urunler)
            {
                urun.urunBilgisiGoster();
                System.out.println("-------------------");
            }
        }
    }

    @Override
    public void siparisEkle(Siparis p_siparis)
    {
        if (p_siparis != null)
        {
            super.siparisEkle(p_siparis);
            System.out.println("Siparis kaydedildi.");
        }
    }

    public String siparisRaporuOlustur()
    {
        ArrayList<Siparis> siparisler = getSiparisler();
        StringBuilder rapor = new StringBuilder();
        double genelToplam = 0.0;

        rapor.append("KAFETERYA SIPARIS RAPORU\n");
        rapor.append("Yonetici: " + getAdSoyad() + "\n");
        rapor.append("Toplam siparis sayisi: " + siparisler.size() + "\n");

        if (siparisler.isEmpty())
        {
            rapor.append("Raporlanacak siparis bulunmuyor.\n");
            return rapor.toString();
        }

        for (Siparis siparis : siparisler)
        {
            rapor.append("Siparis No: " + siparis.getSiparisNo()
                         + " | Tarih: " + siparis.getSiparisTarihi()
                         + " | Durum: " + siparis.getSiparisDurumu()
                         + " | Urun Sayisi: " + siparis.getUrunler().size()
                         + " | Tutar: " + siparis.getToplamTutar() + " TL\n");
            genelToplam += siparis.getToplamTutar();
        }

        rapor.append("Genel Toplam: " + genelToplam + " TL\n");
        return rapor.toString();
    }

    @Override
    public void kullaniciBilgisiGoster()
    {
        super.kullaniciBilgisiGoster();
        System.out.println("Yetki: " + v_yetki);
        System.out.println("E-posta: " + v_eposta);
    }

    public void yoneticiBilgisiGoster()
    {
        kullaniciBilgisiGoster();
    }
}