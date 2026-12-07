import java.awt.Color;
import java.awt.Font;
import java.util.HashMap;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class KamusMini extends JFrame {
    private HashMap<String, String> kamus;
    private JTextField txtKata;
    private JTextField txtTerjemahan;
    private JButton btnTerjemahkan;

    public KamusMini() {
        inisialisasiDataKamus();
        inisialisasiGUI();
    }

    private void inisialisasiDataKamus() {
        kamus = new HashMap<>();

        kamus.put("apple", "apel");
        kamus.put("book", "buku");
        kamus.put("cat", "kucing");
        kamus.put("dog", "anjing");
        kamus.put("water", "air");
        kamus.put("fire", "api");
        kamus.put("earth", "bumi");
        kamus.put("wind", "angin");
        kamus.put("sun", "matahari");
        kamus.put("moon", "bulan");

        kamus.put("star", "bintang");
        kamus.put("sky", "langit");
        kamus.put("tree", "pohon");
        kamus.put("flower", "bunga");
        kamus.put("mountain", "gunung");
        kamus.put("river", "sungai");
        kamus.put("sea", "laut");
        kamus.put("rain", "hujan");
        kamus.put("cloud", "awan");
        kamus.put("stone", "batu");

        kamus.put("house", "rumah");
        kamus.put("door", "pintu");
        kamus.put("window", "jendela");
        kamus.put("table", "meja");
        kamus.put("chair", "kursi");
        kamus.put("bed", "tempat tidur");
        kamus.put("lamp", "lampu");
        kamus.put("clock", "jam");
        kamus.put("key", "kunci");
        kamus.put("bag", "tas");

        kamus.put("pen", "pulpen");
        kamus.put("pencil", "pensil");
        kamus.put("paper", "kertas");
        kamus.put("school", "sekolah");
        kamus.put("university", "universitas");
        kamus.put("student", "mahasiswa");
        kamus.put("teacher", "guru");
        kamus.put("computer", "komputer");
        kamus.put("keyboard", "papan ketik");
        kamus.put("screen", "layar");

        kamus.put("network", "jaringan");
        kamus.put("data", "data");
        kamus.put("code", "kode");
        kamus.put("program", "program");
        kamus.put("algorithm", "algoritma");
        kamus.put("memory", "memori");
        kamus.put("file", "berkas");
        kamus.put("folder", "map");
        kamus.put("search", "cari");
        kamus.put("dictionary", "kamus");

        kamus.put("food", "makanan");
        kamus.put("drink", "minuman");
        kamus.put("rice", "nasi");
        kamus.put("bread", "roti");
        kamus.put("milk", "susu");
        kamus.put("coffee", "kopi");
        kamus.put("tea", "teh");
        kamus.put("sugar", "gula");
        kamus.put("salt", "garam");
        kamus.put("egg", "telur");

        kamus.put("friend", "teman");
        kamus.put("family", "keluarga");
        kamus.put("father", "ayah");
        kamus.put("mother", "ibu");
        kamus.put("brother", "saudara laki-laki");
        kamus.put("sister", "saudara perempuan");
        kamus.put("child", "anak");
        kamus.put("man", "pria");
        kamus.put("woman", "wanita");
        kamus.put("people", "orang-orang");

        kamus.put("eat", "makan");
        kamus.put("sleep", "tidur");
        kamus.put("walk", "berjalan");
        kamus.put("run", "berlari");
        kamus.put("read", "membaca");
        kamus.put("write", "menulis");
        kamus.put("learn", "belajar");
        kamus.put("work", "bekerja");
        kamus.put("speak", "berbicara");
        kamus.put("listen", "mendengarkan");

        kamus.put("open", "buka");
        kamus.put("close", "tutup");
        kamus.put("buy", "beli");
        kamus.put("sell", "jual");
        kamus.put("give", "memberi");
        kamus.put("take", "mengambil");
        kamus.put("see", "melihat");
        kamus.put("think", "berpikir");
        kamus.put("help", "membantu");
        kamus.put("love", "cinta");

        kamus.put("big", "besar");
        kamus.put("small", "kecil");
        kamus.put("good", "baik");
        kamus.put("bad", "buruk");
        kamus.put("happy", "senang");
        kamus.put("sad", "sedih");
        kamus.put("fast", "cepat");
        kamus.put("slow", "lambat");
        kamus.put("hot", "panas");
        kamus.put("cold", "dingin");

        kamus.put("new", "baru");
        kamus.put("old", "lama");
        kamus.put("morning", "pagi");
        kamus.put("night", "malam");
        kamus.put("today", "hari ini");
        kamus.put("tomorrow", "besok");
        kamus.put("time", "waktu");
        kamus.put("world", "dunia");
        kamus.put("peace", "damai");
        kamus.put("future", "masa depan");
    }

    private void inisialisasiGUI() {
        setTitle("Kamus Mini");
        setSize(420, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        Color warnaLatar = new Color(198, 206, 219);
        Color warnaField = new Color(214, 221, 232);
        Color warnaTombol = new Color(128, 128, 128);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(warnaLatar);
        panel.setBorder(BorderFactory.createLineBorder(new Color(140, 152, 170), 2));

        JLabel lblJudul = new JLabel("Kamus Mini", SwingConstants.CENTER);
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblJudul.setForeground(Color.BLACK);
        lblJudul.setBounds(0, 30, 406, 40);
        panel.add(lblJudul);

        JLabel lblKata = new JLabel("Kata");
        lblKata.setFont(new Font("SansSerif", Font.PLAIN, 19));
        lblKata.setForeground(Color.BLACK);
        lblKata.setBounds(28, 118, 120, 35);
        panel.add(lblKata);

        txtKata = new JTextField();
        txtKata.setFont(new Font("SansSerif", Font.PLAIN, 16));
        txtKata.setBackground(warnaField);
        txtKata.setForeground(Color.BLACK);
        txtKata.setBounds(168, 118, 210, 36);
        txtKata.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 2),
                BorderFactory.createEmptyBorder(2, 8, 2, 8)
        ));
        txtKata.addActionListener(e -> terjemahkanKata());
        panel.add(txtKata);

        JLabel lblTerjemahan = new JLabel("Terjemahan");
        lblTerjemahan.setFont(new Font("SansSerif", Font.PLAIN, 19));
        lblTerjemahan.setForeground(Color.BLACK);
        lblTerjemahan.setBounds(28, 178, 120, 35);
        panel.add(lblTerjemahan);

        txtTerjemahan = new JTextField();
        txtTerjemahan.setFont(new Font("SansSerif", Font.PLAIN, 16));
        txtTerjemahan.setBackground(warnaField);
        txtTerjemahan.setForeground(Color.BLACK);
        txtTerjemahan.setEditable(false);
        txtTerjemahan.setBounds(168, 178, 210, 36);
        txtTerjemahan.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 2),
                BorderFactory.createEmptyBorder(2, 8, 2, 8)
        ));
        panel.add(txtTerjemahan);

        btnTerjemahkan = new JButton("Terjemahkan");
        btnTerjemahkan.setFont(new Font("SansSerif", Font.PLAIN, 15));
        btnTerjemahkan.setBackground(warnaTombol);
        btnTerjemahkan.setForeground(Color.BLACK);
        btnTerjemahkan.setFocusPainted(false);
        btnTerjemahkan.setBounds(168, 245, 115, 38);
        btnTerjemahkan.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        btnTerjemahkan.addActionListener(e -> terjemahkanKata());
        panel.add(btnTerjemahkan);

        JLabel lblLogoUmm = new JLabel("UMM", SwingConstants.CENTER);
        lblLogoUmm.setFont(new Font("Serif", Font.BOLD, 12));
        lblLogoUmm.setOpaque(true);
        lblLogoUmm.setBackground(new Color(145, 28, 36));
        lblLogoUmm.setForeground(Color.WHITE);
        lblLogoUmm.setBounds(95, 442, 48, 22);
        panel.add(lblLogoUmm);

        JLabel lblFooter = new JLabel("Copyright by UMM 2020");
        lblFooter.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblFooter.setForeground(Color.BLACK);
        lblFooter.setBounds(150, 440, 180, 25);
        panel.add(lblFooter);

        add(panel);
    }

    private void terjemahkanKata() {
        try {
            String kataInput = txtKata.getText().trim().toLowerCase();
            String hasil = kamus.get(kataInput);

            if (hasil == null) {
                throw new Exception("Kata tidak ada di kamus");
            }

            txtTerjemahan.setText(hasil);
        } catch (Exception e) {
            txtTerjemahan.setText("");
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new KamusMini().setVisible(true);
        });
    }
}