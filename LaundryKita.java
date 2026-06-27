/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package laundrykita;

/**
 *
 * @author Indera
 */
import java.util.*;
// import = mengambil class dari package bawaan Java
// java.util.* = mengambil semua class di package util (ArrayList, Scanner, dll)

public class LaundryKita {

    static List<DataPelanggan> daftarPelanggan = new ArrayList<>();
    static List<PaketCuci> daftarPaket = new ArrayList<>();
    // List = tempat menyimpan banyak objek sekaligus
    // static = bisa diakses langsung tanpa buat objek LaundryKita
    // ArrayList = implementasi List yang bisa nambah/hapus data dinamis
    
    static int counter = 1;
    // counter untuk generate ID pelanggan (P001, P002, dst)

    public static void main(String[] args) {
    // titik awal program berjalan
    
        Scanner sc = new Scanner(System.in);
        // Scanner untuk membaca input dari keyboard
        
        int pilihan;
        do {
        // do-while = jalankan dulu, baru cek kondisinya
        // program terus looping sampai user pilih 2
        
            System.out.println("\n=== SISTEM MANAJEMEN LAUNDRY - LaundryKita ===");
            System.out.println("1. Tambah Pesanan\n2. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = Integer.parseInt(sc.nextLine().trim());
            // Integer.parseInt = ubah String input jadi angka int
            // trim() = buang spasi di awal dan akhir input
            
            if (pilihan == 1) tambahPesanan(sc);
            // kalau pilih 1, panggil method tambahPesanan
            
        } while (pilihan != 2);
        // terus looping selama bukan pilih 2
        
        tampilkanRekap();
        // setelah keluar loop, tampilkan rekap semua pesanan
        sc.close();
        // tutup Scanner, bebaskan memori
    }

    static void tambahPesanan(Scanner sc) {
        System.out.print("\n--- Data Pelanggan ---\nNama           : ");
        String nama = sc.nextLine().trim();

        System.out.print("Nomor Telepon  : ");
        String noTelp = sc.nextLine().trim();
        if (!noTelp.matches("\\d+")) {
            System.out.println("[ERROR] Nomor telepon hanya boleh berisi angka!");
            return;
        }

        System.out.print("\n--- Data Paket ---\nHarga Dasar : ");
        double harga;
        try {
            harga = Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Input harus berupa angka!");
            return;
        }

        // validasi langsung setelah input harga, sebelum nanya jenis paket
        if (harga <= 0) {
            System.out.println("[ERROR] Harga dasar harus lebih dari 0!");
            return;
        }

        System.out.print("Jenis Paket (1. Regular / 2. Express): ");
        int jenis;
        try {
            jenis = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Input harus berupa angka!");
            return;
        }

        try {
            PaketCuci paket = (jenis == 1) ? new CuciRegular(harga) :
                              (jenis == 2) ? new CuciExpress(harga) : null;

            if (paket == null) {
                System.out.println("[ERROR] Pilihan paket tidak valid!");
                return;
            }

            daftarPelanggan.add(new DataPelanggan(String.format("P%03d", counter++), nama, noTelp));
            daftarPaket.add(paket);
            System.out.println("[OK] Pesanan berhasil ditambahkan!");

        } catch (DataPaketTidakValidException e) {
            System.out.println("[ERROR] " + e.getMessage());
            // getMessage() = ambil pesan error yang dilempar dari PaketCuci
            
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Input harus berupa angka!");
            // NumberFormatException = error saat String tidak bisa diubah jadi angka
        }
    }

    static void tampilkanRekap() {
        System.out.println("\n=========== REKAP PESANAN ===========");
        for (int i = 0; i < daftarPelanggan.size(); i++) {
        // loop sebanyak jumlah pesanan yang tersimpan
        
            PaketCuci pk = daftarPaket.get(i);
            // ambil paket ke-i dari list
            
            System.out.printf("Pelanggan : %s%nPaket     : %s%nTotal     : Rp %,.0f%n",
                daftarPelanggan.get(i).getNama(), pk.getNamaPaket(), pk.hitungTotalBiaya());
            // printf = print dengan format tertentu
            // %s = String, %n = baris baru, %,.0f = angka desimal dengan pemisah ribuan

            if (pk instanceof LayananAntar) {
                System.out.print("Antar     : ");
                ((LayananAntar) pk).cetakInfoAntar();
            } else {
                System.out.println("Antar     : -");
            }
            // instanceof = cek apakah objek pk adalah jenis LayananAntar
            // kalau iya cast ke LayananAntar lalu panggil getInfoAntar()
            // kalau tidak, tampilkan "-"
            
            System.out.println("--------------------------------------");
        }
        System.out.println("=====================================");
    }
}