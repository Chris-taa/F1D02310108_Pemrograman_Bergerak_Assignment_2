package com.example.trity // PENTING: Jangan sampai baris ini hilang ya!

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Melacak urutan pertanyaan dan menyimpan huruf MBTI
    private var step = 0
    private var hasilMBTI = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvPertanyaan = findViewById<TextView>(R.id.tvPertanyaan)
        val etJawaban = findViewById<EditText>(R.id.etJawaban)
        val btnLanjut = findViewById<Button>(R.id.btnLanjut)

        btnLanjut.setOnClickListener {
            val jawaban = etJawaban.text.toString().trim().uppercase()

            // Kalau tes udah selesai, reset ulang
            if (step == 4) {
                step = 0
                hasilMBTI = ""
                tvPertanyaan.text = "Pertanyaan 1:\nPas lagi liburan, lu lebih suka...\nA. Jalan bareng rombongan rame-rame\nB. Solo traveling atau bareng 1-2 orang aja"
                etJawaban.visibility = View.VISIBLE
                btnLanjut.text = "Lanjut"
                return@setOnClickListener
            }

            // Validasi input harus A atau B
            if (jawaban != "A" && jawaban != "B") {
                Toast.makeText(this, "Ketik huruf A atau B aja ya!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Logika tes MBTI Travel
            when (step) {
                0 -> {
                    hasilMBTI += if (jawaban == "A") "E" else "I"
                    tvPertanyaan.text = "Pertanyaan 2:\nPas nyampe tujuan, gaya eksplorasi lu...\nA. Ngunjungin landmark populer sesuai guide\nB. Nyari hidden gem dan menikmati momen perjalanan pelan-pelan"
                    step++
                }
                1 -> {
                    hasilMBTI += if (jawaban == "A") "S" else "N"
                    tvPertanyaan.text = "Pertanyaan 3:\nPas milih tempat makan di luar kota...\nA. Riset review dan harga biar worth it\nB. Liat vibes tempatnya, kalau nyaman langsung masuk"
                    step++
                }
                2 -> {
                    hasilMBTI += if (jawaban == "A") "T" else "F"
                    tvPertanyaan.text = "Pertanyaan 4:\nSoal persiapan liburan, lu tim...\nA. Itinerary detail, tiket udah aman dari jauh hari\nB. Go with the flow, beli tiket on the spot juga gas"
                    step++
                    btnLanjut.text = "Lihat Persona Travel-ku!"
                }
                3 -> {
                    hasilMBTI += if (jawaban == "A") "J" else "P"

                    // Menentukan hasil Persona + Rekomendasi Lokasi
                    val hasilKarakter = when (hasilMBTI) {
                        "INFP", "INTP" -> "✨ The Nostalgic Wanderer ($hasilMBTI)\nKamu menikmati perjalanan lambat yang penuh makna. Duduk di pinggir jalan menyusuri rute tenang lebih berharga daripada tempat wisata ramai.\n\n📍 Lokasi Cocok: Rute bus malam yang tenang, kota tua bersajarah, atau bukit sepi buat menyendiri (contoh: Bukit Merese, Desa Wisata)."

                        "ISTJ", "ESTJ" -> "🚌 The Scheduled Explorer ($hasilMBTI)\nPerencana ulung! Semua jadwal, tiket, dan rute harus presisi. Teman jalanmu pasti merasa aman karena kamu sudah siapkan segalanya.\n\n📍 Lokasi Cocok: Landmark ikonik kota, museum sejarah, atau kawasan wisata terpadu yang fasilitas & akses transportasi umumnya jelas (contoh: Kuta Mandalika, Candi Borobudur)."

                        "ENFP", "ESFP" -> "🎒 The Spontaneous Backpacker ($hasilMBTI)\nSangat adaptif dan bebas! Kamu gampang banget akrab sama warga lokal atau teman baru saat perjalanan jauh.\n\n📍 Lokasi Cocok: Pasar malam lokal, festival musik, atau pulau/kampung turis yang vibes-nya hidup 24 jam (contoh: Gili Trawangan, Malioboro)."

                        "INTJ", "ENTJ" -> "🗺️ The Solo Strategist ($hasilMBTI)\nAnti tourist trap. Kamu sudah membedah maps dan merancang rute paling efisien yang terhindar dari keramaian.\n\n📍 Lokasi Cocok: Hidden gem, pantai tersembunyi yang minim akses, atau taman nasional yang luas untuk eksplorasi mandiri (contoh: Pantai Semeti, Taman Nasional Baluran)."

                        "ISFJ", "ESFJ" -> "📸 The Memory Keeper ($hasilMBTI)\nKamu adalah penjaga logistik yang bisa diandalkan. Selalu memastikan teman perjalananmu nyaman, kenyang, dan punya memori foto yang bagus.\n\n📍 Lokasi Cocok: Taman bunga estetik, resort keluarga yang nyaman, pantai berpasir putih, atau pusat wisata kuliner (contoh: Pantai Selong Belanak, Lembang)."

                        "ISTP", "ESTP" -> "⛰️ The Thrill Seeker ($hasilMBTI)\nPecinta adrenalin! Rencana liburanmu selalu melibatkan hal-hal seru yang menantang dan eksplorasi fisik.\n\n📍 Lokasi Cocok: Gunung untuk trekking, spot surfing, laut lepas, atau lokasi extreme sports (contoh: Trekking Gunung Rinjani, Rafting)."

                        else -> "🌟 The Unique Traveler ($hasilMBTI)\nKamu punya gaya liburan yang spesial dan gak bisa ditebak. Jalan ceritamu selalu penuh kejutan!\n\n📍 Lokasi Cocok: Destinasi random yang kamu temukan secara spontan di jalan raya!"
                    }

                    // Tampilkan hasil akhir dan sembunyikan input
                    tvPertanyaan.text = hasilKarakter
                    etJawaban.visibility = View.GONE
                    btnLanjut.text = "Ulangi Tes"
                    step++
                }
            }

            // Kosongkan input setiap lanjut ke pertanyaan berikutnya
            etJawaban.text.clear()
        }
    }
}