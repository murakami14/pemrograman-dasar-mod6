// deklarasi kelas
public class VolumeBalok {
    // deklarasi method utama
    public static void main(String[] args) {
        double volume;
        // instan objek dari class balok
        Balok bl = new Balok();
        bl.panjang = 7;
        bl.lebar = 4;
        bl.tinggi = 5;
        //hitung
        volume = bl.panjang * bl.lebar * bl.tinggi;
        System.out.println("Volume Blok = " + volume + "Cm3");
        
    }
}