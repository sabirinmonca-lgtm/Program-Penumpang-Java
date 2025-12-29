
package javaapplication4;

import java.util.Scanner;

//==Abstract Class==
abstract class Penumpang {

    protected String nama;
    protected String noTiket;
    
    public Penumpang(String nama, String noTiket) {
        this.nama = nama;
        this.noTiket = noTiket;
    }
    
    //method abstract
    public abstract double hitungHargaTiket();
    
    public void tampilkanData() {
        System.out.println("Nama       :" + nama);
        System.out.println("No Tiket   :" + noTiket);
        System.out.println("Harga Tiket: Rp" + hitungHargaTiket());
    }
    
    //overloading
    public void tampilkanData(String jenis) {
        tampilkanData();
        System.out.println("Jenis      :" + jenis);
    }
    
    
}
//Subclass Reguler
class PenumpangReguler extends Penumpang {
    public PenumpangReguler(String nama, String noTiket) {
        super(nama,noTiket);
        
    }
    
    //overriding
    @Override
    public double hitungHargaTiket(){
        return 50000;
    }
}
//Subclass VIP
class PenumpangVIP extends Penumpang {
    public PenumpangVIP(String nama, String noTiket) {
        super(nama, noTiket);
    }
    
    //overriding
    @Override
    public double hitungHargaTiket() {
        return 100000;
    }
}
//Class Input
class InputPenumpang {
    protected Scanner input = new Scanner(System.in);
    
    public  String inputNama() {
        System.out.println("Masukkan Nama Penumpang : ");
        return input.nextLine();
    }
    public String inputNoTiket() {
        System.out.println("Masukkan No Tiket       :  ");
        return input.nextLine();
    }
    public int inputJenis() {
        System.out.println("Masukkan Jenis Penumpang (1= reguler, 2= VIP");
        return input.nextInt();
    }
}
//main class
public class Main {
    public static void main(String[] args) {
        
        // objek untuk input
        InputPenumpang ip = new InputPenumpang();
        
        // ===== MENGAMBIL INPUT PENGGUNA =====
        String nama = ip.inputNama();
        String noTiket = ip.inputNoTiket();
        int jenis = ip.inputJenis();
        
        //// ===== MEMBUAT OBJEK PENUMPANG (Polimorfisme) ====
        Penumpang penumpang;
        
        if(jenis == 1) {
            penumpang = new PenumpangReguler(nama,noTiket);
            // ===== MENAMPILKAN DATA PENUMPANG =====
            penumpang.tampilkanData("Reguler");
            
        } else if(jenis == 2) {
            penumpang = new PenumpangVIP(nama, noTiket);
            // ===== MENAMPILKAN DATA PENUMPANG =====
            penumpang.tampilkanData("VIP");
            
        } else {
            System.out.println("Jenis Penumpang Tidak Valid!");
        }
    }

}
