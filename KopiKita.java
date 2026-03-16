/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package kopikita;

/**
 *
 * @author USER
 */
import java.util.Scanner;
import java.util.ArrayList;
public class KopiKita {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int menu;
        ArrayList<Pelanggan> daftarPelanggan = new ArrayList<>();
        ArrayList<PesananKopi> daftarPesanan = new ArrayList<>();
        
        do{
            System.out.println("\n=== MENU KOPIKITA ===");
            System.out.println("1. Pesan Kopi");
            System.out.println("0. Keluar");
            System.out.println("Pilih menu : ");
            menu = input.nextInt();
            input.nextLine();
            
            if(menu == 1) {
                try {
                    System.out.println("Data Pelanggan");
                    System.out.println("Nama Pelanggan : ");
                    String nama = input.nextLine();
                    
                    System.out.println("Nomor Meja : ");
                    String nomorMeja = input.nextLine();
                    
                    if(!nomorMeja.matches("[0-9]+")){
                        throw new DataPesananTidakValidException("Nomor meja harus berupa angka");
                        
                    }
                    
                    System.out.println("Data Pesanan");
                    System.out.println("Harga Dasar : ");
                    double hargaDasar = input.nextDouble();
                    
                    System.out.println("Jenis Kopi : ");
                    System.out.println("1. Kopi Reguler");
                    System.out.println("2. Kopi Spesial");
                    System.out.println("Pilih : ");
                    int jenis  = input.nextInt();
                    input.nextLine();
                    
                    PesananKopi pesanan;
                    
                    if(jenis == 1){
                        pesanan = new KopiReguler(hargaDasar);
                    } else {
                        pesanan = new KopiSpesial(hargaDasar);
                    }
                    Pelanggan pelanggan = new Pelanggan(nama, nomorMeja);
                    
                    daftarPelanggan.add(pelanggan);
                    daftarPesanan.add(pesanan);
                    
                    System.out.println("\n=== PESANAN ===");
                    System.out.println("ID Pelanggan : " + pelanggan.getIdPelanggan());
                    System.out.println("Nama Pelanggan : " + pelanggan.getNama());
                    System.out.println("Nomor Meja : " + pelanggan.getNomorMeja());
                    System.out.println("Nama Kopi : " + pesanan.getNamaKopi());
                    System.out.println("Total harga : " + pesanan.hitungTotalHarga());
                    
                    if(pesanan instanceof Refill){
                        ((Refill) pesanan).cetakInfoRefill();
                    }
                } catch (DataPesananTidakValidException e){
                    System.out.println("Error : " + e.getMessage());
                }
            }
        }  while(menu != 0);
        System.out.println("\n=== REKAP SEMUA PESANAN ===");

        for(int i = 0; i < daftarPesanan.size(); i++){

            Pelanggan p = daftarPelanggan.get(i);
            PesananKopi pk = daftarPesanan.get(i);

            System.out.println("Nama Pelanggan : " + p.getNama());
            System.out.println("Nama Kopi : " + pk.getNamaKopi());
            System.out.println("Total Harga : " + pk.hitungTotalHarga());

            if(pk instanceof Refill){
                ((Refill) pk).cetakInfoRefill();
            }

            System.out.println();
        }
        System.out.println("Terima kasih");
    } 
}
