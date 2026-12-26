public class Odeme
{
    private int v_odemeNo;
    private double v_odemeTutari;
    private String v_odemeTarihi;
    private boolean v_odemeDurumu;

    public Odeme(int p_odemeNo, double p_odemeTutari, String p_odemeTarihi)
    {
        v_odemeNo = p_odemeNo;
        v_odemeTutari = p_odemeTutari;
        v_odemeTarihi = p_odemeTarihi;
        v_odemeDurumu = false;
    }

    public int getOdemeNo()
    {
        return v_odemeNo;
    }

    public double getOdemeTutari()
    {
        return v_odemeTutari;
    }

    public String getOdemeTarihi()
    {
        return v_odemeTarihi;
    }

    public boolean isOdemeDurumu()
    {
        return v_odemeDurumu;
    }

    public void odemeYap()
    {
        if (v_odemeTutari > 0)
        {
            v_odemeDurumu = true;
            System.out.println("Odeme basariyla gerceklestirildi.");
            System.out.println("Odenen tutar: " + v_odemeTutari + " TL");
        }
        else
        {
            System.out.println("Odeme tutari gecerli degil.");
        }
    }

    public void odemeBilgisiGoster()
    {
        System.out.println("Odeme No: " + v_odemeNo);
        System.out.println("Odeme Tutari: " + v_odemeTutari + " TL");
        System.out.println("Odeme Tarihi: " + v_odemeTarihi);

        if (v_odemeDurumu)
        {
            System.out.println("Odeme Durumu: Odendi");
        }
        else
        {
            System.out.println("Odeme Durumu: Bekleniyor");
        }
    }
}