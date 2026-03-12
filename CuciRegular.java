/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laundrykita;

/**
 *
 * @author Indera
 */
public class CuciRegular extends PaketCuci {
// extends PaketCuci = mewarisi semua atribut dan method dari PaketCuci

    public CuciRegular(double hargaDasar) throws DataPaketTidakValidException {
    // constructor menerima hargaDasar dari user
    // throws diterusin karena super() di bawah bisa melempar exception

        super("Cuci Regular", hargaDasar);
        // super() = manggil constructor PaketCuci (induknya)
        // nama paket langsung di-set otomatis "Cuci Regular"
    }

    @Override
    public double hitungTotalBiaya() {
    // @Override = memberitahu bahwa method ini menggantikan milik PaketCuci
    
        return getHargaDasar();
        // total biaya regular = hargaDasar saja, tidak ada tambahan
    }
}
