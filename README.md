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
![Tampilan Utama Kamus Mini](<img width="403" height="479" alt="WhatsApp Image 2026-12-07 at 21 36 02" src="https://github.com/user-attachments/assets/50302054-2022-495a-b484-7a80cc17485b" />
)

### 2. Hasil Terjemahan Kata Ditemukan
![Hasil Terjemahan](<img width="401" height="479" alt="WhatsApp Image 2026-12-07 at 21 36 23" src="https://github.com/user-attachments/assets/c74956d0-9ce8-4b24-be2a-227032bfde46" />
)

### 3. Peringatan *Exception* (Kata Tidak Ada di Kamus)
![Peringatan Kata Tidak Ditemukan](<img width="402" height="478" alt="WhatsApp Image 2026-12-07 at 21 37 47" src="https://github.com/user-attachments/assets/1b9c54bd-08fc-443d-9ddf-e0ccad50f472" />)

---
