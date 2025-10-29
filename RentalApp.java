import java.util.Scanner;

/**
 * Kelas RentalApp berfungsi sebagai antarmuka utama (main class)
 * untuk menjalankan program penyewaan peralatan melalui tampilan konsol.
 *
 * <p>
 * Kelas ini meminta input dari pengguna, membuat objek {@link EquipmentRental},
 * dan memanggil metode untuk menampilkan nota penyewaan.
 * </p>
 *
 * @author [Gilang saputra]
 * @version 1.0
 * @since 2025-10-29
 */
public class RentalApp {
    

    /**
     * Metode utama (entry point) untuk menjalankan program penyewaan.
     * Program akan meminta input dari pengguna dan menampilkan hasil nota penyewaan.
     *
     * @param args argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=====================================");
        System.out.println("     APLIKASI PENYEWAAN PERALATAN");
        System.out.println("=====================================\n");

        System.out.print("Masukkan Nama Pelanggan : ");
        String nama = input.nextLine();

        System.out.print("Masukkan Jenis Alat     : ");
        String alat = input.nextLine();

        System.out.print("Masukkan Harga per Hari : ");
        double harga = input.nextDouble();

        System.out.print("Masukkan Lama Sewa (hari): ");
        int lama = input.nextInt();

        // Membuat objek penyewaan
        EquipmentRental rental = new EquipmentRental(nama, alat, harga, lama);

        // Menampilkan nota penyewaan
        rental.tampilkanNota();

        input.close();
    }
}
