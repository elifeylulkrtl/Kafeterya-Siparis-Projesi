import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.ArrayList;

public class GUIUrunListesi
{
    private JFrame v_pencere;
    private JPanel p_Panel;  
    private JPanel p_Yonetici, p_Liste, p_Urun, p_Sorgu, p_Siparis; 

    private JTextField t_YoneticiNo, t_Ad, t_Soyad, t_Yetki, t_Eposta;
    private JTextField t_ListeNo, t_ListeTarihi;
    private JTextField t_UrunNo, t_UrunAdi, t_Kategori, t_Fiyat, t_Stok, t_UrunTarihi;
    private JTextField t_SorguTarihi, t_SorguKategori;
    private JTextField t_SiparisNo, t_SiparisTarihi, t_SiparisUrunNo, t_SiparisAdet;
    private JTextArea  t_Sonuc;

    private JLabel l_YoneticiNo, l_Ad, l_Soyad, l_Yetki, l_Eposta;
    private JLabel l_ListeNo, l_ListeTarihi;
    private JLabel l_UrunNo, l_UrunAdi, l_Kategori, l_Fiyat, l_Stok, l_UrunTarihi;
    private JLabel l_SorguTarihi, l_SorguKategori;
    private JLabel l_SiparisNo, l_SiparisTarihi, l_SiparisUrunNo, l_SiparisAdet;

    private JButton b_Yonetici, b_Liste, b_UrunEkle, b_Sorgula, b_Goster;
    private JButton b_SiparisKaydet, b_Rapor, b_RaporKaydet;

    private JMenuItem mi_Temizle, mi_Kapat;

    private OlayDinleyicisi olayDinleyici;  
    private KontrolorUrunListesi kontrolor;  
    private KafeteryaYoneticisi v_seciliYonetici; 
    private UrunListesi v_seciliListe;           

    public static void main(String[] args)
    {
        new GUIUrunListesi();
    }

    public GUIUrunListesi()
    {
      kontrolor = new KontrolorUrunListesi();
      olayDinleyici = new OlayDinleyicisi();
      pencereHazirla ();
      menuHazirla ();
      panelHazirla ();
      v_pencere.setVisible (true);
    }

    public GUIUrunListesi(KontrolorUrunListesi p_kontrolor)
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
      v_pencere = new JFrame ("Kafeterya Yoneticisi ve Urun Listesi Islemleri Ekrani");
      v_pencere.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
      v_pencere.setSize(1050, 550);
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
      p_Panel    = new JPanel(new GridLayout(5, 1));
      p_Yonetici = new JPanel();
      p_Liste    = new JPanel();
      p_Urun     = new JPanel();
      p_Sorgu    = new JPanel();
      p_Siparis  = new JPanel();

      l_YoneticiNo = new JLabel ("Yonetici No :");
      t_YoneticiNo = new JTextField (4);
      l_Ad         = new JLabel ("Ad :");
      t_Ad         = new JTextField (8);
      l_Soyad      = new JLabel ("Soyad :");
      t_Soyad      = new JTextField (8);
      l_Yetki      = new JLabel ("Yetki :");
      t_Yetki      = new JTextField (6);
      l_Eposta     = new JLabel ("E-posta :");
      t_Eposta     = new JTextField (12);
      b_Yonetici   = new JButton ("YONETICI OLUSTUR / SEC");
      b_Yonetici.addActionListener(olayDinleyici);

      p_Yonetici.add(l_YoneticiNo);
      p_Yonetici.add(t_YoneticiNo);
      p_Yonetici.add(l_Ad);
      p_Yonetici.add(t_Ad);
      p_Yonetici.add(l_Soyad);
      p_Yonetici.add(t_Soyad);
      p_Yonetici.add(l_Yetki);
      p_Yonetici.add(t_Yetki);
      p_Yonetici.add(l_Eposta);
      p_Yonetici.add(t_Eposta);
      p_Yonetici.add(b_Yonetici);

      l_ListeNo     = new JLabel ("Liste No :");
      t_ListeNo     = new JTextField (5);
      l_ListeTarihi = new JLabel ("Liste Tarihi :");
      t_ListeTarihi = new JTextField (9);
      b_Liste       = new JButton ("LISTE OLUSTUR / SEC");
      b_Liste.addActionListener(olayDinleyici);

      p_Liste.add(l_ListeNo);
      p_Liste.add(t_ListeNo);
      p_Liste.add(l_ListeTarihi);
      p_Liste.add(t_ListeTarihi);
      p_Liste.add(b_Liste);

      l_UrunNo     = new JLabel ("Urun No :");
      t_UrunNo     = new JTextField (4);
      l_UrunAdi    = new JLabel ("Adi :");
      t_UrunAdi    = new JTextField (8);
      l_Kategori   = new JLabel ("Kategori :");
      t_Kategori   = new JTextField (7);
      l_Fiyat      = new JLabel ("Fiyat :");
      t_Fiyat      = new JTextField (5);
      l_Stok       = new JLabel ("Stok :");
      t_Stok       = new JTextField (4);
      l_UrunTarihi = new JLabel ("Tarih :");
      t_UrunTarihi = new JTextField (9);
      b_UrunEkle   = new JButton ("URUN EKLE");
      b_UrunEkle.addActionListener(olayDinleyici);

      p_Urun.add(l_UrunNo);
      p_Urun.add(t_UrunNo);
      p_Urun.add(l_UrunAdi);
      p_Urun.add(t_UrunAdi);
      p_Urun.add(l_Kategori);
      p_Urun.add(t_Kategori);
      p_Urun.add(l_Fiyat);
      p_Urun.add(t_Fiyat);
      p_Urun.add(l_Stok);
      p_Urun.add(t_Stok);
      p_Urun.add(l_UrunTarihi);
      p_Urun.add(t_UrunTarihi);
      p_Urun.add(b_UrunEkle);

      l_SorguTarihi   = new JLabel ("Sorgu Tarihi :");
      t_SorguTarihi   = new JTextField (9);
      l_SorguKategori = new JLabel ("Kategori (istege bagli) :");
      t_SorguKategori = new JTextField (8);
      b_Sorgula       = new JButton ("SORGULA");
      b_Goster        = new JButton ("LISTEYI GOSTER");
      b_Sorgula.addActionListener(olayDinleyici);
      b_Goster.addActionListener(olayDinleyici);

      p_Sorgu.add(l_SorguTarihi);
      p_Sorgu.add(t_SorguTarihi);
      p_Sorgu.add(l_SorguKategori);
      p_Sorgu.add(t_SorguKategori);
      p_Sorgu.add(b_Sorgula);
      p_Sorgu.add(b_Goster);

      l_SiparisNo     = new JLabel ("Siparis No :");
      t_SiparisNo     = new JTextField (5);
      l_SiparisTarihi = new JLabel ("Tarih :");
      t_SiparisTarihi = new JTextField (9);
      l_SiparisUrunNo = new JLabel ("Urun No :");
      t_SiparisUrunNo = new JTextField (4);
      l_SiparisAdet   = new JLabel ("Adet :");
      t_SiparisAdet   = new JTextField (3);
      b_SiparisKaydet = new JButton ("SIPARISI KAYDET");
      b_Rapor         = new JButton ("SIPARIS RAPORU");
      b_RaporKaydet   = new JButton ("RAPORU DOSYAYA KAYDET");
      b_SiparisKaydet.addActionListener(olayDinleyici);
      b_Rapor.addActionListener(olayDinleyici);
      b_RaporKaydet.addActionListener(olayDinleyici);

      p_Siparis.add(l_SiparisNo);
      p_Siparis.add(t_SiparisNo);
      p_Siparis.add(l_SiparisTarihi);
      p_Siparis.add(t_SiparisTarihi);
      p_Siparis.add(l_SiparisUrunNo);
      p_Siparis.add(t_SiparisUrunNo);
      p_Siparis.add(l_SiparisAdet);
      p_Siparis.add(t_SiparisAdet);
      p_Siparis.add(b_SiparisKaydet);
      p_Siparis.add(b_Rapor);
      p_Siparis.add(b_RaporKaydet);

      p_Panel.add(p_Yonetici);
      p_Panel.add(p_Liste);
      p_Panel.add(p_Urun);
      p_Panel.add(p_Sorgu);
      p_Panel.add(p_Siparis);

      t_Sonuc = new JTextArea (12, 70);
      t_Sonuc.setEditable(false);

      v_pencere.add(p_Panel, BorderLayout.NORTH);
      v_pencere.add(new JScrollPane(t_Sonuc), BorderLayout.CENTER);
    }

    private void yoneticiOlusturVeyaSec()
    {
      try
      {
          int yoneticiNo = Integer.parseInt(t_YoneticiNo.getText().trim());
          KafeteryaYoneticisi yonetici = kontrolor.yoneticiBul(yoneticiNo);

          if (yonetici != null)
          {
              v_seciliYonetici = yonetici;
              t_Sonuc.setText("Yonetici secildi: " + yonetici + "\n");
              return;
          }

          yonetici = kontrolor.yoneticiOlustur(yoneticiNo, t_Ad.getText(), t_Soyad.getText(),
                                               t_Yetki.getText().trim(), t_Eposta.getText().trim());

          if (yonetici == null)
          {
              mesajGoster("Ad ve soyad bos olamaz.");
              return;
          }

          v_seciliYonetici = yonetici;
          t_Sonuc.setText("Yonetici olusturuldu: " + yonetici + "\n");
      }
      catch (NumberFormatException e)
      {
          mesajGoster("Yonetici no sayisal olmalidir.");
      }
    }

    private void listeOlusturVeyaSec()
    {
      if (v_seciliYonetici == null)
      {
          mesajGoster("Urun listesini sadece kafeterya yoneticisi olusturabilir. Once yonetici secin.");
          return;
      }

      try
      {
          int listeNo = Integer.parseInt(t_ListeNo.getText().trim());
          UrunListesi liste = kontrolor.urunListesiBul(listeNo);

          if (liste != null)
          {
              v_seciliListe = liste;
              t_Sonuc.setText("Urun listesi secildi. No: " + listeNo + "\n");
              return;
          }

          liste = kontrolor.urunListesiOlustur(v_seciliYonetici, listeNo, t_ListeTarihi.getText());

          if (liste == null)
          {
              mesajGoster("Liste tarihi bos olamaz.");
              return;
          }

          v_seciliListe = liste;
          t_Sonuc.setText("Urun listesi olusturuldu. No: " + listeNo + "\n");
      }
      catch (NumberFormatException e)
      {
          mesajGoster("Liste no sayisal olmalidir.");
      }
    }

    private void urunEkle()
    {
      if (v_seciliYonetici == null || v_seciliListe == null)
      {
          mesajGoster("Once bir yonetici ve bir urun listesi secin.");
          return;
      }

      try
      {
          int urunNo = Integer.parseInt(t_UrunNo.getText().trim());
          int stok = Integer.parseInt(t_Stok.getText().trim());
          double fiyat = Double.parseDouble(t_Fiyat.getText().trim());

          boolean eklendi = kontrolor.listeyeUrunEkle(v_seciliYonetici, v_seciliListe, urunNo,
                            t_UrunAdi.getText(), t_Kategori.getText().trim(), fiyat,
                            stok, t_UrunTarihi.getText().trim());

          if (!eklendi)
          {
              mesajGoster("Urun eklenemedi. Urun adi bos, fiyat 0 olabilir veya bu urun no listede zaten var.");
              return;
          }

          t_Sonuc.append("Urun eklendi: " + t_UrunAdi.getText().trim()
                         + " | Listedeki urun sayisi: " + v_seciliListe.getUrunSayisi() + "\n");
      }
      catch (NumberFormatException e)
      {
          mesajGoster("Urun no, fiyat ve stok sayisal olmalidir.");
      }
    }

    private void urunSorgula()
    {
      if (v_seciliListe == null)
      {
          mesajGoster("Once bir urun listesi secin.");
          return;
      }

      ArrayList<Urun> sonuc;

      if (t_SorguKategori.getText().trim().isEmpty())
      {
          sonuc = kontrolor.urunSorgula(v_seciliListe, t_SorguTarihi.getText());
      }
      else
      {
          sonuc = kontrolor.urunSorgula(v_seciliListe, t_SorguTarihi.getText(), t_SorguKategori.getText());
      }

      t_Sonuc.setText("Sorgu sonucu (" + sonuc.size() + " urun):\n");
      urunleriYaz(sonuc);
    }

    private void listeyiGoster()
    {
      if (v_seciliListe == null)
      {
          mesajGoster("Once bir urun listesi secin.");
          return;
      }

      t_Sonuc.setText("Liste No: " + v_seciliListe.getListeNo()
                      + " | Tarih: " + v_seciliListe.getListeTarihi()
                      + " | Urun Sayisi: " + v_seciliListe.getUrunSayisi() + "\n");
      urunleriYaz(v_seciliListe.getUrunler());
    }

    private void siparisKaydet()
    {
      if (v_seciliYonetici == null || v_seciliListe == null)
      {
          mesajGoster("Once bir yonetici ve bir urun listesi secin.");
          return;
      }

      try
      {
          int siparisNo = Integer.parseInt(t_SiparisNo.getText().trim());
          int urunNo = Integer.parseInt(t_SiparisUrunNo.getText().trim());
          int adet = 1;
          if (!t_SiparisAdet.getText().trim().isEmpty())
          {
              adet = Integer.parseInt(t_SiparisAdet.getText().trim());
          }

          Siparis siparis = kontrolor.yoneticiyeSiparisKaydet(v_seciliYonetici, v_seciliListe,
                            siparisNo, t_SiparisTarihi.getText().trim(), urunNo, adet);

          if (siparis == null)
          {
              mesajGoster("Siparis kaydedilemedi. Urun listede yok, stok yetersiz veya siparis no zaten kayitli.");
              return;
          }

          t_Sonuc.append("Siparis " + siparisNo + " kaydedildi. Tutar: "
                         + siparis.getToplamTutar() + " TL\n");
      }
      catch (NumberFormatException e)
      {
          mesajGoster("Siparis no, urun no ve adet sayisal olmalidir.");
      }
    }

    private void siparisRaporuGoster()
    {
      if (v_seciliYonetici == null)
      {
          mesajGoster("Once bir yonetici secin.");
          return;
      }

      t_Sonuc.setText(kontrolor.siparisRaporuOlustur(v_seciliYonetici));
    }

    private void siparisRaporuKaydet()
    {
      if (v_seciliYonetici == null)
      {
          mesajGoster("Once bir yonetici secin.");
          return;
      }

      String dosyaAdi = "SiparisRaporu_" + v_seciliYonetici.getYoneticiNo() + ".txt";

      if (kontrolor.siparisRaporuKaydet(v_seciliYonetici, dosyaAdi))
      {
          t_Sonuc.setText(kontrolor.siparisRaporuOlustur(v_seciliYonetici));
          t_Sonuc.append("\nRapor dosyaya kaydedildi: " + dosyaAdi + "\n");
      }
      else
      {
          mesajGoster("Rapor dosyaya kaydedilemedi.");
      }
    }

    private void urunleriYaz(ArrayList<Urun> p_urunler)
    {
      if (p_urunler.isEmpty())
      {
          t_Sonuc.append("Urun bulunamadi.\n");
          return;
      }

      for (Urun urun : p_urunler)
      {
          String durum = "Tukendi";
          if (urun.isStokDurumu())
          {
              durum = "Mevcut";
          }

          t_Sonuc.append("No: " + urun.getUrunNo()
                         + " | Adi: " + urun.getUrunAdi()
                         + " | Kategori: " + urun.getKategori()
                         + " | Fiyat: " + urun.getFiyat() + " TL"
                         + " | Stok: " + urun.getStok()
                         + " | Durum: " + durum
                         + " | Tarih: " + urun.getTarih() + "\n");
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
         if (event.getSource() == b_Yonetici)
         {
             yoneticiOlusturVeyaSec();
         }
         else if (event.getSource() == b_Liste)
         {
             listeOlusturVeyaSec();
         }
         else if (event.getSource() == b_UrunEkle)
         {
             urunEkle();
         }
         else if (event.getSource() == b_Sorgula)
         {
             urunSorgula();
         }
         else if (event.getSource() == b_Goster)
         {
             listeyiGoster();
         }
         else if (event.getSource() == b_SiparisKaydet)
         {
             siparisKaydet();
         }
         else if (event.getSource() == b_Rapor)
         {
             siparisRaporuGoster();
         }
         else if (event.getSource() == b_RaporKaydet)
         {
             siparisRaporuKaydet();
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