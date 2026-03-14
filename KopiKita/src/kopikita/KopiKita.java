package kopikita;

import java.util.ArrayList;
import java.util.Scanner;

public class KopiKita {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Ini cara nyimpen 2 objek beda di 1 list (Polymorphism)
        ArrayList<PesananKopi> daftarPesanan = new ArrayList<>();
        boolean lanjut = true;

        while (lanjut) {
            System.out.println("=== SISTEM KASIR KEDAI KOPI KopiKita ===");
            System.out.println("1. Tambah Pesanan");
            System.out.println("2. Keluar");
            System.out.print("Pilih menu: ");
            String menu = scanner.nextLine(); // Pilihan menu [cite: 44]

            if (menu.equals("1")) {
                System.out.println("\n--- Data Pelanggan ---");
                System.out.print("Nama\t\t: ");
                String nama = scanner.nextLine();

                System.out.print("Nomor Meja\t: ");
                String inputMeja = scanner.nextLine();
                int nomorMeja;
                
                // Validasi Nomor Meja langsung 
                try {
                    nomorMeja = Integer.parseInt(inputMeja);
                } catch (NumberFormatException e) {
                    System.out.println("[ERROR] Nomor meja hanya boleh berisi angka!\n");
                    continue; // Langsung batalin dan balik ke menu awal [cite: 48]
                }

                System.out.println("\n--- Data Pesanan ---");
                System.out.print("Harga Dasar\t: ");
                int hargaDasar = 0;
                try {
                    hargaDasar = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("[ERROR] Harga dasar harus berupa angka!\n");
                    continue;
                }

                System.out.print("Jenis Kopi (1. Regular / 2. Spesial): ");
                String jenisKopi = scanner.nextLine(); // [cite: 50]

                // Blok try-catch untuk validasi harga <= 0 dari Exception custom lu
                try {
                    // Bikin objek pelanggan
                    Pelanggan pelanggan = new Pelanggan(nama, nomorMeja);
                    PesananKopi pesanan;

                    // Tentukan wujud kopi berdasarkan input [cite: 50]
                    if (jenisKopi.equals("1")) {
                        pesanan = new KopiRegular(hargaDasar, pelanggan);
                    } else if (jenisKopi.equals("2")) {
                        pesanan = new KopiSpesial(hargaDasar, pelanggan);
                    } else {
                        System.out.println("[ERROR] Pilihan jenis kopi tidak ada!\n");
                        continue;
                    }

                    // Kalau sukses, masukin ke array
                    daftarPesanan.add(pesanan);
                    System.out.println("[OK] Pesanan berhasil ditambahkan!\n");

                } catch (DataPesananTidakValidException e) {
                    // Tangkap pesan error dari class PesananKopi 
                    System.out.println("[ERROR] " + e.getMessage() + "\n");
                }

            } else if (menu.equals("2")) {
                lanjut = false; // Keluar dari loop while [cite: 44]
            } else {
                System.out.println("[ERROR] Menu tidak valid!\n");
            }
        }

        // TAMPILKAN REKAP SETELAH KELUAR [cite: 52]
        System.out.println("\n=== REKAP PESANAN ===");
        for (PesananKopi p : daftarPesanan) {
            // Ambil data pelanggan dari dalam objek pesanan
            System.out.println("Pelanggan\t: " + p.getPelanggan().getNama());
            System.out.println("Pesanan\t\t: " + p.getNamaKopi());
            System.out.println("Total\t\t: Rp " + p.hitungTotalHarga());

            // Pengecekan polymorphism buat Interface Refill
            // Maksudnya: "Apakah objek kopi ini punya 'sertifikat' Refill?"
            if (p instanceof Refill) {
                System.out.print("Refill\t\t: ");
                // Ubah bentuk (casting) p jadi Refill biar method-nya bisa dipanggil
                ((Refill) p).cetakInfoRefill(); 
            }
            System.out.println("-------------------------");
        }
        
        scanner.close();
    }
}