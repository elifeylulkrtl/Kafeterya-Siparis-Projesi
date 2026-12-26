import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class GUISiparis
{
    private JFrame v_pencere; 
    private JPanel p_Panel;   
    private JPanel p_Siparis, p_Urun, p_Odeme; 

    private JTextField t_SiparisNo, t_SiparisTarihi;
    private JTextField t_UrunAdi, t_Fiyat, t_Adet;
    private JTextField t_OdemeNo, t_OdemeTarihi;
    private JTextArea  t_Sonuc;

    private JLabel l_SiparisNo, l_SiparisTarihi;
    private JLabel l_UrunAdi, l_Fiyat, l_Adet;
    private JLabel l_OdemeNo, l_OdemeTarihi;

    private JButton b_SiparisOlustur, b_UrunEkle, b_OdemeYap, b_Listele;

    private JMenuItem mi_Temizle, mi_Kapat;

    private OlayDinleyicisi olayDinleyici; 
    private KontrolorSiparis kontrolor;   
    private Siparis v_seciliSiparis;       

    public static void main(String[] args)
    {
        new GUISiparis();
    }

    public GUISiparis()
    {
      kontrolor = new KontrolorSiparis();
      olayDinleyici = new OlayDinleyicisi();
      pencereHazirla ();
      menuHazirla ();
      panelHazirla ();
      v_pencere.setVisible (true);
    }

    public GUISiparis(KontrolorSiparis p_kontrolor)
    {
      kontrolor = p_kontrolor;
      olayDinleyici = new OlayDinleyicisi();
      pencereHazirla ();
      menuHazirla ();
      panelHazirla ();
      v_pencere.setVisible (true);
    }

    private void pencereHazirla ( )
    {
      v_pencere = new JFrame ("Siparis ve Odeme Islemleri Ekrani");
      v_pencere.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
      v_pencere.setSize(750, 450);
    }

    private void menuHazirla ( )
    {
        JMenuBar menuBar = new JMenuBar();
        
        JMenu m_IslemMenusu = new JMenu("Islemler");
        mi_Temizle = new JMenuItem("Ekrani Temizle");
        mi_Kapat   = new JMenuItem("Kapat");
        mi_Temizle.addActionListener(olayDinleyici);
        mi_Kapat.addActionListener(olayDinleyici);
        m_IslemMenusu.add(mi_Temizle);
        m_IslemMenusu.add(mi_Kapat);

        menuBar.add(m_IslemMenusu);
        v_pencere.setJMenuBar(menuBar);
    }

    public void panelHazirla ()
    {
      p_Panel   = new JPanel(new GridLayout(3, 1));
      p_Siparis = new JPanel();
      p_Urun    = new JPanel();
      p_Odeme   = new JPanel();

      l_SiparisNo     = new JLabel ("Siparis No :");
      t_SiparisNo     = new JTextField (6);
      l_SiparisTarihi = new JLabel ("Tarih :");
      t_SiparisTarihi = new JTextField (9);
      b_SiparisOlustur = new JButton ("SIPARIS OLUSTUR");
      b_SiparisOlustur.addActionListener(olayDinleyici);

      p_Siparis.add(l_SiparisNo);
      p_Siparis.add(t_SiparisNo);
      p_Siparis.add(l_SiparisTarihi);
      p_Siparis.add(t_SiparisTarihi);
      p_Siparis.add(b_SiparisOlustur);

      l_UrunAdi = new JLabel ("Urun Adi :");
      t_UrunAdi = new JTextField (10);
      l_Fiyat   = new JLabel ("Birim Fiyat :");
      t_Fiyat   = new JTextField (6);
      l_Adet    = new JLabel ("Adet :");
      t_Adet    = new JTextField (4);
      b_UrunEkle = new JButton ("URUN EKLE");
      b_UrunEkle.addActionListener(olayDinleyici);

      p_Urun.add(l_UrunAdi);
      p_Urun.add(t_UrunAdi);
      p_Urun.add(l_Fiyat);
      p_Urun.add(t_Fiyat);
      p_Urun.add(l_Adet);
      p_Urun.add(t_Adet);
      p_Urun.add(b_UrunEkle);

      l_OdemeNo     = new JLabel ("Odeme No :");
      t_OdemeNo     = new JTextField (6);
      l_OdemeTarihi = new JLabel ("Tarih :");
      t_OdemeTarihi = new JTextField (9);
      b_OdemeYap    = new JButton ("ODEME YAP");
      b_Listele     = new JButton ("SIPARISLERI LISTELE");
      b_OdemeYap.addActionListener(olayDinleyici);
      b_Listele.addActionListener(olayDinleyici);

      p_Odeme.add(l_OdemeNo);
      p_Odeme.add(t_OdemeNo);
      p_Odeme.add(l_OdemeTarihi);
      p_Odeme.add(t_OdemeTarihi);
      p_Odeme.add(b_OdemeYap);
      p_Odeme.add(b_Listele);

      p_Panel.add(p_Siparis);
      p_Panel.add(p_Urun);
      p_Panel.add(p_Odeme);

      t_Sonuc = new JTextArea (12, 60);
      t_Sonuc.setEditable(false);

      v_pencere.add(p_Panel, BorderLayout.NORTH);
      v_pencere.add(new JScrollPane(t_Sonuc), BorderLayout.CENTER);
    }

    private void siparisOlustur()
    {
      try
      {
          int siparisNo = Integer.parseInt(t_SiparisNo.getText().trim());
          Siparis siparis = kontrolor.siparisOlustur(siparisNo, t_SiparisTarihi.getText().trim());

          if (siparis == null)
          {
              mesajGoster("Bu numarayla bir siparis zaten var.");
              return;
          }

          v_seciliSiparis = siparis;
          t_Sonuc.setText("Siparis olusturuldu. No: " + siparisNo + "\n");
      }
      catch (NumberFormatException e)
      {
          mesajGoster("Siparis no sayisal olmalidir.");
      }
    }

    private void urunEkle()
    {
      if (v_seciliSiparis == null)
      {
          mesajGoster("Once bir siparis olusturun.");
          return;
      }

      if (v_seciliSiparis.getSiparisDurumu().equals("Odendi"))
      {
          mesajGoster("Odemesi yapilmis siparise urun eklenemez.");
          return;
      }

      try
      {
          double fiyat = Double.parseDouble(t_Fiyat.getText().trim());
          int adet = 1;
          if (!t_Adet.getText().trim().isEmpty())
          {
              adet = Integer.parseInt(t_Adet.getText().trim());
          }

          boolean eklendi = kontrolor.sipariseUrunEkle(v_seciliSiparis, t_UrunAdi.getText(), fiyat, adet);

          if (!eklendi)
          {
              mesajGoster("Urun eklenemedi. Urun adi bos olamaz; fiyat ve adet 0'dan buyuk olmalidir.");
              return;
          }

          t_Sonuc.append(adet + " x " + t_UrunAdi.getText().trim() + " eklendi. Guncel toplam: "
                         + v_seciliSiparis.getToplamTutar() + " TL\n");
      }
      catch (NumberFormatException e)
      {
          mesajGoster("Fiyat ve adet sayisal olmalidir.");
      }
    }

    private void odemeYap()
    {
      if (v_seciliSiparis == null)
      {
          mesajGoster("Once bir siparis olusturun.");
          return;
      }

      if (v_seciliSiparis.getToplamTutar() <= 0)
      {
          mesajGoster("Siparis tutari 0 TL. Once urun ekleyin.");
          return;
      }

      try
      {
          int odemeNo = Integer.parseInt(t_OdemeNo.getText().trim());
          kontrolor.odemeIslemiYap(v_seciliSiparis, odemeNo, t_OdemeTarihi.getText().trim());

          t_Sonuc.append("Odeme tamamlandi. Siparis durumu: "
                         + v_seciliSiparis.getSiparisDurumu() + "\n");
      }
      catch (NumberFormatException e)
      {
          mesajGoster("Odeme no sayisal olmalidir.");
      }
    }

    private void siparisleriListele()
    {
      t_Sonuc.setText("Siparis Listesi:\n");

      for (Siparis s : kontrolor.getSiparisler())
      {
          String odemeNo = "-";
          if (s.getOdeme() != null)
          {
              odemeNo = "" + s.getOdeme().getOdemeNo();
          }

          t_Sonuc.append("Siparis No: " + s.getSiparisNo()
                         + " | Tarih: " + s.getSiparisTarihi()
                         + " | Durum: " + s.getSiparisDurumu()
                         + " | Tutar: " + s.getToplamTutar() + " TL"
                         + " | Odeme No: " + odemeNo + "\n");
      }
    }

    private void mesajGoster(String p_mesaj)
    {
      JOptionPane.showMessageDialog(v_pencere, p_mesaj, "Uyari", JOptionPane.WARNING_MESSAGE);
    }

    private class OlayDinleyicisi implements ActionListener
    {
       public void actionPerformed (ActionEvent event)
       {
         if (event.getSource() == b_SiparisOlustur)
         {
             siparisOlustur();
         }
         else if (event.getSource() == b_UrunEkle)
         {
             urunEkle();
         }
         else if (event.getSource() == b_OdemeYap)
         {
             odemeYap();
         }
         else if (event.getSource() == b_Listele)
         {
             siparisleriListele();
         }
         else if (event.getSource() == mi_Temizle)
         {
             t_Sonuc.setText("");
         }
         else if (event.getSource() == mi_Kapat)
         {
             v_pencere.dispose();
         }
       }
    }

}// GUI class