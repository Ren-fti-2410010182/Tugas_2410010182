# Aplikasi Desktop Informasi Pariwisata

Tugas PBO 2 — Ahmad Reno Irawan / 2410010182

Aplikasi desktop Java (NetBeans) yang terhubung ke database MySQL. Pengunjung bisa melihat
informasi destinasi, akomodasi, kuliner, dan seni budaya, memberi komentar, serta mengirim pesan
tanpa login. Admin login untuk mengelola semua data (tambah, ubah, hapus).

## Jurnal referensi

Saputra, D. R. (2025). PERANCANGAN SISTEM INFORMASI PARIWISATA BERBSIS WEB. Jurnal Pendidikan, Informatika dan Humaniora, 1(1), 1-13.
https://journal.harpro.id/jpih/article/view/1

## Database

Nama database: **`db_pariwisata_2410010182`** (MySQL / MariaDB)

| Tabel | Isi |
|---|---|
| `admin` | akun admin (username, password) |
| `tb_destinasi` | tempat wisata |
| `tb_akomodasi` | hotel dan penginapan |
| `tb_kuliner` | makanan khas |
| `tb_senibudaya` | seni dan budaya |
| `tb_kom_desti` | komentar destinasi |
| `tb_kom_akomodasi` | komentar akomodasi |
| `tb_kom_kuliner` | komentar kuliner |
| `tb_kom_seni` | komentar seni budaya |
| `messages` | pesan dari pengunjung |
