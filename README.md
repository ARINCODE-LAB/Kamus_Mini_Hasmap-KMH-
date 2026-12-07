# Kamus_Mini_Hasmap-KMH-

Aplikasi desktop kamus digital sederhana berbasis **Java Swing** yang mengimplementasikan struktur data **`java.util.HashMap`** untuk menerjemahkan kosakata dari Bahasa Inggris ke Bahasa Indonesia secara cepat.

---

## ==============Anggota Kelompok==============
1. MUHAMMAD ARIF NURDIN (202510370110190)

2. Triaji Bagus Yudha Sakti (202510370110164)

---

## Fitur Utama

* **Pencarian Kosakata Cepat dengan `HashMap`:** Menyimpan **110 pasangan kosakata** (Bahasa Inggris sebagai *key* dan Bahasa Indonesia sebagai *value*) menggunakan `HashMap<String, String>` sehingga proses pencarian berjalan efisien.
* **Antarmuka GUI Interaktif (Java Swing):** Dilengkapi kolom input **Kata**, kolom hasil **Terjemahan** (*read-only* agar hasil tidak berubah secara tidak sengaja), serta tombol **Terjemahkan** yang juga mendukung penekanan tombol `Enter` pada keyboard.
* **Normalisasi Input Otomatis:** Teks yang dimasukkan pengguna otomatis diproses menggunakan `.trim()` dan `.toLowerCase()`, sehingga pencarian tetap akurat meskipun pengguna mengetik dengan huruf kapital atau spasi berlebih di awal/akhir kata.
* **Penanganan *Exception* (`try-catch`):** Memeriksa hasil pemanggilan `kamus.get(kataInput)`. Apabila nilai yang dikembalikan adalah `null`, program akan melemparkan `Exception` dan menampilkan dialog peringatan (`JOptionPane`) bertuliskan **"Kata tidak ada di kamus"**.

---

## Tangkapan Layar (Screenshots)

### 1. Tampilan Awal Aplikasi
<img width="403" height="479" alt="tampilan utama kamus mini" src="https://github.com/user-attachments/assets/ab780cba-39ce-4a72-b4bb-21454bbe2d39" />

### 2. Hasil Terjemahan Kata Ditemukan
<img width="401" height="479" alt="tampilan hasil terjemahan" src="https://github.com/user-attachments/assets/ffe810cb-d022-4e08-b27f-c0da53cb8624" />

### 3. Peringatan *Exception* (Kata Tidak Ada di Kamus)
<img width="402" height="478" alt="tampilan peringatan" src="https://github.com/user-attachments/assets/74550a2c-178a-4c74-9c8f-09f341c36855" />

---

## Cara Menjalankan Program

1. Pastikan **Java Development Kit (JDK)** sudah terinstal di komputer Anda.
2. *Clone* repositori ini atau buka proyek menggunakan IDE seperti **IntelliJ IDEA**, lalu jalankan file `KamusMini.java`.
3. Jika menjalankan melalui terminal dari folder utama proyek, masuk ke folder `src` terlebih dahulu lalu kompilasi dan jalankan program:
   ```bash
   cd src
   javac KamusMini.java
   java KamusMini

---

## Kosa-kata Bhs.Inggris ke Indonesia yang di gunakan:
1. apple - apel
2. book - buku
3. cat - kucing
4. dog - anjing
5. water - air
6. fire - api
7. earth - bumi
8. wind - angin
9. sun - matahari
10. moon - bulan
11. star - bintang
12. sky - langit
13. tree - pohon
14. flower - bunga
15. mountain - gunung
16. river - sungai
17. sea - laut
18. rain - hujan
19. cloud - awan
20. stone - batu
21. house - rumah
22. door - pintu
23. window - jendela
24. table - meja
25. chair - kursi
26. bed - tempat tidur
27. lamp - lampu
28. clock - jam
29. key - kunci
30. bag - tas
31. pen - pulpen
32. pencil - pensil
33. paper - kertas
34. school - sekolah
35. university - universitas
36. student - mahasiswa
37. teacher - guru
38. computer - komputer
39. keyboard - papan ketik
40. screen - layar
41. network - jaringan
42. data - data
43. code - kode
44. program - program
45. algorithm - algoritma
46. memory - memori
47. file - berkas
48. folder - map
49. search - cari
50. dictionary - kamus
51. food - makanan
52. drink - minuman
53. rice - nasi
54. bread - roti
55. milk - susu
56. coffee - kopi
57. tea - teh
58. sugar - gula
59. salt - garam
60. egg - telur
61. friend - teman
62. family - keluarga
63. father - ayah
64. mother - ibu
65. brother - saudara laki-laki
66. sister - saudara perempuan
67. child - anak
68. man - pria
69. woman - wanita
70. people - orang-orang
71. eat - makan
72. sleep - tidur
73. walk - berjalan
74. run - berlari
75. read - membaca
76. write - menulis
77. learn - belajar
78. work - bekerja
79. speak - berbicara
80. listen - mendengarkan
81. open - buka
82. close - tutup
83. buy - beli
84. sell - jual
85. give - memberi
86. take - mengambil
87. see - melihat
88. think - berpikir
89. help - membantu
90. love - cinta
91. big - besar
92. small - kecil
93. good - baik
94. bad - buruk
95. happy - senang
96. sad - sedih
97. fast - cepat
98. slow - lambat
99. hot - panas
100. cold - dingin
