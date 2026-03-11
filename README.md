1. A Love Letter from Gibekkk
Deskripsi:
Program ini menyimulasikan sistem penjadwalan layanan pos untuk mengirimkan pesan secara akurat bagi mahasiswa '25 IMT. Sistem melacak pergerakan surat melalui tiga fase: menunggu jadwal (pending), masuk dalam antrean kurir (queued), dan berhasil terkirim (sent).

Cara Kerja:
1. Program berjalan menggunakan perulangan waktu (while) hingga semua surat berpindah ke daftar sent.
2. Surat berpindah dari pending ke queued jika waktu simulasi saat ini sama dengan nilai prioritas surat tersebut.
3. Proses Pengiriman: Setiap detik, durasi surat di dalam antrean (queued) akan berkurang; jika mencapai 0, surat dinyatakan terkirim.
4. Menggunakan perulangan mundur (for dari size-1 ke 0) saat menghapus elemen dari ArrayList untuk menghindari IndexOutOfBoundsException atau elemen yang terlewati.

Constraints:
- Jumlah surat (n): 0 < n <= 100.
- Durasi pengiriman: 1 <= duration <= 100.
- Nilai prioritas: 0 <= priority <= 100, di mana angka lebih rendah dikirim lebih cepat.

2. Respin with The Great Kasmir
Deskripsi:
Tantangan dari "The Great Kasmir" untuk menentukan jenis struktur data yang digunakan berdasarkan pola operasi penambahan (add) dan pengambilan (take out) data.

Cara Kerja:
1. Program menjalankan tiga simulasi sekaligus menggunakan Stack (LIFO), Queue (FIFO), dan PriorityQueue.
2. Variabel boolean (isStack, isQueue, isPQ) akan berubah menjadi false jika hasil operasi take out dari struktur data asli tidak cocok dengan nilai yang diberikan pada input.
3. Jika lebih dari satu struktur data yang valid (misalnya input cocok untuk Stack sekaligus Priority Queue), maka output akan menghasilkan "tidak yakin".

Constraints:
- 1 <= line length <= 10^3

3. Door Response
Deskripsi:
Program untuk mengatur antrean mahasiswa yang ingin melakukan konsultasi atau respin. Setiap mahasiswa diberikan sejumlah kesempatan (chances) tertentu untuk mencoba.

Cara kerja:
1. Menggunakan dua buah Queue (nameQueue dan chanceQueue) yang berjalan selaras untuk menyimpan nama mahasiswa dan sisa kesempatan mereka secara terpisah.
2. Mahasiswa yang telah mencoba namun masih memiliki sisa kesempatan (chance > 0) akan dicetak dengan status "Try Again" dan dimasukkan kembali ke bagian belakang antrean.
3. Jika kesempatan habis (chance == 0), mahasiswa akan mendapatkan status "Get Out" dan benar-benar keluar dari sistem antrean.

Constraints:
- 5 < line < 20
- Name must be string
- 1 <= number of changes <= 10

4. Greedy Diamond Heights Park Ride
Deskripsi:
Simulasi antrean wahana di Diamond Heights Park (dekat UC Makassar) yang memiliki aturan "siapa yang punya uang paling banyak, dia yang pertama".

Cara Kerja:
1. Menggunakan kelas Visitor untuk membungkus data nama dan jumlah uang ke dalam satu objek tunggal.
2. Sesuai permintaan manajer parkir, siapa pun pengunjung bernama "Jeff" akan langsung dikeluarkan (filter out) dan tidak dimasukkan ke dalam daftar antrean.
3. Menggunakan Collections.sort dengan Comparator kustom untuk mengurutkan pengunjung berdasarkan jumlah uang dari yang terbesar ke yang terkecil.
4. Jika dua orang memiliki jumlah uang yang sama, urutan mereka tidak berubah (tetap bersebelahan sesuai urutan kedatangan asli).

Constraints:
- Number of visitors: 1 < n < 1000
- Number of money: 1 < n < 100
- Names must be in string
- Both visitors and money must be int