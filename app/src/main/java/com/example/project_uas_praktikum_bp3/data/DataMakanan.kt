package com.example.project_uas_praktikum_bp3.data

import com.example.project_uas_praktikum_bp3.R
import com.example.project_uas_praktikum_bp3.model.Makanan

object DataMakanan {
    val listMakanan = listOf(
        Makanan(
            id = 1,
            nama = "Hucap",
            deskripsiSingkat = "Tahu kecap khas Kuningan dengan tahu goreng, ketupat, dan bumbu kacang kental.",
            deskripsiLengkap = "Hucap (singkatan dari tahu kecap) adalah menu sarapan ikonik khas Kuningan, Jawa Barat, yang terdiri dari tahu goreng dan ketupat yang disiram bumbu kacang kental. Perbedaan utamanya dengan kupat tahu daerah lain adalah hucap tidak menggunakan tauge, bihun, maupun irisan seledri. Cita rasa manis legit dari gula merah dan gurihnya bumbu kacang menjadi ciri khas hidangan ini.",
            bahanUtama = listOf("Tahu putih/kuning", "Ketupat/lontong", "Kecap manis", "Bawang goreng"),
            bahanResep = listOf(
                "4-6 buah tahu putih/kuning",
                "2 buah ketupat/lontong",
                "Kecap manis secukupnya",
                "Bawang goreng untuk taburan",
                "200 gram kacang tanah goreng",
                "2-5 siung bawang merah",
                "2-5 siung bawang putih",
                "Cabai merah dan rawit sesuai selera",
                "1 ½ keping gula merah",
                "Garam secukupnya",
                "Penyedap secukupnya",
                "Air secukupnya"
            ),
            langkahMasak = listOf(
                "Goreng kacang tanah hingga matang, lalu haluskan atau tumbuk kasar sesuai selera.",
                "Goreng bawang merah dan bawang putih sebentar, lalu haluskan bersama cabai.",
                "Tumis bumbu halus, tambahkan air, gula merah sisir, garam, dan penyedap.",
                "Masak bumbu hingga mengental dan mengeluarkan sedikit minyak.",
                "Goreng tahu hingga berkulit namun tetap lembut di bagian dalam, lalu potong-potong.",
                "Potong ketupat/lontong sesuai selera.",
                "Tata potongan ketupat dan tahu goreng di atas piring.",
                "Siram dengan bumbu kacang yang melimpah.",
                "Tambahkan kecap manis sesuai selera di atasnya.",
                "Taburkan bawang merah goreng sebagai pelengkap."
            ),
            gambar = R.drawable.hucap
        ),
        Makanan(
            id = 2,
            nama = "Nasi Kasreng",
            deskripsiSingkat = "Nasi khas Luragung, Kuningan dengan taburan udang rebon dan tauge mentah.",
            deskripsiLengkap = "Nasi kasreng adalah kuliner legendaris asal Kecamatan Luragung, Kuningan, yang dikenal karena kesederhanaan dan cita rasanya yang merakyat. Nama 'kasreng' konon berasal dari perpaduan nama penjual pertamanya, Ibu Kasri, dengan kata 'gorengan' (Kasri-Gorengan). Berbeda dengan nasi rames pada umumnya, keunikan nasi kasreng terletak pada taburan udang rebon dan penggunaan tauge mentah sebagai lalapannya.",
            bahanUtama = listOf("Nasi putih", "Udang rebon", "Tauge mentah", "Sambal terasi"),
            bahanResep = listOf(
                "Nasi putih hangat",
                "Udang rebon goreng/sangrai",
                "Tauge kacang hijau mentah",
                "Cabai merah dan cabai rawit",
                "Terasi bakar",
                "Bawang merah dan bawang putih",
                "Garam dan gula secukupnya",
                "Bakwan/bala-bala",
                "Tempe goreng atau tahu goreng",
                "Lauk tambahan (pepes ikan, ayam goreng, atau semur jengkol) - opsional"
            ),
            langkahMasak = listOf(
                "Goreng atau sangrai udang rebon dengan sedikit bumbu bawang hingga gurih dan renyah.",
                "Goreng cabai dan bawang, lalu ulek bersama terasi bakar, garam, dan gula untuk membuat sambal terasi.",
                "Siapkan gorengan seperti bakwan, tempe goreng, atau tahu goreng yang masih hangat.",
                "Cuci bersih tauge kacang hijau dan sisihkan dalam keadaan mentah.",
                "Siapkan nasi putih hangat di atas piring atau bungkus dalam kertas nasi berbentuk kerucut.",
                "Taburkan udang rebon goreng yang melimpah di atas nasi.",
                "Letakkan segenggam tauge mentah di samping nasi.",
                "Tambahkan sambal terasi yang pedas di pinggir piring.",
                "Sajikan bersama aneka gorengan renyah sebagai pelengkap utama."
            ),
            gambar = R.drawable.kasreng
        ),
        Makanan(
            id = 3,
            nama = "Tahu Lamping",
            deskripsiSingkat = "Tahu goreng khas Kuningan yang renyah di luar dan lembut di dalam.",
            deskripsiLengkap = "Tahu lamping (dikenal juga sebagai Tahu Kuningan) adalah camilan khas yang sekilas mirip dengan tahu Sumedang, namun memiliki karakteristik tekstur yang lebih renyah di luar, sangat lembut di dalam, dan bentuk yang sedikit lebih memanjang. Tahu lamping paling nikmat disajikan panas-panas dengan cabai rawit hijau mentah atau dicocol ke sambal kecap pedas.",
            bahanUtama = listOf("Tahu putih", "Air panas", "Minyak goreng", "Bumbu rendaman"),
            bahanResep = listOf(
                "Tahu putih berkualitas tinggi (tekstur padat namun halus)",
                "Air panas untuk merendam",
                "Minyak goreng dalam jumlah banyak (untuk deep frying)",
                "3-5 siung bawang putih",
                "Garam secukupnya",
                "1 sendok teh ketumbar bubuk",
                "Kaldu jamur/ayam secukupnya",
                "Cabai rawit hijau mentah (untuk pelengkap)",
                "Sambal kecap pedas (untuk cocolan)"
            ),
            langkahMasak = listOf(
                "Potong tahu putih menjadi bentuk kotak atau sedikit memanjang sesuai ciri khas tahu lamping.",
                "Haluskan bawang putih, garam, ketumbar bubuk, dan kaldu jamur/ayam.",
                "Campurkan bumbu halus ke dalam air panas.",
                "Rendam potongan tahu selama 15-30 menit agar bumbu meresap sempurna ke bagian dalam tahu.",
                "Panaskan minyak hingga benar-benar panas di atas api besar.",
                "Masukkan tahu dan goreng hingga bagian kulit luar berubah warna menjadi cokelat keemasan dan terasa garing.",
                "Sesaat sebelum diangkat, pastikan api tetap stabil agar tahu tidak menyerap terlalu banyak minyak.",
                "Sajikan tahu lamping panas-panas dengan cabai rawit hijau mentah atau dicocol ke sambal kecap pedas."
            ),
            gambar = R.drawable.tahu_lamping
        ),
        Makanan(
            id = 4,
            nama = "Papais",
            deskripsiSingkat = "Kue tradisional khas Kuningan dibungkus daun pisang, ada varian manis (Monyong) dan asin.",
            deskripsiLengkap = "Papais adalah kue tradisional khas Kuningan, Jawa Barat, yang dibungkus daun pisang dan dikukus. Terdapat beberapa varian populer, yaitu Papais Monyong (manis) yang dinamakan karena bentuk bungkusnya mengerucut menonjol ke atas dengan isian unti kelapa dan gula merah, serta Papais Asin (gurih) yang tidak menggunakan isian dan biasanya disantap bersama gorengan seperti rangginang atau kecimpring.",
            bahanUtama = listOf("Tepung ketan/beras", "Kelapa parut", "Gula merah", "Daun pisang"),
            bahanResep = listOf(
                "--- Papais Monyong (Manis) ---",
                "300-500g tepung ketan",
                "250ml santan hangat",
                "Sedikit garam dan minyak goreng",
                "Parutan kelapa muda untuk isian",
                "Gula merah/aren, daun pandan, sedikit air",
                "--- Papais Asin (Gurih) ---",
                "1 kg tepung beras (disaring)",
                "1.200 ml air atau santan encer",
                "½ butir kelapa parut (setengah tua)",
                "4 sdt garam",
                "3 sdm tepung tapioka (opsional)",
                "Daun pisang secukupnya"
            ),
            langkahMasak = listOf(
                "--- Papais Monyong ---",
                "Isian: Masak gula merah dengan air dan pandan hingga larut, masukkan kelapa parut, aduk hingga kalis. Bentuk bulat-bulat kecil.",
                "Kulit: Campur tepung ketan dengan santan hangat dan garam, uleni hingga kalis.",
                "Membungkus: Ambil adonan kulit, beri isian unti, bulatkan. Bungkus daun pisang membentuk kerucut lancip (monyong).",
                "Kukus selama 15-30 menit hingga matang.",
                "--- Papais Asin ---",
                "Masukkan tepung beras, kelapa parut, garam, dan air ke dalam wajan (api belum nyala). Aduk rata.",
                "Nyalakan api sedang, aduk terus hingga mengental dan menggumpal kalis. Matikan api.",
                "Ambil 1½ sdm adonan hangat, bentuk bulat memanjang, bungkus dengan daun pisang yang sudah dilemaskan.",
                "Kukus selama 30 menit hingga matang sempurna."
            ),
            gambar = R.drawable.papais
        ),
        Makanan(
            id = 5,
            nama = "Kue Cucur",
            deskripsiSingkat = "Kue tradisional khas Kuningan dengan pinggiran bersarang (berenda) dan tengah empuk.",
            deskripsiLengkap = "Kue cucur di Kuningan, Jawa Barat, memiliki kemiripan bahan dengan kue cucur daerah lain, namun seringkali memiliki ukuran yang lebih kecil dan tekstur yang sangat bersarang (berenda) di pinggirnya. Kue ini menjadi salah satu jajanan pasar favorit masyarakat Kuningan untuk teman minum teh atau kopi.",
            bahanUtama = listOf("Tepung beras", "Gula merah/aren", "Tepung terigu", "Daun pandan"),
            bahanResep = listOf(
                "250 gram tepung beras",
                "50-100 gram tepung terigu (protein sedang)",
                "200 gram gula merah (gula kawung/aren) sisir halus",
                "50 gram gula pasir",
                "350-400 ml air",
                "2-3 lembar daun pandan",
                "½ sdt garam",
                "Minyak untuk menggoreng"
            ),
            langkahMasak = listOf(
                "Rebus air, gula merah, gula pasir, garam, dan daun pandan hingga gula larut sempurna dan mendidih.",
                "Saring larutan gula dan biarkan hingga suhu menjadi hangat.",
                "Campur tepung beras dan tepung terigu dalam wadah besar.",
                "Tuangkan larutan gula hangat sedikit demi sedikit sambil terus diaduk.",
                "Teknik 'Keplok': Pukul-pukul adonan menggunakan tangan atau sendok sayur selama 15 menit agar muncul serat/sarang saat digoreng.",
                "Tutup wadah dan diamkan adonan minimal 1-2 jam (atau semalaman untuk hasil maksimal).",
                "Panaskan sedikit minyak di wajan cekung kecil (cukup merendam bagian pinggir adonan).",
                "Tuang satu sendok sayur adonan ke tengah wajan.",
                "Siram-siram bagian tengah kue dengan minyak panas agar matang merata dan membentuk benjolan khas di tengah.",
                "Tusuk bagian tengah dengan lidi untuk memastikan kematangan, lalu angkat (tidak perlu dibalik)."
            ),
            gambar = R.drawable.kue_cucur
        ),
        Makanan(
            id = 6,
            nama = "Keripik Gemblong",
            deskripsiSingkat = "Camilan gurih renyah dari singkong parut yang dicetak bundar kecil.",
            deskripsiLengkap = "Keripik gemblong khas Kuningan adalah camilan gurih yang terbuat dari bahan dasar singkong atau ubi yang diparut, dicampur bumbu, dicetak kecil bundar, lalu digoreng hingga renyah. Keripik ini menjadi oleh-oleh favorit dari Kuningan dengan tekstur renyah dan gurih yang khas.",
            bahanUtama = listOf("Singkong segar", "Bawang putih", "Garam", "Minyak goreng"),
            bahanResep = listOf(
                "1 kg singkong segar",
                "5-8 siung bawang putih",
                "1-1½ sendok makan garam",
                "1 sendok teh ketumbar bubuk (opsional)",
                "Penyedap rasa/kaldu bubuk secukupnya (opsional)",
                "Sedikit air untuk menguleni",
                "Minyak goreng secukupnya untuk deep frying"
            ),
            langkahMasak = listOf(
                "Kupas dan cuci bersih singkong, lalu parut hingga halus.",
                "Haluskan bawang putih, garam, ketumbar bubuk, dan penyedap rasa.",
                "Campurkan singkong parut dengan bumbu halus, uleni hingga kalis dan tercampur rata.",
                "Bentuk adonan menjadi bulatan-bulatan pipih kecil, atau giling tipis lalu cetak menggunakan cetakan bundar.",
                "Jemur adonan yang sudah dicetak di bawah sinar matahari hingga kering (opsional, untuk hasil lebih renyah).",
                "Panaskan minyak dalam wajan yang cukup banyak (deep frying).",
                "Goreng keripik gemblong hingga mengembang, berwarna kuning keemasan, dan renyah.",
                "Angkat dan tiriskan minyaknya, bisa menggunakan spinner agar benar-benar kering dan tidak cepat tengik."
            ),
            gambar = R.drawable.gemblong
        ),
        Makanan(
            id = 7,
            nama = "Golono",
            deskripsiSingkat = "Gorengan legendaris khas Kuningan dari ampas tahu yang renyah dan lembut.",
            deskripsiLengkap = "Golono adalah camilan gorengan legendaris khas Kuningan yang terbuat dari ampas tahu. Gorengan ini memiliki tekstur luar yang renyah dan bagian dalam yang sangat lembut dengan cita rasa gurih rempah yang kuat. Golono paling nikmat disantap hangat-hangat sebagai pelengkap Nasi Kasreng atau sekadar camilan dengan cabai rawit hijau.",
            bahanUtama = listOf("Ampas tahu", "Tepung terigu", "Tepung tapioka", "Daun bawang"),
            bahanResep = listOf(
                "500 gram ampas tahu segar",
                "Tepung terigu dan tapioka perbandingan 3:1",
                "2-3 batang daun bawang (iris halus)",
                "4-5 siung bawang putih",
                "3 siung bawang merah",
                "1 sdm ketumbar (sangrai)",
                "Cabai rawit sesuai selera",
                "Garam dan kaldu bubuk secukupnya",
                "Air secukupnya",
                "Minyak goreng secukupnya"
            ),
            langkahMasak = listOf(
                "Haluskan bawang putih, bawang merah, ketumbar sangrai, cabai rawit, garam, dan kaldu bubuk.",
                "Campurkan ampas tahu dengan bumbu halus dan irisan daun bawang, aduk hingga merata.",
                "Bentuk adonan menjadi bulatan pipih atau lonjong sesuai selera.",
                "Campurkan tepung terigu, tapioka, sedikit garam, dan air hingga menjadi adonan cair yang cukup kental untuk mencelup.",
                "Celupkan adonan ampas tahu ke dalam bahan pelapis.",
                "Goreng dalam minyak panas dengan api sedang hingga berwarna kuning kecokelatan dan kering di bagian luar.",
                "Angkat dan tiriskan.",
                "Sajikan golono hangat-hangat sebagai pelengkap Nasi Kasreng atau camilan dengan cabai rawit hijau."
            ),
            gambar = R.drawable.golono
        ),
        Makanan(
            id = 8,
            nama = "Peyeum Ketan",
            deskripsiSingkat = "Tape ketan khas Kuningan dengan daun jambu air dan pewarna alami daun katuk.",
            deskripsiLengkap = "Peuyeum ketan (atau tape ketan) khas Kuningan memiliki keunikan pada kemasannya yang menggunakan daun jambu air dan pewarna alami dari daun katuk. Penggunaan daun jambu memberikan aroma khas dan rasa manis-segar yang autentik. Proses fermentasi selama 2-3 hari menghasilkan rasa manis alami yang khas.",
            bahanUtama = listOf("Beras ketan putih", "Ragi tape", "Daun katuk", "Daun jambu air"),
            bahanResep = listOf(
                "1 kg beras ketan putih (kualitas super)",
                "2-3 butir ragi tape (jemur lalu haluskan)",
                "1 ikat besar daun katuk (untuk pewarna hijau)",
                "2-3 sdm gula pasir (opsional)",
                "Daun jambu air secukupnya (pilih yang lebar)"
            ),
            langkahMasak = listOf(
                "Cuci beras ketan hingga bersih, rendam selama 1-4 jam agar teksturnya empuk.",
                "Kukus beras ketan selama 15-20 menit hingga setengah matang (aron).",
                "Blender daun katuk dengan sedikit air, saring untuk mengambil sarinya.",
                "Angkat ketan aron, siram dengan sari daun katuk sambil diaduk hingga warna hijau merata.",
                "Kukus kembali ketan yang sudah berwarna selama 30 menit hingga matang.",
                "Tebarkan ketan di nampan lebar, biarkan hingga benar-benar dingin (kunci utama).",
                "Taburkan bubuk ragi dan gula pasir secara merata menggunakan saringan, aduk perlahan.",
                "Ambil 1-2 sdm ketan, bungkus rapat dengan daun jambu air.",
                "Tata bungkusan dalam wadah kedap udara, simpan di tempat sejuk dan gelap selama 2-3 hari.",
                "Peyeum ketan siap disajikan setelah fermentasi sempurna."
            ),
            gambar = R.drawable.peyeum_ketan
        ),
        Makanan(
            id = 9,
            nama = "Kwecang",
            deskripsiSingkat = "Kudapan khas Kuningan mirip bakcang dengan tekstur kenyal dan warna kuning transparan.",
            deskripsiLengkap = "Kwecang adalah kudapan tradisional khas Kuningan yang memiliki kemiripan bentuk dengan bakcang, namun terbuat dari beras ketan tanpa isian daging. Ciri khas utama kwecang Kuningan adalah penggunaan air abu (air apu) dalam proses perendamannya, yang memberikan tekstur kenyal dan warna kuning transparan yang unik. Disajikan dengan siraman saus gula merah.",
            bahanUtama = listOf("Beras ketan", "Air abu (air apu)", "Daun bambu", "Gula merah"),
            bahanResep = listOf(
                "1 kg beras ketan",
                "100 ml air abu (air apu)",
                "Daun bambu secukupnya (rebus dulu agar lemas)",
                "Tali pengikat (tali bambu/rafia/benang tebal)",
                "--- Bahan Sirup Gula ---",
                "300-500 gram gula merah/aren sisir halus",
                "200-400 ml air",
                "2-3 lembar daun pandan",
                "Garam secukupnya",
                "200 ml santan (opsional)"
            ),
            langkahMasak = listOf(
                "Cuci bersih beras ketan, rendam bersama air abu dan air biasa selama 2-8 jam (atau semalaman).",
                "Bilas beras ketan berkali-kali hingga airnya jernih dan bau air abu berkurang.",
                "Ambil dua lembar daun bambu, tumpuk, dan bentuk menjadi kerucut/limas.",
                "Isi dengan 1-2 sdm beras ketan (jangan terlalu penuh agar ada ruang mengembang).",
                "Lipat sisa daun hingga menutupi ketan secara rapat dan ikat kuat-kuat.",
                "Rebus kwecang dalam air mendidih yang banyak selama 4-6 jam hingga padat dan kenyal.",
                "Untuk saus: Rebus gula merah, air, daun pandan, garam, dan santan hingga mengental, lalu saring.",
                "Angkat kwecang, tiriskan (biasanya digantung agar cepat kering).",
                "Sajikan kwecang dingin bersama siraman saus gula merah."
            ),
            gambar = R.drawable.kwecang
        ),
        Makanan(
            id = 10,
            nama = "Ronge-ronge",
            deskripsiSingkat = "Rempeyek khas Kuningan dengan campuran tepung ketan yang renyah dan rapuh.",
            deskripsiLengkap = "Ronge-ronge adalah sebutan masyarakat Kuningan untuk rempeyek atau peyek. Berbeda dengan rempeyek pada umumnya yang dominan menggunakan tepung beras, ronge-ronge khas Kuningan seringkali menggunakan campuran tepung ketan untuk menghasilkan tekstur yang lebih renyah, rapuh (tidak keras), dan warna yang lebih putih cantik.",
            bahanUtama = listOf("Tepung ketan", "Tepung beras", "Kacang tanah", "Daun jeruk"),
            bahanResep = listOf(
                "150-250 gram tepung ketan",
                "150-250 gram tepung beras (perbandingan 1:1)",
                "1-2 sdm tepung tapioka/kanji",
                "200 gram kacang tanah (potong dua atau iris kecil)",
                "1 butir telur",
                "65 ml santan atau 350-400 ml air",
                "10-15 lembar daun jeruk (iris tipis memanjang)",
                "4-5 siung bawang putih",
                "3 butir kemiri",
                "1-2 ruas jari kencur",
                "1 sdt ketumbar",
                "Garam dan kaldu bubuk secukupnya",
                "Minyak goreng secukupnya"
            ),
            langkahMasak = listOf(
                "Haluskan bawang putih, kemiri, kencur, ketumbar, garam, dan kaldu bubuk.",
                "Kocok telur, masukkan bumbu halus dan aduk rata.",
                "Masukkan tepung ketan, tepung beras, dan tepung tapioka.",
                "Tuangkan air atau santan sedikit demi sedikit sambil diaduk hingga kekentalan pas (tidak terlalu kental).",
                "Masukkan irisan daun jeruk ke dalam adonan.",
                "Campurkan kacang tanah ke dalam adonan secukupnya.",
                "Panaskan minyak dalam jumlah banyak di wajan cekung.",
                "Ambil satu sendok sayur adonan, tuangkan di pinggiran wajan tepat di atas permukaan minyak.",
                "Siram-siram bagian adonan yang menempel di pinggir wajan dengan minyak panas hingga terlepas sendiri.",
                "Goreng dengan api sedang hingga berwarna kuning keemasan dan gelembung minyak berkurang, angkat dan tiriskan."
            ),
            gambar = R.drawable.ronge_ronge
        )
    )

    fun getMakananById(id: Int): Makanan? {
        return listMakanan.find { it.id == id }
    }
}

