/**
 * Kelas EquipmentRental digunakan untuk menyimpan data penyewaan alat
 * serta melakukan perhitungan total biaya sewa.
 *
 * <p>
 * Program ini dibuat untuk mendukung aplikasi penyewaan peralatan sederhana,
 * dengan menerapkan konsep Pemrograman Berorientasi Objek (OOP)
 * seperti enkapsulasi dan pembuatan objek.
 * </p>
 *
 * @author [Gilang saputra]
 * @version 1.0
 * @since 2025-10-29
 */
public class EquipmentRental {
    /** Nama pelanggan yang menyewa peralatan. */
    private String namaPelanggan;

    /** Jenis alat yang disewa. */
    private String jenisAlat;

    /** Harga sewa per hari. */
    private double hargaPerHari;

    /** Lama penyewaan dalam satuan hari. */
    private int lamaSewa;

    /**
     * Konstruktor untuk membuat objek penyewaan baru.
     *
     * @param namaPelanggan nama pelanggan yang melakukan penyewaan
     * @param jenisAlat jenis alat yang disewa
     * @param hargaPerHari harga sewa alat per hari
     * @param lamaSewa lama penyewaan dalam hari
     */
    public EquipmentRental(String namaPelanggan, String jenisAlat, double hargaPerHari, int lamaSewa) {
        this.namaPelanggan = namaPelanggan;
        this.jenisAlat = jenisAlat;
        this.hargaPerHari = hargaPerHari;
        this.lamaSewa = lamaSewa;
    }

    /**
     * Menghitung total biaya sewa berdasarkan harga per hari dan lama sewa.
     *
     * @return total biaya sewa
     */
    public double hitungTotalBiaya() {
        return hargaPerHari * lamaSewa;
    }

    /**
     * Menampilkan nota penyewaan dalam format teks.
     * Metode ini akan mencetak detail pelanggan, alat, dan total biaya.
     */
    public void tampilkanNota() {
        System.out.println("\n-------------------------------------");
        System.out.println("           NOTA PENYEWAAN");
        System.out.println("-------------------------------------");
        System.out.println("Nama Pelanggan : " + namaPelanggan);
        System.out.println("Jenis Alat     : " + jenisAlat);
        System.out.println("Lama Sewa      : " + lamaSewa + " Hari");
        System.out.printf("Harga per Hari : Rp %.0f\n", hargaPerHari);
        System.out.println("-------------------------------------");
        System.out.printf("Total Bayar    : Rp %.0f\n", hitungTotalBiaya());
        System.out.println("-------------------------------------");
        System.out.println("\nTerima kasih telah menggunakan layanan kami!");
    }

    // Getter dan Setter (opsional jika dibutuhkan)

    /**
     * Mengambil nama pelanggan.
     *
     * @return nama pelanggan
     */
    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    /**
     * Mengubah nama pelanggan.
     *
     * @param namaPelanggan nama pelanggan baru
     */
    public void setNamaPelanggan(String namaPelanggan) {
        this.namaPelanggan = namaPelanggan;
    }

    /**
     * Mengambil jenis alat.
     *
     * @return jenis alat
     */
    public String getJenisAlat() {
        return jenisAlat;
    }

    /**
     * Mengubah jenis alat.
     *
     * @param jenisAlat jenis alat baru
     */
    public void setJenisAlat(String jenisAlat) {
        this.jenisAlat = jenisAlat;
    }

    /**
     * Mengambil harga sewa per hari.
     *
     * @return harga per hari
     */
    public double getHargaPerHari() {
        return hargaPerHari;
    }

    /**
     * Mengubah harga sewa per hari.
     *
     * @param hargaPerHari harga sewa baru
     */
    public void setHargaPerHari(double hargaPerHari) {
        this.hargaPerHari = hargaPerHari;
    }

    /**
     * Mengambil lama sewa.
     *
     * @return lama sewa dalam hari
     */
    public int getLamaSewa() {
        return lamaSewa;
    }

    /**
     * Mengubah lama sewa.
     *
     * @param lamaSewa lama sewa baru dalam hari
     */
    public void setLamaSewa(int lamaSewa) {
        this.lamaSewa = lamaSewa;
    }
}
