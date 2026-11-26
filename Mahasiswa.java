/*DAFFA MAULANA RAZAKY
NIM : 2902858143 */

import java.util.Locale; // saya mengambil class Locale dari java.util agar desimal menggunakan "."

// Class Mahasiswa yang terdiri dari nama, nim, dan jurusan dengan String dan ipk dengan double
public class Mahasiswa {
    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;
    
    //Constructor, untuk membuat data yang dimasukkan disimpan per-Object(Mahasiswa) dengan parameter
    public Mahasiswa(String nama,String nim, String jurusan, double ipk){ 
        this.nama=nama;             //this adalah object nya sendiri, nama yang dikanan adalah nama dari parameter new Mahasiswa
        this.nim=nim;
        this.jurusan=jurusan;
        this.ipk=ipk;
    }

    //Method tampilkan info
    public void tampilkanInfo(){
        
        System.out.println("Nama: "+ nama);
        System.out.println("NIM: "+ nim);
        System.out.println("Jurusan: "+ jurusan);
        System.out.printf(Locale.US,"IPK: %.2f\n", ipk); // disini saya menggunakan printf karena membutuhkan output yang berformat, agar pada saat output yang terlihat 2 angka dibelakang koma
        System.out.println("Status: "+ cekKelulusan());
        System.out.println("Predikat: "+ hitungPredikat());
        System.out.println(); //newline agar terpisah rapi setiap data siswanya
    }
    //getset untuk membaca dan merubah IPK 
    public double getIpk(){
        return ipk;
    }
    public void setIpk(double newIpk){
        ipk = newIpk;
    }

    //Method cek kelulusan. Disini saya menggunakan if else untuk menentukan Status lulus atau tidak
    public String cekKelulusan(){
        if(ipk>=3.00){
           return "Lulus"; 
        } else{
            return  "Belum Lulus";
        }
    }
    //update ipk adalah method untuk mengubah ipk dengan memanggil set ipk. jika kta menggunakan setter kita juga bisa menambah aturan pada saat pengubahan ipk
    public void updateIpk(double ipkBaru) {
        setIpk(ipkBaru);
    }

    //Getter NIM untuk melakukan string compare di main
    public String getNim(){
        return nim;
    }

    //Predikat. Saya menggunakan cara if, else if, dan else untuk menentukan Predikatnya dengan cara if dari IPK terbesar ke terkecil. jika terbalik akan logic error.
    public String hitungPredikat(){
        if(ipk>=3.75){
            return "Dengan Pujian";
        } else if(ipk>=3.50){
            return "Sangat Memuaskan";
        } else if(ipk>=3.00){
            return "Memuaskan";
        }else{
            return "Perlu Perbaikan";
        }
    }
}
