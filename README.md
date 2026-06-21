# Password Reset Demo - Email Parameter Manipulation

Project ini merupakan demo sederhana berbasis Spring Boot untuk menguji kelemahan pada fitur reset password. Fokus pengujian berada pada endpoint forgot password yang menerima parameter email dari request body.

Pada kondisi normal, fitur reset password seharusnya hanya menerima satu alamat email milik pengguna yang terdaftar. Namun, pada skenario pengujian ini, parameter `email` dapat dikirim dalam bentuk array/list sehingga sistem memproses lebih dari satu alamat email. Hal ini menyebabkan token reset password dapat dikirim tidak hanya ke email korban, tetapi juga ke email attacker.

## Teknologi yang Digunakan

* Java
* Spring Boot
* Maven
* Postman

## Struktur Project Singkat

```text
password-reset-email-manipulation-demo
├── src
│   └── main
│       ├── java
│       │   └── com.example.password_reset_demo
│       │       ├── controller
│       │       ├── dto
│       │       ├── model
│       │       ├── repository
│       │       └── service
│       └── resources
│           └── application.properties
├── pom.xml
├── mvnw
└── mvnw.cmd
```

Keterangan folder utama:

```text
controller  = berisi endpoint API
dto         = berisi format data request
model       = berisi struktur data user
repository = berisi akses data user
service    = berisi logika reset password dan token
resources  = berisi konfigurasi aplikasi
```

## Cara Menjalankan Project

Buka terminal pada folder project, lalu jalankan perintah berikut:

```powershell
.\mvnw.cmd spring-boot:run
```

Jika berhasil, aplikasi Spring Boot akan berjalan pada port yang tertera di log terminal.

Contoh:

```text
Tomcat started on port 8081
```

Jika pada file `src/main/resources/application.properties` terdapat konfigurasi berikut:

```properties
server.port=8081
```

maka aplikasi dapat diakses melalui:

```text
http://localhost:8081
```

Catatan:
Jika port pada laptop berbeda, sesuaikan URL di Postman dengan port yang muncul pada log terminal atau pada file `application.properties`.

## Endpoint Pengujian

Gunakan Postman untuk mengakses endpoint berikut:

```text
POST http://localhost:8081/users/password
```

Pengaturan Postman:

```text
Method : POST
Body   : raw
Format : JSON
```

## Testing 1 Email

Request body:

```json
{
  "email": "victim@example.com"
}
```

Hasil pada terminal Spring Boot:

```text
=== EMAIL TERKIRIM ===
Kepada : victim@example.com
Token  : ...
======================
```

Pada pengujian ini, sistem hanya mengirimkan token reset password ke satu alamat email, yaitu email korban.

## Testing 2 Email

Request body:

```json
{
  "email": ["victim@example.com", "attacker@example.com"]
}
```

Hasil pada terminal Spring Boot:

```text
=== EMAIL TERKIRIM ===
Kepada : victim@example.com
Token  : <token-acak-1>
======================

=== EMAIL TERKIRIM ===
Kepada : attacker@example.com
Token  : <token-acak-2 atau sama tergantung implementasi loop>
======================
```

Pada pengujian ini, sistem menerima input email dalam bentuk array. Akibatnya, sistem memproses lebih dari satu alamat email dan mengirimkan token reset password ke email korban serta email attacker.

## Hasil Pengujian

Hasil pengujian menunjukkan bahwa endpoint reset password masih menerima parameter `email` dalam bentuk array/list. Kondisi ini menyebabkan sistem mengirim token reset password ke beberapa alamat email.

Secara keamanan, kondisi ini berbahaya karena attacker dapat menyisipkan email miliknya dalam request reset password. Jika token yang diterima attacker valid, maka attacker berpotensi menggunakan token tersebut untuk mengubah password akun korban.

## Kesimpulan

Celah ini terjadi karena validasi input pada parameter `email` belum membatasi format data yang diterima. Sistem seharusnya hanya menerima satu alamat email dalam bentuk string, bukan array/list.

Selain itu, sistem juga perlu memastikan bahwa token reset password hanya dikirim ke alamat email utama yang benar-benar terdaftar pada akun pengguna.

## Rekomendasi Perbaikan

Beberapa perbaikan yang dapat dilakukan:

1. Batasi tipe data `email` agar hanya menerima string, bukan array/list.
2. Tambahkan validasi format email pada request body.
3. Pastikan token reset password hanya dikirim ke email utama akun yang terdaftar.
4. Jangan mengirim token ke alamat email tambahan yang berasal dari request user.
5. Hindari menampilkan token reset password secara langsung pada log aplikasi production.
6. Gunakan mekanisme rate limiting untuk mencegah penyalahgunaan fitur forgot password.

## Catatan

Project ini dibuat untuk kebutuhan pembelajaran dan simulasi keamanan aplikasi. Kode ini tidak ditujukan untuk digunakan pada sistem production tanpa perbaikan validasi dan kontrol keamanan tambahan.
