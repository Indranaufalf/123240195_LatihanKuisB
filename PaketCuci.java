/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laundrykita;

/**
 *
 * @author Indera
 */
public abstract class PaketCuci {
    private String namaPaket;
    private double hargaDasar;
    
    public PaketCuci(String namaPaket, double hargaDasar)
            throws DataPaketTidakValidException{
        if (hargaDasar <= 0){
            throw new DataPaketTidakValidException("Harga Dasar harus lebih dari 0");
        }
        this.namaPaket = namaPaket;
        this.hargaDasar = hargaDasar;
    }
    public String getNamaPaket() { return namaPaket; }
    public double getHargaDasar() { return hargaDasar; }

    public abstract double hitungTotalBiaya();
}
