package id.uii.pab.kantinkampus.data

import id.uii.pab.kantinkampus.model.Menu

// TODO T1: Isi daftar ini dengan minimal 5 menu buatan Anda sendiri.
//  - Gunakan data class Menu(id, name, price, category, description).
//  - id unik, dimulai dari 1.
//  - price dalam rupiah tanpa titik, misalnya 12000.
//  - category berisi "Makanan" atau "Minuman".
//  - description cukup satu kalimat.
//  Contoh format satu baris (jangan dipakai apa adanya):
//  Menu(1, "Nama Menu", 12000, "Makanan", "Deskripsi singkat menu."),
val dummyMenus: List<Menu> = listOf(
    Menu(1, "Nasi Ayam Geprek", 15000, "Makanan", "Ayam goreng tepung renyah dengan sambal bawang pedas nikmat."),
    Menu(2, "Nasi Goreng Spesial", 18000, "Makanan", "Nasi goreng khas kantin disajikan dengan telur ceplok."),
    Menu(3, "Soto Ayam Madura", 14000, "Makanan", "Soto ayam dengan kuah gurih dan taburan koya lezat."),
    Menu(4, "Es Teh Manis", 4000, "Minuman", "Es teh manis segar penyegar dahaga setelah kuliah."),
    Menu(5, "Es Jeruk Peras", 6000, "Minuman", "Es jeruk peras alami dengan rasa manis dan asam menyegarkan.")
)
