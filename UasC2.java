import java.util.Scanner;

import javax.sound.sampled.SourceDataLine;

public class UasC2 {

    public class Main {

        Scanner sc = new Scanner(System.in);
        String[] jumlahData = new String[2];
        String[] namaPenyewa = new String[2];
        String[] jenisKendaraan = new String[3];
        Double[] jumlahHari = new Double[5];
        Double[] totalBiaya = new Double [2];
        boolean penentuanTarif = false;

        public void tampilkanMenu() {
        System.out.println("\nSISTEM PENYEWAAN KENDARAAN");
        System.out.println("1. Mencatat Penyewaan Kendaraan");
        System.out.println("2. Menampilkan Seluruh Data Penyewaan");
        System.out.println("3. Menampilkan Ringkasan Rental");
        System.out.println("4. Keluar dari Program");
    }
        public int inputPilihan() {
        try {
            int pilihan = sc.nextInt();
            sc.nextLine();
            return pilihan;
        } catch (Exception e) {
            sc.nextLine();
            return -1;

        for (int i = 0; i < 2; i++) {
            System.out.println("Data Penyewaan ke-" + jumlahData + (i + 1) + ": + ");
            sc.nextLine();

            System.out.print("Jenis Kendaraan (Motor/Mobil/Minibus): ");
            sc.nextLine();

            System.out.print("Jumlah Hari Sewa: ");
            sc.nextInt();
            i--;
        }
        System.out.println("Data penyewa berhasil disimpan.");
        }

        public double HitungBiayaSewa(String jenisKendaraan, Double lamaSewa) {
        double tarif = 0;

        public void inputHitungBiayaSewa() {
            if (!dataDisimpan) {
                System.out.println("Data belum tersedia. Silakan input data terlebih dahulu.");
            return;
        } else {}
    
        }

        public boolean tanyaUlangi() {
        System.out.print("\nApakah ingin mengulang program? (ya/tidak): ");
        String jawab = sc.nextLine().toLowerCase();

        while (!jawab.equals("ya") && !jawab.equals("tidak")) {
            System.out.print("Input tidak valid. Masukkan 'ya' atau 'tidak': ");
            jawab = sc.nextLine().toLowerCase();
        }

        return jawab.equals("ya");
    }

    public static void main(String[] args) {
        Main obj = new Main();

        boolean lanjut = true;


        static doubleHitungBiaya(String jenisKendaraan, Double lamaSewa) {
        double tarif = 0;
        }

        switch (Pilihan()) {
            case "motor":
                tarif = 75.000;
                break;
            case "mobil":
                tarif = 25.0000;
                break;
            case "minibus":
                tarif = 400.000;

                break;
            default:
                System.out.println("Jenis kendaraan tidak valid!");
        }
         double total = tarif * lamaSewa;

        if (lamaSewa > 3) {
            total = total - (0.15 * total);
        }
    }{}
        return total;
    }
    static String tentukanKategori(double total) {
        if (total < 300000) {
            return "Ekonomis";
        } else if (total <= 750000) {
            return "Standar";
        } else {
            return "Premium";
        }
        System.out.println("Tampilkan Data");
        return;
    }

        static void tampilData() {
        if (jumlahData == 0) {
            System.out.println("Belum ada data penyewaan.");
            return;
        }

        System.out.println("\nDATA PENYEWAAN");
        for (int i = 0; i < jumlahData; i++) {
            System.out.println((i + 1) + ". " + nama[i] +
                    " | " + jenis[i] +
                    " | " + hari[i] + " hari" +
                    " | Rp" + totalBiaya[i] +
                    " | " + kategori[i]);

                     }

    public void ringkasanRental() {
        if (jumlahData == 0) {
            System.out.println("Ringkasan belum dapat ditampilkan.");
            return;
        }

        double totalSemua = 0;
        for (int i = 0; i < jumlahData; i++) {
            totalSemua += totalBiaya[i];
        }

        double rataRata = totalSemua / jumlahData;
        
        System.out.println("Ringkasan   Data Rental");
        System.out.println("Total Penyewaan: " + jumlahData);
        System.out.println("Rata-rata Biaya Sewa: Rp" + rataRata);

        switch (pilihan) {
                case 1:
                    inputPenyewaan();
                    break;
                case 2:
                    tampilData();
                    break;
                case 3:
                    ringkasanRental();
                    break;
                case 4:
                    keluarProgram();
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
         while (pilihan != 4);
            obj.tampilkanMenu();
            int pilihan = obj.inputPilihan();
    }
    }
         static void keluarProgram() {
        System.out.println("Terima kasih telah menggunakan program.");
        System.out.println("Total penyewaan tercatat: " + "jumlahData");
        System.out.println("Program berhenti");

               }
             }
        }
      
 

    



