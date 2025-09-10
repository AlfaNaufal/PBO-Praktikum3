package id.ac.polban.model;

import java.util.ArrayList;
import java.util.List;

public class Departement {
    private int deptId;
    private String deptName;
    private static int deptCounter = 0;
    

    private List<Karyawan> daftarKaryawan;

    public Departement(String deptName) {
        deptCounter++;
        this.deptId = deptCounter;
        this.deptName = deptName;
        this.daftarKaryawan = new ArrayList<>();
    }

    public int getDeptId() {
        return deptId;
    }

    public String getDeptName() {
        return deptName;
    }
    
    public List<Karyawan> getDaftarKaryawan() {
        return new ArrayList<>(daftarKaryawan);
    }

    public void setDeptName(String newDeptName) {
        this.deptName = newDeptName;
    }
    
    public void tambahKaryawan(Karyawan karyawan) {
        if (karyawan != null && !daftarKaryawan.contains(karyawan)) {
            daftarKaryawan.add(karyawan);
            karyawan.setDepartement(this);
        }
    }
    
    public boolean hapusKaryawan(Karyawan karyawan) {
        if (daftarKaryawan.remove(karyawan)) {
            karyawan.setDepartement(null);
            return true;
        }
        return false;
    }
    
    public int getJumlahKaryawan() {
        return daftarKaryawan.size();
    }
    
    public static int getTotalDepartemen() {
        return deptCounter;
    }
    
    public String getInfoDepartemen() {
        return String.format("ID: %d | Nama: %s | Jumlah Karyawan: %d", 
                            deptId, deptName, getJumlahKaryawan());
    }
    
    @Override
    public String toString() {
        return getInfoDepartemen();
    }
}