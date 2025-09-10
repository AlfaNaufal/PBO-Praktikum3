package id.ac.polban.service;

import id.ac.polban.model.Karyawan;
import id.ac.polban.model.Departement;

import java.util.Scanner;
import java.util.ArrayList;

public class Perkantoran {
    private static ArrayList<Karyawan> listKaryawan = new ArrayList<>();
    private static ArrayList<Departement> listDept = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int pilihan;

        do {
            tampilkanMenu();
            pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {
                case 1:
                    tambahDepartemen();
                    break;
                case 2:
                    tambahKaryawan();
                    break;
                case 3:
                    lihatDepartemen();
                    break;
                case 4:
                    lihatKaryawan();
                    break;
                case 5:
                    assignKaryawanKeDepartemen();
                    break;
                case 6:
                    lihatKaryawanPerDepartemen();
                    break;
                case 7:
                    tampilkanStatistik();
                    break;
                case 0:
                    System.out.println("Terima kasih, program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 0);

        scanner.close();
    }

    private static void tampilkanMenu() {
        System.out.println("\n|======= Manajemen Perkantoran =======|");
        System.out.println("  |=======   MENU UTAMA   =======|");
        System.out.println("1. Tambah Departemen");
        System.out.println("2. Tambah Karyawan");
        System.out.println("3. Lihat Departemen");
        System.out.println("4. Lihat Karyawan");
        System.out.println("5. Assign Karyawan ke Departemen");
        System.out.println("6. Lihat Karyawan per Departemen");
        System.out.println("7. Tampilkan Statistik");
        System.out.println("0. Keluar");
        System.out.print("Pilih menu: ");
    }

    private static void tambahDepartemen() {
        System.out.print("Masukkan Nama Departemen: ");
        String namaDept = scanner.nextLine();
        
        if (namaDept.trim().isEmpty()) {
            System.out.println("Nama departemen tidak boleh kosong!");
            return;
        }
        
        listDept.add(new Departement(namaDept));
        System.out.println("Departemen '" + namaDept + "' berhasil ditambahkan!");
    }

    private static void tambahKaryawan() {
        System.out.print("Nama: ");
        String nama = scanner.nextLine();
        
        if (nama.trim().isEmpty()) {
            System.out.println("Nama tidak boleh kosong!");
            return;
        }
        
        System.out.print("Umur: ");
        int umur = scanner.nextInt();
        scanner.nextLine();
        
        if (umur < 17 || umur > 65) {
            System.out.println("Umur harus antara 17-65 tahun!");
            return;
        }
        
        System.out.print("Jabatan: ");
        String jabatan = scanner.nextLine();
        System.out.print("Gaji: ");
        int gaji = scanner.nextInt();
        scanner.nextLine();

        if (gaji < 0) {
            System.out.println("Gaji tidak boleh negatif!");
            return;
        }

        listKaryawan.add(new Karyawan(nama, umur, jabatan, gaji));
        System.out.println("Karyawan '" + nama + "' berhasil ditambahkan!");
    }

    private static void lihatDepartemen() {
        System.out.println("\n========== Data Departemen ==========");
        if (listDept.isEmpty()) {
            System.out.println("Belum ada departemen yang terdaftar.");
        } else {
            for (Departement d : listDept) {
                System.out.println(d.getInfoDepartemen());
            }
        }
    }

    private static void lihatKaryawan() {
        System.out.println("\n========== Data Karyawan ==========");
        if (listKaryawan.isEmpty()) {
            System.out.println("Belum ada data karyawan.");
        } else {
            for (Karyawan k : listKaryawan) {
                System.out.println(k.getInfoKaryawan());
            }
        }
    }

    private static void assignKaryawanKeDepartemen() {
        if (listKaryawan.isEmpty() || listDept.isEmpty()) {
            System.out.println("Pastikan sudah ada karyawan dan departemen!");
            return;
        }

        lihatKaryawan();
        System.out.print("Pilih ID Karyawan: ");
        int idKaryawan = scanner.nextInt();
        scanner.nextLine();

        Karyawan karyawan = cariKaryawanById(idKaryawan);
        if (karyawan == null) {
            System.out.println("Karyawan tidak ditemukan!");
            return;
        }

        lihatDepartemen();
        System.out.print("Pilih ID Departemen: ");
        int idDept = scanner.nextInt();
        scanner.nextLine();

        Departement dept = cariDepartemenById(idDept);
        if (dept == null) {
            System.out.println("Departemen tidak ditemukan!");
            return;
        }

        dept.tambahKaryawan(karyawan);
        System.out.println("Karyawan " + karyawan.getNama() + 
                          " berhasil di-assign ke departemen " + dept.getDeptName());
    }

    private static void lihatKaryawanPerDepartemen() {
        if (listDept.isEmpty()) {
            System.out.println("Belum ada departemen yang terdaftar.");
            return;
        }

        System.out.println("\n===== Karyawan per Departemen =====");
        for (Departement dept : listDept) {
            System.out.println("\nDepartemen: " + dept.getDeptName());
            if (dept.getDaftarKaryawan().isEmpty()) {
                System.out.println("  - Belum ada karyawan");
            } else {
                for (Karyawan k : dept.getDaftarKaryawan()) {
                    System.out.println("  - " + k.getNama() + " (" + k.getJabatan() + ")");
                }
            }
        }
    }

    private static void tampilkanStatistik() {
        System.out.println("\n========== Statistik Perkantoran ==========");
        System.out.println("Total Departemen: " + Departement.getTotalDepartemen());
        System.out.println("Total Karyawan: " + Karyawan.getTotalKaryawan());
        
        if (!listKaryawan.isEmpty()) {
            int totalGaji = listKaryawan.stream().mapToInt(Karyawan::getGaji).sum();
            double rataGaji = (double) totalGaji / listKaryawan.size();
            System.out.println("Total Gaji Semua Karyawan: Rp " + totalGaji);
            System.out.println("Rata-rata Gaji: Rp " + String.format("%.2f", rataGaji));
        }
    }

    private static Karyawan cariKaryawanById(int id) {
        for (Karyawan k : listKaryawan) {
            if (k.getId() == id) {
                return k;
            }
        }
        return null;
    }

    private static Departement cariDepartemenById(int id) {
        for (Departement d : listDept) {
            if (d.getDeptId() == id) {
                return d;
            }
        }
        return null;
    }
}