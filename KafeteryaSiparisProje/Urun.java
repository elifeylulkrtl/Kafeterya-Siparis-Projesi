public class Urun
{
    private int v_urunNo;
    private String v_urunAdi;
    private String v_kategori;
    private double v_fiyat;
    private int v_stok;
    private boolean v_stokDurumu;
    private String v_tarih;

    public Urun(int p_urunNo, String p_urunAdi, String p_kategori,
                double p_fiyat, int p_stok, String p_tarih)
    {
        v_urunNo = p_urunNo;
        v_urunAdi = p_urunAdi;
        v_kategori = p_kategori;
        v_fiyat = p_fiyat;
        v_stok = p_stok;
        v_tarih = p_tarih;
        v_stokDurumu = p_stok > 0;
    }

    public int getUrunNo()
    {
        return v_urunNo;
    }

    public String getUrunAdi()
    {
        return v_urunAdi;
    }

    public String getKategori()
    {
        return v_kategori;
    }

    public double getFiyat()
    {
        return v_fiyat;
    }

    public int getStok()
    {
        return v_stok;
    }

    public boolean isStokDurumu()
    {
        return v_stokDurumu;
    }

    public String getTarih()
    {
        return v_tarih;
    }

    public void stokGuncelle(int p_yeniStok)
    {
        if (p_yeniStok >= 0)
        {
            v_stok = p_yeniStok;
            v_stokDurumu = v_stok > 0;
        }
    }

    public void fiyatGuncelle(double p_yeniFiyat)
    {
        if (p_yeniFiyat > 0)
        {
            v_fiyat = p_yeniFiyat;
        }
    }

    public void urunBilgisiGoster()
    {
        System.out.println("Urun No: " + v_urunNo);
        System.out.println("Urun Adi: " + v_urunAdi);
        System.out.println("Kategori: " + v_kategori);
        System.out.println("Fiyat: " + v_fiyat + " TL");
        System.out.println("Stok: " + v_stok);
        System.out.println("Stok Durumu: " + (v_stokDurumu ? "Mevcut" : "Tukendi"));
        System.out.println("Tarih: " + v_tarih);
    }
}