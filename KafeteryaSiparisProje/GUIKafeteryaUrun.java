import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.ArrayList;

public class GUIKafeteryaUrun
{
    private JFrame v_pencere; 
    private JPanel p_Panel;   
    private JPanel p_Kafeterya, p_Urun, p_Sorgu;

    private JTextField t_KafeteryaAdi, t_Konum;
    private JTextField t_UrunNo, t_UrunAdi, t_Kategori, t_Fiyat, t_Stok, t_Tarih;
    private JTextField t_SorguTarihi;
    private JTextArea  t_Sonuc;

    private JLabel l_KafeteryaAdi, l_Konum;
    private JLabel l_UrunNo, l_UrunAdi, l_Kategori, l_Fiyat, l_Stok, l_Tarih;
    private JLabel l_SorguTarihi;

    private JButton b_KafeteryaOlustur, b_UrunEkle, b_Sorgula, b_Listele;
    private JCheckBox c_Stoktakiler;

    private JMenuItem mi_Temizle, mi_Kapat;

    private OlayDinleyicisi olayDinleyici;     
    private KontrolorKafeteryaUrun kontrolor; 
    private Kafeterya v_seciliKafeterya;       

    public static void main(String[] args)
    {
        new GUIKafeteryaUrun();
    }

    public GUIKafeteryaUrun()
    {
      kontrolor = new KontrolorKafeteryaUrun();
      olayDinleyici = new OlayDinleyicisi();
      pencereHazirla ();
      menuHazirla ();
      panelHazirla ();
      v_pencere.setVisible (true);
    }

    
    public GUIKafeteryaUrun(KontrolorKafeteryaUrun p_kontrolor)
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
      v_pencere = new JFrame ("Kafeterya ve Urun Islemleri Ekrani");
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
      p_Kafeterya = new JPanel();
      p_Urun      = new JPanel();
      p_Sorgu     = new JPanel();

      l_KafeteryaAdi = new JLabel ("Kafeterya Adi :");
      t_KafeteryaAdi = new JTextField (12);
      l_Konum        = new JLabel ("Konum :");
      t_Konum        = new JTextField (12);
      b_KafeteryaOlustur = new JButton ("KAFETERYA OLUSTUR");
      b_KafeteryaOlustur.addActionListener(olayDinleyici);

      p_Kafeterya.add(l_KafeteryaAdi);
      p_Kafeterya.add(t_KafeteryaAdi);
      p_Kafeterya.add(l_Konum);
      p_Kafeterya.add(t_Konum);
      p_Kafeterya.add(b_KafeteryaOlustur);

      l_UrunNo   = new JLabel ("No :");
      t_UrunNo   = new JTextField (4);
      l_UrunAdi  = new JLabel ("Adi :");
      t_UrunAdi  = new JTextField (8);
      l_Kategori = new JLabel ("Kategori :");
      t_Kategori = new JTextField (7);
      l_Fiyat    = new JLabel ("Fiyat :");
      t_Fiyat    = new JTextField (5);
      l_Stok     = new JLabel ("Stok :");
      t_Stok     = new JTextField (4);
      l_Tarih    = new JLabel ("Tarih :");
      t_Tarih    = new JTextField (9);
      b_UrunEkle = new JButton ("URUN EKLE");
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
      p_Urun.add(l_Tarih);
      p_Urun.add(t_Tarih);
      p_Urun.add(b_UrunEkle);

      l_SorguTarihi = new JLabel ("Sorgu Tarihi :");
      t_SorguTarihi = new JTextField (9);
      c_Stoktakiler = new JCheckBox ("Sadece stokta olanlar");
      b_Sorgula     = new JButton ("TARIHE GORE SORGULA");
      b_Listele     = new JButton ("TUM URUNLERI LISTELE");
      b_Sorgula.addActionListener(olayDinleyici);
      b_Listele.addActionListener(olayDinleyici);

      p_Sorgu.add(l_SorguTarihi);
      p_Sorgu.add(t_SorguTarihi);
      p_Sorgu.add(c_Stoktakiler);
      p_Sorgu.add(b_Sorgula);
      p_Sorgu.add(b_Listele);

      p_Panel.add(p_Kafeterya);
      p_Panel.add(p_Urun);
      p_Panel.add(p_Sorgu);

      t_Sonuc = new JTextArea (12, 70);
      t_Sonuc.setEditable(false);

      v_pencere.add(p_Panel, BorderLayout.NORTH);
      v_pencere.add(new JScrollPane(t_Sonuc), BorderLayout.CENTER);
    }

    private void kafeteryaOlustur()
    {
      Kafeterya kafeterya = kontrolor.kafeteryaOlustur(t_KafeteryaAdi.getText(), t_Konum.getText());

      if (kafeterya == null)
      {
          mesajGoster("Kafeterya adi bos olamaz.");
          return;
      }

      v_seciliKafeterya = kafeterya;
      t_Sonuc.setText("Kafeterya olusturuldu: " + kafeterya.getKafeteryaAdi()
                      + " (" + kafeterya.getKonum() + ")\n");
    }

    private void urunEkle()
    {
      if (v_seciliKafeterya == null)
      {
          mesajGoster("Once bir kafeterya olusturun.");
          return;
      }

      try
      {
          int urunNo = Integer.parseInt(t_UrunNo.getText().trim());
          int stok = Integer.parseInt(t_Stok.getText().trim());
          double fiyat = Double.parseDouble(t_Fiyat.getText().trim());

          if (fiyat <= 0)
          {
              mesajGoster("Fiyat 0'dan buyuk olmalidir.");
              return;
          }

          kontrolor.urunEkle(v_seciliKafeterya, urunNo, t_UrunAdi.getText().trim(),
                             t_Kategori.getText().trim(), fiyat, stok, t_Tarih.getText().trim());

          t_Sonuc.append("Urun eklendi: " + t_UrunAdi.getText().trim()
                         + " | Toplam urun: " + v_seciliKafeterya.getUrunSayisi() + "\n");
      }
      catch (NumberFormatException e)
      {
          mesajGoster("Urun no, fiyat ve stok sayisal olmalidir.");
      }
    }

    private void urunSorgula()
    {
      if (v_seciliKafeterya == null)
      {
          mesajGoster("Once bir kafeterya olusturun.");
          return;
      }

      ArrayList<Urun> sonuc = kontrolor.urunSorgula(v_seciliKafeterya,
                              t_SorguTarihi.getText(), c_Stoktakiler.isSelected());

      t_Sonuc.setText(t_SorguTarihi.getText().trim() + " tarihli urunler ("
                      + sonuc.size() + " adet):\n");
      urunleriYaz(sonuc);
    }

    private void urunleriListele()
    {
      if (v_seciliKafeterya == null)
      {
          mesajGoster("Once bir kafeterya olusturun.");
          return;
      }

      t_Sonuc.setText("Kafeterya: " + v_seciliKafeterya.getKafeteryaAdi()
                      + " | Konum: " + v_seciliKafeterya.getKonum() + "\n");
      urunleriYaz(v_seciliKafeterya.getUrunler());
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
         if (event.getSource() == b_KafeteryaOlustur)
         {
             kafeteryaOlustur();
         }
         else if (event.getSource() == b_UrunEkle)
         {
             urunEkle();
         }
         else if (event.getSource() == b_Sorgula)
         {
             urunSorgula();
         }
         else if (event.getSource() == b_Listele)
         {
             urunleriListele();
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