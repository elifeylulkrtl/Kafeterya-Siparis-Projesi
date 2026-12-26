import java.util.ArrayList;

public class UrunListesi
{
    private int v_listeNo;
    private String v_listeTarihi;
    private ArrayList<Urun> v_urunler;

    public UrunListesi(int p_listeNo, String p_listeTarihi)
    {
        v_listeNo = p_listeNo;
        v_listeTarihi = p_listeTarihi;
        v_urunler = new ArrayList<Urun>();
    }

    public int getListeNo()
    {
        return v_listeNo;
    }

    public String getListeTarihi()
    {
        return v_listeTarihi;
    }

    public int getUrunSayisi()
    {
        return v_urunler.size();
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
        }
    }

    public void urunleriListele()
    {
        System.out.println("Urun Liste No: " + v_listeNo);
        System.out.println("Liste Tarihi: " + v_listeTarihi);
        System.out.println("Urun Sayisi: " + v_urunler.size());

        for (Urun urun : v_urunler)
        {
            urun.urunBilgisiGoster();
            System.out.println("-------------------");
        }
    }

    public ArrayList<Urun> urunSorgula(String p_tarih)
    {
        ArrayList<Urun> sonuc = new ArrayList<Urun>();

        if (p_tarih == null || p_tarih.trim().isEmpty())
        {
            return sonuc;
        }

        for (Urun urun : v_urunler)
        {
            if (p_tarih.trim().equals(urun.getTarih()))
            {
                sonuc.add(urun);
            }
        }

        return sonuc;
    }

    public ArrayList<Urun> urunSorgula(String p_tarih, String p_kategori)
    {
        ArrayList<Urun> sonuc = new ArrayList<Urun>();

        if (p_kategori == null || p_kategori.trim().isEmpty())
        {
            return sonuc;
        }

        ArrayList<Urun> tariheUygunUrunler = urunSorgula(p_tarih);

        for (Urun urun : tariheUygunUrunler)
        {
            if (p_kategori.trim().equalsIgnoreCase(urun.getKategori()))
            {
                sonuc.add(urun);
            }
        }

        return sonuc;
    }
}