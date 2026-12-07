# Kamus_Mini_Hasmap-KMH-

Aplikasi desktop kamus digital sederhana berbasis **Java Swing** yang mengimplementasikan struktur data **`java.util.HashMap`** untuk menerjemahkan kosakata dari Bahasa Inggris ke Bahasa Indonesia secara cepat.

---

## ==============Anggota Kelompok==============
1.MUHAMMAD ARIF NURDIN (202510370110190)

2.Triaji Bagus Yudha Sakti (202510370110164)

---

## Fitur Utama

* **Pencarian Kosakata Cepat dengan `HashMap`:** Menyimpan **110 pasangan kosakata** (Bahasa Inggris sebagai *key* dan Bahasa Indonesia sebagai *value*) menggunakan `HashMap<String, String>` sehingga proses pencarian berjalan efisien.
* **Antarmuka GUI Interaktif (Java Swing):** Dilengkapi kolom input **Kata**, kolom hasil **Terjemahan** (*read-only* agar hasil tidak berubah secara tidak sengaja), serta tombol **Terjemahkan** yang juga mendukung penekanan tombol `Enter` pada keyboard.
* **Normalisasi Input Otomatis:** Teks yang dimasukkan pengguna otomatis diproses menggunakan `.trim()` dan `.toLowerCase()`, sehingga pencarian tetap akurat meskipun pengguna mengetik dengan huruf kapital atau spasi berlebih di awal/akhir kata.
* **Penanganan *Exception* (`try-catch`):** Memeriksa hasil pemanggilan `kamus.get(kataInput)`. Apabila nilai yang dikembalikan adalah `null`, program akan melemparkan `Exception` dan menampilkan dialog peringatan (`JOptionPane`) bertuliskan **"Kata tidak ada di kamus"**.

---

## Tangkapan Layar (Screenshots)

### 1. Tampilan Awal Aplikasi

### 2. Hasil Terjemahan Kata Ditemukan


### 3. Peringatan *Exception* (Kata Tidak Ada di Kamus)
<img width="402" height="478" alt="tampilan peringatan" src="https://github.com/user-attachments/assets/74550a2c-178a-4c74-9c8f-09f341c36855" />


---
