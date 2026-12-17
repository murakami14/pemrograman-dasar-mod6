package mod_6a;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BayarSPP_PostTest {
    public static void main(String args[]) throws IOException {
        String nama, nim;
        int sks, biaya;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.printf("%-18s: ", "NAMA");        nama = br.readLine();
        System.out.printf("%-18s: ", "NIM");         nim = br.readLine();
        System.out.printf("%-18s: ", "JML SKS");     sks = Integer.parseInt(br.readLine());
        System.out.printf("%-18s: ", "BIAYA / SKS"); biaya = Integer.parseInt(br.readLine());

        SPP_PostTest bayar = new SPP_PostTest(nama, nim, sks, biaya);
        System.out.println("\n---------- PROGRAM PERHITUNGAN BIAYA SKS ----------\n");
        System.out.printf("%-18s: %s%n", "NAMA", bayar.nama);
        System.out.printf("%-18s: %s%n", "NIM", bayar.nim);
        System.out.printf("%-18s: %d%n", "JML SKS", bayar.sks);
        System.out.printf("%-18s: %d%n", "BIAYA / SKS", bayar.biaya_1sks);
        System.out.printf("%-18s: %d%n", "TOTAL BIAYA SKS", bayar.hitung());
        System.out.println("\n\n---------- TERIMAKASIH ----------\n");
    }
}