package mod_6a;
import java.util.Scanner;

public class NilaiMahasiswa {
    String nim, nama, mataKuliah;
    double uts, uas, nilaiAkhir;
    
    public NilaiMahasiswa(String nim, String nama, String mataKuliah, double uts, double uas) {
        this.nim = nim;
        this.nama = nama;
        this.mataKuliah = mataKuliah;
        this.uts = uts;
        this.uas = uas;
    }

    public double hitungNilaiAkhir() {
        nilaiAkhir = (uts * uas) / 2;
        return nilaiAkhir;
    }
    
    public void tampilData() {
        System.out.println("\n===== DATA NILAI MAHASISWA =====");
        System.out.println("NIM          : " + nim);
        System.out.println("Nama         : " + nama);
        System.out.println("Mata Kuliah  : " + mataKuliah);
        System.out.println("Nilai UTS    : " + uts);
        System.out.println("Nilai UAS    : " + uas);
        System.out.println("Nilai Akhir  : " + nilaiAkhir);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("NIM          : ");
        String nim = input.nextLine();
        System.out.print("Nama         : ");
        String nama = input.nextLine();
        System.out.print("Mata Kuliah  : ");
        String mk = input.nextLine();
        System.out.print("Nilai UTS    : ");
        double uts = Double.parseDouble(input.nextLine());
        System.out.print("Nilai UAS    : ");
        double uas = Double.parseDouble(input.nextLine());

        NilaiMahasiswa mhs = new NilaiMahasiswa(nim, nama, mk, uts, uas);
        mhs.hitungNilaiAkhir();
        mhs.tampilData();

        input.close();
    }
}