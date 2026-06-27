/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laundrykita;

/**
 *
 * @author Indera
 */

public class DataPelanggan {

    private String idPelanggan;
    private String nama;
    private String nomorTelepon;

    public DataPelanggan(String idPelanggan, String nama, String nomorTelepon) {
    
        this.idPelanggan = idPelanggan;
        this.nama = nama;
        this.nomorTelepon = nomorTelepon;
    }

    public String getIdPelanggan() { return idPelanggan; }
    public String getNama()         { return nama; }
    public String getNomorTelepon() { return nomorTelepon; }
}
