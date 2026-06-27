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

public class LaundryKita {

    static List<DataPelanggan> daftarPelanggan = new ArrayList<>();
    static List<PaketCuci> daftarPaket = new ArrayList<>();
    
    static int counter = 1;

    public static void main(String[] args) {
    
        Scanner sc = new Scanner(System.in);
        
        int pilihan;
        do {
        
            System.out.println("\n=== SISTEM MANAJEMEN LAUNDRY - LaundryKita ===");
            System.out.println("1. Tambah Pesanan\n2. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = Integer.parseInt(sc.nextLine().trim());
            
            if (pilihan == 1) tambahPesanan(sc);
            
        } while (pilihan != 2);
        
        tampilkanRekap();
        sc.close();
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
            
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Input harus berupa angka!");
        }
    }

    static void tampilkanRekap() {
        System.out.println("\n=========== REKAP PESANAN ===========");
        for (int i = 0; i < daftarPelanggan.size(); i++) {
        
            PaketCuci pk = daftarPaket.get(i);
            
            System.out.printf("Pelanggan : %s%nPaket     : %s%nTotal     : Rp %,.0f%n",
                daftarPelanggan.get(i).getNama(), pk.getNamaPaket(), pk.hitungTotalBiaya());

            if (pk instanceof LayananAntar) {
                System.out.print("Antar     : ");
                ((LayananAntar) pk).cetakInfoAntar();
            } else {
                System.out.println("Antar     : -");
            }
            
            System.out.println("--------------------------------------");
        }
        System.out.println("=====================================");
    }
}