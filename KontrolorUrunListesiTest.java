import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class KontrolorUrunListesiTest
{
    @Test
    public void testYoneticiVeUrunListesiOlusturma()
    {
        KontrolorUrunListesi kontrolor = new KontrolorUrunListesi();
        KafeteryaYoneticisi yonetici = kontrolor.yoneticiOlustur(1, "Samet", "Gurbuz",
                "Admin", "samet.gurbuz@ornek.com");

        assertNotNull(yonetici);
        assertEquals("Samet Gurbuz", yonetici.getAdSoyad());

        UrunListesi liste = kontrolor.urunListesiOlustur(yonetici, 10, "2026-12-07");
        assertNotNull(liste);
        assertEquals(1, kontrolor.getUrunListeleri().size());

        assertNull(kontrolor.urunListesiOlustur(null, 11, "2026-12-07"));
    }

    @Test
    public void testListeyeUrunEkleme()
    {
        KontrolorUrunListesi kontrolor = new KontrolorUrunListesi();
        KafeteryaYoneticisi yonetici = kontrolor.yoneticiOlustur(1, "Samet", "Gurbuz",
                "Admin", "samet.gurbuz@ornek.com");
        UrunListesi liste = kontrolor.urunListesiOlustur(yonetici, 10, "2026-12-07");

        assertTrue(kontrolor.listeyeUrunEkle(yonetici, liste, 1, "Cay", "Icecek", 15.0, 20, "2026-12-07"));
        Urun tost = new Urun(2, "Tost", "Yiyecek", 60.0, 10, "2026-12-07");
        assertTrue(kontrolor.listeyeUrunEkle(yonetici, liste, tost));

        assertFalse(kontrolor.listeyeUrunEkle(yonetici, liste, 1, "Cay", "Icecek", 15.0, 20, "2026-12-07"));

        assertEquals(2, liste.getUrunSayisi());
        assertEquals(2, yonetici.getUrunler().size());
    }

    @Test
    public void testTarihVeKategoriyeGoreSorgulama()
    {
        KontrolorUrunListesi kontrolor = new KontrolorUrunListesi();
        KafeteryaYoneticisi yonetici = kontrolor.yoneticiOlustur(1, "Samet", "Gurbuz",
                "Admin", "samet.gurbuz@ornek.com");
        UrunListesi liste = kontrolor.urunListesiOlustur(yonetici, 10, "2026-12-07");

        kontrolor.listeyeUrunEkle(yonetici, liste, 1, "Cay", "Icecek", 15.0, 20, "2026-12-07");
        kontrolor.listeyeUrunEkle(yonetici, liste, 2, "Tost", "Yiyecek", 60.0, 10, "2026-12-07");
        kontrolor.listeyeUrunEkle(yonetici, liste, 3, "Simit", "Yiyecek", 20.0, 15, "2026-12-08");

        assertEquals(2, kontrolor.urunSorgula(liste, "2026-12-07").size());
        assertEquals(1, kontrolor.urunSorgula(liste, "2026-12-07", "yiyecek").size());
        assertEquals(0, kontrolor.urunSorgula(liste, "").size());
        assertEquals(0, kontrolor.urunSorgula(null, "2026-12-07").size());
    }

    @Test
    public void testGecersizUrunEkleme()
    {
        KontrolorUrunListesi kontrolor = new KontrolorUrunListesi();
        KafeteryaYoneticisi yonetici = kontrolor.yoneticiOlustur(1, "Samet", "Gurbuz",
                "Admin", "samet.gurbuz@ornek.com");
        UrunListesi liste = kontrolor.urunListesiOlustur(yonetici, 10, "2026-12-07");

        assertFalse(kontrolor.listeyeUrunEkle(yonetici, liste, null));
        assertFalse(kontrolor.listeyeUrunEkle(null, liste, 1, "Cay", "Icecek", 15.0, 20, "2026-12-07"));
        assertFalse(kontrolor.listeyeUrunEkle(yonetici, liste, 2, " ", "Icecek", 15.0, 20, "2026-12-07"));

        assertEquals(0, liste.getUrunSayisi());
    }

    @Test
    public void testSiparisKaydiVeRapor()
    {
        KontrolorUrunListesi kontrolor = new KontrolorUrunListesi();
        KafeteryaYoneticisi yonetici = kontrolor.yoneticiOlustur(1, "Samet", "Gurbuz",
                "Admin", "samet.gurbuz@ornek.com");
        UrunListesi liste = kontrolor.urunListesiOlustur(yonetici, 10, "2026-12-07");
        kontrolor.listeyeUrunEkle(yonetici, liste, 1, "Cay", "Icecek", 15.0, 20, "2026-12-07");
        kontrolor.listeyeUrunEkle(yonetici, liste, 2, "Tost", "Yiyecek", 60.0, 1, "2026-12-07");

        Siparis siparis = kontrolor.yoneticiyeSiparisKaydet(yonetici, liste, 201, "07.12.2026", 1, 3);
        assertNotNull(siparis);
        assertEquals(45.0, siparis.getToplamTutar(), 0.001);
        assertEquals(17, liste.getUrunler().get(0).getStok()); 

        assertNull(kontrolor.yoneticiyeSiparisKaydet(yonetici, liste, 202, "07.12.2026", 2, 5));
        assertNull(kontrolor.yoneticiyeSiparisKaydet(yonetici, liste, 203, "07.12.2026", 99, 1));
        assertNull(kontrolor.yoneticiyeSiparisKaydet(yonetici, liste, 201, "07.12.2026", 1, 1));

        assertEquals(1, yonetici.getSiparisler().size());

        String rapor = kontrolor.siparisRaporuOlustur(yonetici);
        assertTrue(rapor.contains("Toplam siparis sayisi: 1"));
        assertTrue(rapor.contains("Genel Toplam: 45.0 TL"));
    }

    @Test
    public void testRaporuDosyayaKaydetme()
    {
        KontrolorUrunListesi kontrolor = new KontrolorUrunListesi();
        KafeteryaYoneticisi yonetici = kontrolor.yoneticiOlustur(1, "Samet", "Gurbuz",
                "Admin", "samet.gurbuz@ornek.com");

        assertTrue(kontrolor.siparisRaporuKaydet(yonetici, "TestRaporu.txt"));
        assertFalse(kontrolor.siparisRaporuKaydet(null, "TestRaporu.txt"));
        assertFalse(kontrolor.siparisRaporuKaydet(yonetici, ""));
    }
}