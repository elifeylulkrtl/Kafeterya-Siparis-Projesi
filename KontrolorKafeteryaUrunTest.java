import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class KontrolorKafeteryaUrunTest
{
    @Test
    public void testKafeteryaOlusturmaVeEkleme()
    {
        KontrolorKafeteryaUrun kontrolor = new KontrolorKafeteryaUrun();
        Kafeterya kafeterya = kontrolor.kafeteryaOlustur("Merkez Kafeterya", "Merkez Bina");

        assertNotNull(kafeterya);
        assertEquals("Merkez Kafeterya", kafeterya.getKafeteryaAdi());
        assertEquals(1, kontrolor.getKafeteryalar().size());
    }

    @Test
    public void testKafeteryayaUrunEkleme()
    {
        KontrolorKafeteryaUrun kontrolor = new KontrolorKafeteryaUrun();
        Kafeterya kafeterya = kontrolor.kafeteryaOlustur("Merkez Kafeterya", "Merkez Bina");

        kontrolor.urunEkle(kafeterya, 1, "Cay", "Icecek", 15.0, 20, "2026-12-07");
        Urun tost = new Urun(2, "Tost", "Yiyecek", 60.0, 10, "2026-12-07");
        kontrolor.urunEkle(kafeterya, tost);

        assertEquals(2, kafeterya.getUrunSayisi());
    }

    @Test
    public void testNullKafeteryaVeyaUrunEkleme()
    {
        KontrolorKafeteryaUrun kontrolor = new KontrolorKafeteryaUrun();
        Kafeterya kafeterya = kontrolor.kafeteryaOlustur("Merkez Kafeterya", "Merkez Bina");

        kontrolor.urunEkle(kafeterya, null);
        kontrolor.urunEkle(null, 3, "Su", "Icecek", 10.0, 30, "2026-12-07");

        kontrolor.urunEkle(kafeterya, 4, "Su", "Icecek", 0.0, 30, "2026-12-07");

        assertEquals(0, kafeterya.getUrunSayisi());
    }

    @Test
    public void testTariheGoreUrunSorgulama()
    {
        KontrolorKafeteryaUrun kontrolor = new KontrolorKafeteryaUrun();
        Kafeterya kafeterya = kontrolor.kafeteryaOlustur("Merkez Kafeterya", "Merkez Bina");

        kontrolor.urunEkle(kafeterya, 1, "Cay", "Icecek", 15.0, 20, "2026-12-07");
        kontrolor.urunEkle(kafeterya, 2, "Tost", "Yiyecek", 60.0, 0, "2026-12-07");
        kontrolor.urunEkle(kafeterya, 3, "Simit", "Yiyecek", 20.0, 15, "2026-12-08");

        assertEquals(2, kontrolor.urunSorgula(kafeterya, "2026-12-07").size());
        assertEquals(1, kontrolor.urunSorgula(kafeterya, "2026-12-07", true).size());
        assertEquals(0, kontrolor.urunSorgula(kafeterya, "").size());
    }
}