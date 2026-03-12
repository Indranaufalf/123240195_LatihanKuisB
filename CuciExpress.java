/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laundrykita;

/**
 *
 * @author Indera
 */
public class CuciExpress extends PaketCuci implements LayananAntar {
// extends PaketCuci = mewarisi dari PaketCuci
// implements LayananAntar = wajib mengerjakan tugas dari interface LayananAntar

    public CuciExpress(double hargaDasar) throws DataPaketTidakValidException {
        super("Cuci Express", hargaDasar);
        // nama paket otomatis "Cuci Express"
    }

    @Override
    public double hitungTotalBiaya() {
        return getHargaDasar() + 20000;
        // total biaya express = hargaDasar + Rp20.000
    }

    @Override
    public void cetakInfoAntar() {
    // mengerjakan tugas yang diperintah interface LayananAntar
    
        System.out.println("Layanan Antar-Jemput Gratis LaundryKita");
        // isi method baru ditulis di sini
    }
}
