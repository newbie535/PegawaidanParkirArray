/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dikelas.pegawaidanparkir.model;

/**
 *
 * @author Asus TUF
 */
public class ArrayPegawai {
       private Pegawai[] daftarPegawai;
    private int jumlah;

    public ArrayPegawai() {
        jumlah = 0;
        daftarPegawai = new Pegawai[0];
    }

    public ArrayPegawai(int jumlah) {
        this.jumlah = jumlah;
        daftarPegawai = new Pegawai[jumlah];
        for (int i = 0; i < jumlah; i++) {
            daftarPegawai[i] = new Pegawai();
        }
    }

    public Pegawai getPegawai(int index) {
        if (index >= 0 && index < jumlah) {
            return daftarPegawai[index];
        }
        return null;
    }

    public void setPegawai(int index, Pegawai pegawai) {
        if (index >= 0 && index < jumlah) {
            daftarPegawai[index] = pegawai;
        }
    }

    public int getJumlah() {
        return jumlah;
    }

    // Menambahkan 1 pegawai baru ke dalam array (ekspansi kapasitas +1)
    public void tambahPegawai(Pegawai pegawai) {
        Pegawai[] arrayBaru = new Pegawai[jumlah + 1];
        for (int i = 0; i < jumlah; i++) {
            arrayBaru[i] = daftarPegawai[i];
        }
        arrayBaru[jumlah] = pegawai;
        daftarPegawai = arrayBaru;
        jumlah++;
    }

    public int hitungGajiPokok(int gol) {
        switch (gol) {
            case 1: return 150000;
            case 2: return 200000;
            case 3: return 400000;
            case 4: return 500000;
            default: return 0;
        }
    }

    public int hitungTarifLembur(int gol) {
        switch (gol) {
            case 1: return 50000;
            case 2: return 75000;
            case 3: return 150000;
            case 4: return 200000;
            default: return 0;
        }
    }

    public int hitungJamLembur(Waktu lamaKerja) {
        int detikKerja = lamaKerja.keDetik();
        if (detikKerja < 8 * 3600) {
            return 0;
        }
        return (detikKerja - 8 * 3600) / 3600;
    }

    public int hitungTotalGaji(Pegawai pegawai) {
        Waktu kalkulator = new Waktu();
        Waktu lamaKerja = kalkulator.selisihReturn(pegawai.getDatang(), pegawai.getPulang());

        int gajiPokok = hitungGajiPokok(pegawai.getGol());
        int jamLembur = hitungJamLembur(lamaKerja);
        int gajiLembur = jamLembur * hitungTarifLembur(pegawai.getGol());

        return gajiPokok + gajiLembur;
    }

    public double hitungRataRata() {
        if (jumlah == 0) return 0;
        long total = 0;
        for (int i = 0; i < jumlah; i++) {
            total += hitungTotalGaji(daftarPegawai[i]);
        }
        return (double) total / jumlah;
    }

    public int cariTertinggi() {
        if (jumlah == 0) return 0;
        int tertinggi = hitungTotalGaji(daftarPegawai[0]);
        for (int i = 1; i < jumlah; i++) {
            int total = hitungTotalGaji(daftarPegawai[i]);
            if (total > tertinggi) tertinggi = total;
        }
        return tertinggi;
    }

    public int cariTerendah() {
        if (jumlah == 0) return 0;
        int terendah = hitungTotalGaji(daftarPegawai[0]);
        for (int i = 1; i < jumlah; i++) {
            int total = hitungTotalGaji(daftarPegawai[i]);
            if (total < terendah) terendah = total;
        }
        return terendah;
    }
}
