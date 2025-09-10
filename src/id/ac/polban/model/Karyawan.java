package id.ac.polban.model;

public class Karyawan {
    private int id;
    private String nama;
    private int umur;
    private String jabatan;
    private int gaji;
    private static int karyawanCounter = 0;
    
    private Departement departement;

    public Karyawan(String nama, int umur, String jabatan, int gaji) {
        karyawanCounter++;
        this.id = karyawanCounter;
        this.nama = nama;
        this.umur = umur;
        this.jabatan = jabatan;
        this.gaji = gaji;
    }
    
    public Karyawan(String nama, int umur, String jabatan, int gaji, Departement departement) {
        this(nama, umur, jabatan, gaji);
        this.departement = departement;
    }

    public int getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public int getUmur() {
        return umur;
    }

    public String getJabatan() {
        return jabatan;
    }

    public int getGaji() {
        return gaji;
    }
    
    public Departement getDepartement() {
        return departement;
    }

    public void setNama(String newNama) {
        this.nama = newNama;
    }

    public void setUmur(int newUmur) {
        this.umur = newUmur;
    }

    public void setJabatan(String newJabatan) {
        this.jabatan = newJabatan;
    }

    public void setGaji(int newGaji) {
        this.gaji = newGaji;
    }
    
    public void setDepartement(Departement departement) {
        this.departement = departement;
    }

    public static int getTotalKaryawan() {
        return karyawanCounter;
    }
    
    public String getInfoKaryawan() {
        String deptInfo = (departement != null) ? departement.getDeptName() : "Belum ada departemen";
        return String.format("ID: %d | Nama: %s | Umur: %d | Jabatan: %s | Gaji: %d | Departemen: %s", 
                            id, nama, umur, jabatan, gaji, deptInfo);
    }
    
    @Override
    public String toString() {
        return getInfoKaryawan();
    }
}