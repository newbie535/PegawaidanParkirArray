/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dikelas.pegawaidanparkir.model;

/**
 *
 * @author Asus TUF
 */
public class ArrayParkir {
    private Kendaraan[] daftarKendaraan;
    private int jumlah;

    public ArrayParkir() {
        jumlah = 0;
        daftarKendaraan = new Kendaraan[0];
    }

    public ArrayParkir(int jumlah) {
        this.jumlah = jumlah;
        daftarKendaraan = new Kendaraan[jumlah];
    }

    public Kendaraan getKendaraan(int index) {
        if (index >= 0 && index < jumlah) {
            return daftarKendaraan[index];
        }
        return null;
    }

    public void setKendaraan(int index, Kendaraan kendaraan) {
        if (index >= 0 && index < jumlah) {
            daftarKendaraan[index] = kendaraan;
        }
    }

    public int getJumlah() {
        return jumlah;
    }

    // Menambahkan 1 kendaraan baru ke dalam array (ekspansi kapasitas +1)
    public void tambahKendaraan(Kendaraan kendaraan) {
        Kendaraan[] arrayBaru = new Kendaraan[jumlah + 1];
        for (int i = 0; i < jumlah; i++) {
            arrayBaru[i] = daftarKendaraan[i];
        }
        arrayBaru[jumlah] = kendaraan;
        daftarKendaraan = arrayBaru;
        jumlah++;
    }
}
