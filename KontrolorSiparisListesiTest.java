import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class KontrolorSiparisListesiTest
{
    @Test
    public void testKullaniciOlusturma()
    {
        KontrolorSiparisListesi kontrolor = new KontrolorSiparisListesi();
        Kullanici kullanici = kontrolor.kullaniciOlustur(1, "Samet Gurbuz", "Ogrenci");

        assertNotNull(kullanici);
        assertEquals("Samet Gurbuz", kullanici.getAdSoyad());
        assertEquals(1, kontrolor.getKullanicilar().size());

        
        assertNull(kontrolor.kullaniciOlustur(1, "Berat Gurbuz", "Personel"));
        assertNull(kontrolor.kullaniciOlustur(2, "  ", "Personel"));
        assertEquals(1, kontrolor.getKullanicilar().size());
    }

    @Test
    public void testKullaniciyaSiparisEkleme()
    {
        KontrolorSiparisListesi kontrolor = new KontrolorSiparisListesi();
        Kullanici kullanici = kontrolor.kullaniciOlustur(1, "Samet Gurbuz", "Ogrenci");

        kontrolor.kullaniciyaSiparisEkle(kullanici, 101, "07.12.2026", "Menu", 45.0, 1);
        Siparis siparis = new Siparis(102, "07.12.2026");
        assertTrue(kontrolor.kullaniciyaSiparisEkle(kullanici, siparis));

        assertFalse(kontrolor.kullaniciyaSiparisEkle(kullanici, siparis));
        assertEquals(2, kullanici.getSiparisler().size());
    }

    @Test
    public void testSiparisListesiOlusturmaVeAktarma()
    {
        KontrolorSiparisListesi kontrolor = new KontrolorSiparisListesi();
        Kullanici kullanici1 = kontrolor.kullaniciOlustur(1, "Samet Gurbuz", "Ogrenci");
        Kullanici kullanici2 = kontrolor.kullaniciOlustur(2, "Berat Gurbuz", "Personel");

        kontrolor.kullaniciyaSiparisEkle(kullanici1, 101, "07.12.2026", "Menu", 45.0, 1);
        kontrolor.kullaniciyaSiparisEkle(kullanici1, 102, "07.12.2026", "Cay", 15.0, 2);
        kontrolor.kullaniciyaSiparisEkle(kullanici2, 103, "07.12.2026", "Menu", 60.0, 1);

        SiparisListesi liste = kontrolor.siparisListesiOlustur(1, "07.12.2026");
        assertNotNull(liste);

        assertEquals(2, kontrolor.listeyeSiparisEkle(liste, kullanici1));
        assertEquals(1, kontrolor.listeyeSiparisEkle(liste, kullanici2));
        assertEquals(0, kontrolor.listeyeSiparisEkle(liste, kullanici1)); 
        assertEquals(3, liste.getSiparisSayisi());
        assertEquals(135.0, kontrolor.listeToplamTutari(liste), 0.001);
    }

    @Test
    public void testGecersizDegerler()
    {
        KontrolorSiparisListesi kontrolor = new KontrolorSiparisListesi();
        Kullanici kullanici = kontrolor.kullaniciOlustur(1, "Samet Gurbuz", "Ogrenci");

        assertNull(kontrolor.kullaniciyaSiparisEkle(kullanici, 101, "07.12.2026", "Menu", 0.0, 1));
        assertNull(kontrolor.kullaniciyaSiparisEkle(null, 102, "07.12.2026", "Menu", 50.0, 1));
        assertNull(kontrolor.siparisListesiOlustur(1, ""));
        assertEquals(0, kontrolor.listeyeSiparisEkle(null, kullanici));
        assertEquals(0, kullanici.getSiparisler().size());
    }
}