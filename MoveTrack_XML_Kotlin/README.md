# MoveTrack — Dashboard (XML + Kotlin)

Starter project Android Studio untuk dashboard aplikasi MoveTrack.

## Teknologi
- Kotlin
- Android Views + XML
- Material Components
- Minimum SDK 23
- JDK 17 atau 21

## Cara membuka
1. Ekstrak ZIP.
2. Buka Android Studio.
3. Pilih **Open** lalu pilih folder `MoveTrack_XML_Kotlin` (folder yang berisi `settings.gradle.kts`).
4. Pastikan **Gradle JDK** menggunakan JDK 17 atau 21: **File → Settings → Build, Execution, Deployment → Build Tools → Gradle → Gradle JDK**.
5. Tunggu Gradle Sync selesai.
6. Jalankan aplikasi pada emulator atau perangkat Android.

## Troubleshooting Gradle
Jika build berhenti dengan `IllegalArgumentException: 25.0.4.1`, Gradle sedang dijalankan memakai Java 25 yang tidak kompatibel dengan Kotlin DSL pada konfigurasi proyek ini. Ganti **Gradle JDK** ke JDK 17 atau 21 lalu pilih **Sync Project with Gradle Files**. Peringatan `java.lang.System::load` bukan penyebab kegagalan build.

## Koneksi backend MySQL
Dashboard, daftar aktivitas, detail, tambah, ubah, dan hapus aktivitas menggunakan API PHP yang membaca database MySQL. Login demo tetap diperiksa secara lokal di aplikasi dan tidak mengautentikasi ke MySQL.

1. Import `backend_mysql/movetrack.sql` ke MySQL.
2. Jalankan PHP server dari folder `backend_mysql`, misalnya `php -S 0.0.0.0:8000`.
3. Emulator Android Studio memakai alamat default `http://10.0.2.2:8000/`.
4. Untuk HP fisik, pastikan HP dan komputer berada di Wi-Fi yang sama. Tambahkan `movetrack.apiBaseUrl=http://ALAMAT-IP-KOMPUTER:8000/` ke file `local.properties` di folder proyek Android. File ini diabaikan Git.
5. Pastikan firewall mengizinkan koneksi ke port PHP tersebut. Buka `http://ALAMAT-IP-KOMPUTER:8000/api.php?action=list` di browser HP untuk mengecek API.

Konfigurasi MySQL PHP ada di `backend_mysql/config.php`. Sesuaikan host, nama database, username, dan password dengan instalasi MySQL yang dipakai.

### Menjalankan backend dengan XAMPP
1. Buka XAMPP Control Panel, lalu jalankan **Apache** dan **MySQL**.
2. Salin folder `backend_mysql` ke folder web XAMPP dan ubah namanya menjadi `movetrack_api`. Contoh Windows: `C:\xampp\htdocs\movetrack_api`. Pastikan file `api.php` berada langsung di dalam folder tersebut.
3. Buka `http://localhost/phpmyadmin`, pilih **Import**, pilih `backend_mysql/movetrack.sql`, lalu klik **Import/Go**. File SQL akan membuat database `movetrack_db` beserta tabel dan data contoh.
4. Periksa `backend_mysql/config.php`. Konfigurasi bawaan memakai MySQL `127.0.0.1`, database `movetrack_db`, user `root`, tanpa password—sesuaikan jika pengaturan XAMPP berbeda.
5. Uji API dari browser komputer: `http://localhost/movetrack_api/api.php?action=list`. Respons JSON dengan `"status":"success"` menandakan PHP dapat membaca database.
6. Di `MoveTrack_XML_Kotlin/local.properties`, atur URL berikut untuk Android Emulator:
	`movetrack.apiBaseUrl=http://10.0.2.2/movetrack_api/`
7. Untuk HP fisik melalui Wi-Fi, ganti `10.0.2.2` dengan alamat IPv4 komputer, misalnya `http://192.168.1.10/movetrack_api/`. HP dan komputer harus satu jaringan; izinkan Apache pada firewall jika diminta.
8. Sync/build ulang aplikasi setelah mengubah `local.properties`. File tersebut tidak diunggah ke Git.

Jika Apache XAMPP memakai port selain 80 (misalnya 8080), tambahkan port pada URL, seperti `http://10.0.2.2:8080/movetrack_api/`.

## Fitur aplikasi
- Login demo lokal menggunakan `demo` / `demo123`; login ini tidak memverifikasi akun di MySQL.
- Dashboard menampilkan ringkasan aktivitas dari API jika backend tersedia.
- Daftar, detail, tambah, ubah, dan hapus aktivitas menggunakan API PHP dan MySQL.
- Grafik mingguan dan beberapa contoh aktivitas terbaru di dashboard masih berupa data tampilan statis.
- Tombol Keluar menghapus sesi lokal dan mengembalikan pengguna ke halaman Login.

## Catatan penting
Database disimpan di MySQL melalui backend PHP; aplikasi Android tidak menggunakan Room. Untuk keperluan presentasi atau penilaian, jelaskan bagian yang masih statis dan ikuti ketentuan kelas terkait penggunaan alat bantu.
