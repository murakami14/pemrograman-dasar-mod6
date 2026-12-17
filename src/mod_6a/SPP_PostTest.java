package mod_6a;
public class SPP_PostTest {

    String nama, nim;
    int sks;
    int biaya_1sks;

    public SPP_PostTest(String nilai_nama, String nilai_nim, int nilai_sks, int nilai_biaya) {
        this.nama = nilai_nama;
        this.nim = nilai_nim;
        this.sks = nilai_sks;
        this.biaya_1sks = nilai_biaya;
    }

    public int hitung() {
        return sks * biaya_1sks;
    }
}