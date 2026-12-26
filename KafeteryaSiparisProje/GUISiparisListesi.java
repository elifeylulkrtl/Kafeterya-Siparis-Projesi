import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.ArrayList;

public class GUISiparisListesi
{
    private JFrame v_pencere; 
    private JPanel p_Panel;   
    private JPanel p_Kullanici, p_Siparis, p_Liste; 

    private JTextField t_KullaniciNo, t_AdSoyad;
    private JTextField t_SiparisNo, t_SiparisTarihi, t_UrunAdi, t_Fiyat, t_Adet;
    private JTextField t_ListeNo, t_ListeTarihi;
    private JTextArea  t_Sonuc;
    private JComboBox<String> c_KullaniciTuru;

    private JLabel l_KullaniciNo, l_AdSoyad, l_KullaniciTuru;
    private JLabel l_SiparisNo, l_SiparisTarihi, l_UrunAdi, l_Fiyat, l_Adet;
    private JLabel l_ListeNo, l_ListeTarihi;

    private JButton b_Kullanici, b_SiparisEkle, b_KullaniciSiparisleri;
    private JButton b_Liste, b_Aktar, b_Goster;

    private JMenuItem mi_Temizle, mi_Kapat;

    private OlayDinleyicisi olayDinleyici;   
    private KontrolorSiparisListesi kontrolor; 
    private Kullanici v_seciliKullanici;       
    private SiparisListesi v_seciliListe;      

    public static void main(String[] args)
    {
        new GUISiparisListesi();
    }

    public GUISiparisListesi()
    {
      kontrolor = new KontrolorSiparisListesi();
      olayDinleyici = new OlayDinleyicisi();
      pencereHazirla ();
      menuHazirla ();
      panelHazirla ();
      v_pencere.setVisible (true);
    }

    public GUISiparisListesi(KontrolorSiparisListesi p_kontrolor)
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
      v_pencere = new JFrame ("Kullanici ve Siparis Listesi Islemleri Ekrani");
      v_pencere.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
      v_pencere.setSize(950, 450);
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
      p_Panel     = new JPanel(new GridLayout(3, 1));
      p_Kullanici = new JPanel();
      p_Siparis   = new JPanel();
      p_Liste     = new JPanel();

      l_KullaniciNo   = new JLabel ("Kullanici No :");
      t_KullaniciNo   = new JTextField (5);
      l_AdSoyad       = new JLabel ("Ad Soyad :");
      t_AdSoyad       = new JTextField (12);
      l_KullaniciTuru = new JLabel ("Tur :");
      c_KullaniciTuru = new JComboBox<String> ();
      c_KullaniciTuru.addItem("Ogrenci");
      c_KullaniciTuru.addItem("Personel");
      b_Kullanici     = new JButton ("KULLANICI OLUSTUR / SEC");
      b_Kullanici.addActionListener(olayDinleyici);

      p_Kullanici.add(l_KullaniciNo);
      p_Kullanici.add(t_KullaniciNo);
      p_Kullanici.add(l_AdSoyad);
      p_Kullanici.add(t_AdSoyad);
      p_Kullanici.add(l_KullaniciTuru);
      p_Kullanici.add(c_KullaniciTuru);
      p_Kullanici.add(b_Kullanici);

      l_SiparisNo     = new JLabel ("Siparis No :");
      t_SiparisNo     = new JTextField (5);
      l_SiparisTarihi = new JLabel ("Tarih :");
      t_SiparisTarihi = new JTextField (9);
      l_UrunAdi       = new JLabel ("Urun :");
      t_UrunAdi       = new JTextField (8);
      l_Fiyat         = new JLabel ("Fiyat :");
      t_Fiyat         = new JTextField (5);
      l_Adet          = new JLabel ("Adet :");
      t_Adet          = new JTextField (3);
      b_SiparisEkle          = new JButton ("SIPARIS EKLE");
      b_KullaniciSiparisleri = new JButton ("KULLANICININ SIPARISLERI");
      b_SiparisEkle.addActionListener(olayDinleyici);
      b_KullaniciSiparisleri.addActionListener(olayDinleyici);

      p_Siparis.add(l_SiparisNo);
      p_Siparis.add(t_SiparisNo);
      p_Siparis.add(l_SiparisTarihi);
      p_Siparis.add(t_SiparisTarihi);
      p_Siparis.add(l_UrunAdi);
      p_Siparis.add(t_UrunAdi);
      p_Siparis.add(l_Fiyat);
      p_Siparis.add(t_Fiyat);
      p_Siparis.add(l_Adet);
      p_Siparis.add(t_Adet);
      p_Siparis.add(b_SiparisEkle);
      p_Siparis.add(b_KullaniciSiparisleri);

      l_ListeNo     = new JLabel ("Liste No :");
      t_ListeNo     = new JTextField (5);
      l_ListeTarihi = new JLabel ("Tarih :");
      t_ListeTarihi = new JTextField (9);
      b_Liste       = new JButton ("LISTE OLUSTUR / SEC");
      b_Aktar       = new JButton ("SIPARISLERI LISTEYE AKTAR");
      b_Goster      = new JButton ("LISTEYI GOSTER");
      b_Liste.addActionListener(olayDinleyici);
      b_Aktar.addActionListener(olayDinleyici);
      b_Goster.addActionListener(olayDinleyici);

      p_Liste.add(l_ListeNo);
      p_Liste.add(t_ListeNo);
      p_Liste.add(l_ListeTarihi);
      p_Liste.add(t_ListeTarihi);
      p_Liste.add(b_Liste);
      p_Liste.add(b_Aktar);
      p_Liste.add(b_Goster);

      p_Panel.add(p_Kullanici);
      p_Panel.add(p_Siparis);
      p_Panel.add(p_Liste);

      t_Sonuc = new JTextArea (12, 70);
      t_Sonuc.setEditable(false);

      v_pencere.add(p_Panel, BorderLayout.NORTH);
      v_pencere.add(new JScrollPane(t_Sonuc), BorderLayout.CENTER);
    }

    private void kullaniciOlusturVeyaSec()
    {
      try
      {
          int kullaniciNo = Integer.parseInt(t_KullaniciNo.getText().trim());
          Kullanici kullanici = kontrolor.kullaniciBul(kullaniciNo);

          if (kullanici != null)
          {
              v_seciliKullanici = kullanici;
              t_Sonuc.setText("Kullanici secildi: " + kullanici + "\n");
              return;
         
        }

          kullanici = kontrolor.kullaniciOlustur(kullaniciNo, t_AdSoyad.getText(),
                                                 (String) c_KullaniciTuru.getSelectedItem());

          if (kullanici == null)
          {
              mesajGoster("Ad soyad bos olamaz.");
              return;
          }

          v_seciliKullanici = kullanici;
          t_Sonuc.setText("Kullanici olusturuldu: " + kullanici + "\n");
      }
      catch (NumberFormatException e)
      {
          mesajGoster("Kullanici no sayisal olmalidir.");
      }
    }

    private void siparisEkle()
    {
      if (v_seciliKullanici == null)
      {
          mesajGoster("Once bir kullanici olusturun veya secin.");
          return;
      }

      try
      {
          int siparisNo = Integer.parseInt(t_SiparisNo.getText().trim());
          double fiyat = Double.parseDouble(t_Fiyat.getText().trim());
          int adet = 1;
          if (!t_Adet.getText().trim().isEmpty())
          {
              adet = Integer.parseInt(t_Adet.getText().trim());
          }

          Siparis siparis = kontrolor.kullaniciyaSiparisEkle(v_seciliKullanici, siparisNo,
                            t_SiparisTarihi.getText().trim(), t_UrunAdi.getText(), fiyat, adet);

          if (siparis == null)
          {
              mesajGoster("Siparis eklenemedi. Urun adi bos olamaz; fiyat ve adet 0'dan buyuk olmalidir.");
              return;
          }

          t_Sonuc.append("Siparis " + siparisNo + " -> " + v_seciliKullanici.getAdSoyad()
                         + " (" + adet + " x " + t_UrunAdi.getText().trim() + " = "
                         + siparis.getToplamTutar() + " TL)\n");
      }
      catch (NumberFormatException e)
      {
          mesajGoster("Siparis no, fiyat ve adet sayisal olmalidir.");
      }
    }

    private void kullaniciSiparisleriniGoster()
    {
      if (v_seciliKullanici == null)
      {
          mesajGoster("Once bir kullanici olusturun veya secin.");
          return;
      }

      t_Sonuc.setText("Kullanici: " + v_seciliKullanici + "\n");
      siparisleriYaz(v_seciliKullanici.getSiparisler());
    }

    private void listeOlusturVeyaSec()
    {
      try
      {
          int listeNo = Integer.parseInt(t_ListeNo.getText().trim());
          SiparisListesi liste = kontrolor.siparisListesiBul(listeNo);

          if (liste != null)
          {
              v_seciliListe = liste;
              t_Sonuc.setText("Siparis listesi secildi. No: " + listeNo + "\n");
              return;
          }

          liste = kontrolor.siparisListesiOlustur(listeNo, t_ListeTarihi.getText());

          if (liste == null)
          {
              mesajGoster("Liste tarihi bos olamaz.");
              return;
          }

          v_seciliListe = liste;
          t_Sonuc.setText("Siparis listesi olusturuldu. No: " + listeNo + "\n");
      }
      catch (NumberFormatException e)
      {
          mesajGoster("Liste no sayisal olmalidir.");
      }
    }

    private void siparisleriListeyeAktar()
    {
      if (v_seciliKullanici == null || v_seciliListe == null)
      {
          mesajGoster("Once bir kullanici ve bir siparis listesi secin.");
          return;
      }

      int eklenen = kontrolor.listeyeSiparisEkle(v_seciliListe, v_seciliKullanici);
      t_Sonuc.append(v_seciliKullanici.getAdSoyad() + " kullanicisinin " + eklenen
                     + " siparisi listeye aktarildi.\n");
    }

    private void listeyiGoster()
    {
      if (v_seciliListe == null)
      {
          mesajGoster("Once bir siparis listesi olusturun veya secin.");
          return;
      }

      t_Sonuc.setText("Liste No: " + v_seciliListe.getListeNo()
                      + " | Tarih: " + v_seciliListe.getOlusturulmaTarihi()
                      + " | Siparis Sayisi: " + v_seciliListe.getSiparisSayisi() + "\n");
      siparisleriYaz(v_seciliListe.getSiparisler());
      t_Sonuc.append("Liste Toplam Tutari: " + kontrolor.listeToplamTutari(v_seciliListe) + " TL\n");
    }

    private void siparisleriYaz(ArrayList<Siparis> p_siparisler)
    {
      if (p_siparisler.isEmpty())
      {
          t_Sonuc.append("Siparis bulunmuyor.\n");
          return;
      }

      for (Siparis s : p_siparisler)
      {
          t_Sonuc.append("Siparis No: " + s.getSiparisNo()
                         + " | Tarih: " + s.getSiparisTarihi()
                         + " | Durum: " + s.getSiparisDurumu()
                         + " | Tutar: " + s.getToplamTutar() + " TL\n");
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
         if (event.getSource() == b_Kullanici)
         {
             kullaniciOlusturVeyaSec();
         }
         else if (event.getSource() == b_SiparisEkle)
         {
             siparisEkle();
         }
         else if (event.getSource() == b_KullaniciSiparisleri)
         {
             kullaniciSiparisleriniGoster();
         }
         else if (event.getSource() == b_Liste)
         {
             listeOlusturVeyaSec();
         }
         else if (event.getSource() == b_Aktar)
         {
             siparisleriListeyeAktar();
         }
         else if (event.getSource() == b_Goster)
         {
             listeyiGoster();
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

}