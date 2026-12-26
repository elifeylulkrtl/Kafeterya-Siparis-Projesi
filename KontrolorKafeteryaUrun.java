import java.util.ArrayList;

public class KontrolorKafeteryaUrun
{
    private ArrayList<Kafeterya> v_kafeteryalar;

    public KontrolorKafeteryaUrun()
    {
        v_kafeteryalar = new ArrayList<Kafeterya>();
    }

    public Kafeterya kafeteryaOlustur(String p_kafeteryaAdi, String p_konum)
    {
        if (p_kafeteryaAdi == null || p_kafeteryaAdi.trim().isEmpty())
        {
            return null;
        }

        Kafeterya yeniKafeterya = new Kafeterya(p_kafeteryaAdi.trim(), p_konum);
        v_kafeteryalar.add(yeniKafeterya);
        return yeniKafeterya;
    }

    public void kafeteryaEkle(Kafeterya p_kafeterya)
    {
        if (p_kafeterya != null)
        {
            v_kafeteryalar.add(p_kafeterya);
        }
    }

    public void urunEkle(Kafeterya p_kafeterya, Urun p_urun)
    {
        if (p_kafeterya != null && p_urun != null)
        {
            p_kafeterya.urunEkle(p_urun);
        }
    }

    public void urunEkle(Kafeterya p_kafeterya, int p_urunNo, String p_urunAdi, String p_kategori, double p_fiyat, int p_stok, String p_tarih)
    {
        if (p_kafeterya != null && p_fiyat > 0)
        {
            Urun yeniUrun = new Urun(p_urunNo, p_urunAdi, p_kategori, p_fiyat, p_stok, p_tarih);
            p_kafeterya.urunEkle(yeniUrun);
        }
    }

    public ArrayList<Urun> urunSorgula(Kafeterya p_kafeterya, String p_tarih)
    {
        ArrayList<Urun> sonuc = new ArrayList<Urun>();

        if (p_kafeterya == null || p_tarih == null || p_tarih.trim().isEmpty())
        {
            return sonuc;
        }

        for (Urun urun : p_kafeterya.getUrunler())
        {
            if (p_tarih.trim().equals(urun.getTarih()))
            {
                sonuc.add(urun);
            }
        }

        return sonuc;
    }

    public ArrayList<Urun> urunSorgula(Kafeterya p_kafeterya, String p_tarih, boolean p_sadeceStoktakiler)
    {
        ArrayList<Urun> tariheUygunUrunler = urunSorgula(p_kafeterya, p_tarih);

        if (!p_sadeceStoktakiler)
        {
            return tariheUygunUrunler;
        }

        ArrayList<Urun> sonuc = new ArrayList<Urun>();
        for (Urun urun : tariheUygunUrunler)
        {
            if (urun.isStokDurumu())
            {
                sonuc.add(urun);
            }
        }
        return sonuc;
    }

    public Kafeterya kafeteryaBul(String p_kafeteryaAdi)
    {
        if (p_kafeteryaAdi == null)
        {
            return null;
        }

        for (Kafeterya kafeterya : v_kafeteryalar)
        {
            if (kafeterya.getKafeteryaAdi().equalsIgnoreCase(p_kafeteryaAdi.trim()))
            {
                return kafeterya;
            }
        }
        return null;
    }

    public void kafeteryaUrunleriniListele(Kafeterya p_kafeterya)
    {
        if (p_kafeterya != null)
        {
            p_kafeterya.urunleriListele();
        }
    }

    public ArrayList<Kafeterya> getKafeteryalar()
    {
        return v_kafeteryalar;
    }
}