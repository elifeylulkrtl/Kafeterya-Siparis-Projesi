import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class KontrolorSiparisTest
{
    @Test
    public void testSiparisOlusturmaVeUrunEkleme()
    {
        KontrolorSiparis kontrolor = new KontrolorSiparis();
        Siparis siparis = kontrolor.siparisOlustur(101, "06.12.2026");

        assertNotNull(siparis);
        assertEquals(101, siparis.getSiparisNo());
        assertEquals("Olusturuldu", siparis.getSiparisDurumu());
        assertEquals(0.0, siparis.getToplamTutar(), 0.001);

        Urun cay = new Urun(1, "Cay", "Icecek", 45.0, 20, "06.12.2026");
        assertTrue(kontrolor.sipariseUrunEkle(siparis, cay));
        assertTrue(kontrolor.sipariseUrunEkle(siparis, "Tost", 25.0, 2));

        assertEquals(95.0, siparis.getToplamTutar(), 0.001);
        assertEquals(3, siparis.getUrunler().size());

        for (Urun urun : siparis.getUrunler())
        {
            assertNotNull(urun);
        }
    }

    @Test
    public void testOdemeIslemiVeDurumGuncelleme()
    {
        KontrolorSiparis kontrolor = new KontrolorSiparis();
        Siparis siparis = kontrolor.siparisOlustur(102, "06.12.2026");
        kontrolor.sipariseUrunEkle(siparis, "Menu", 120.0, 1);

        kontrolor.odemeIslemiYap(siparis, 501, "06.12.2026");

        assertEquals("Odendi", siparis.getSiparisDurumu());
        assertNotNull(siparis.getOdeme());

        assertFalse(kontrolor.sipariseUrunEkle(siparis, "Su", 10.0, 1));
        assertEquals(120.0, siparis.getToplamTutar(), 0.001);
    }

    @Test
    public void testGecersizOdemeTutari()
    {
        Odeme odeme = new Odeme(502, 0.0, "06.12.2026");
        odeme.odemeYap();

        assertFalse(odeme.isOdemeDurumu());
    }

    @Test
    public void testGecersizUrunEkleme()
    {
        KontrolorSiparis kontrolor = new KontrolorSiparis();
        Siparis siparis = kontrolor.siparisOlustur(103, "06.12.2026");

        assertFalse(kontrolor.sipariseUrunEkle(siparis, null));
        assertFalse(kontrolor.sipariseUrunEkle(siparis, "Cay", 0.0, 1));
        assertFalse(kontrolor.sipariseUrunEkle(siparis, "Cay", 15.0, 0));
        assertFalse(kontrolor.sipariseUrunEkle(siparis, " ", 15.0, 1));
        assertNull(kontrolor.siparisOlustur(103, "06.12.2026"));

        assertEquals(0, siparis.getUrunler().size());
        assertEquals(0.0, siparis.getToplamTutar(), 0.001);
    }
}