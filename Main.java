import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        //membuat array untuk menyimpan data mahasiswa
        Mahasiswa[] daftar = new Mahasiswa[5];
        //disini data mahasiswa dimasukkan sesuai slot
        System.out.println("====Data Mahasiswa====");
        daftar[0] = new Mahasiswa("Andi Pratama", "2440001", "Teknik Informatika", 3.75);
        daftar[1] = new Mahasiswa("Budi Santoso", "2440002", "Sistem Informasi", 3.40);
        daftar[2] = new Mahasiswa("Citra Lestari", "2440003", "Teknik Informatika", 3.90);
        daftar[3] = new Mahasiswa("Joni Suhartono", "2440004", "Teknik Industri", 3.00);
        daftar[4] = new Mahasiswa("Bulan Suci", "2440005", "Akuntansi", 3.20);
        //loop untuk menampilkan seluruh data mahasiswa
        for(int i =0; i<5; i++){
            daftar[i].tampilkanInfo();
        }
    
    //scanner input  untuk menyimpan data yang dimasukkan user
    Scanner input = new Scanner(System.in);
    //menggunakan Locale.US agar dapat menggunakan "."untuk desimal
    input.useLocale(Locale.US);

    System.out.print("Masukkan NIM mahasiswa yang ingin diupdate: ");
    String nimInput = input.nextLine();
    // disini saya menggunakan boolean untuk mencari tahu apakah nimyang dimasukkan user itu ada atau tidak
    boolean ditemukan = false;
    System.out.println();
    
    /*didalam loop ini saya menggunakan if dengan parameret mengcompare string nim menggunakan equals. 
    Jika NIM ada maka variable ditemukan dirubah jadi false, dansetelah itu user diminta input IPK baru
    Setelah itu data disimpan di ipkBaru.
    lalu object yang dituju diubah data IPK-nya menggunakan method updateIpk, dan diberi pemberitahuan "Data berhasil diperbarui"
    Setelah itu data tampilkan.*/
    for(int i=0;i<5;i++){
       if(daftar[i].getNim().equals(nimInput)){
        ditemukan = true;

        System.out.printf("Masukkan IPK baru: ");
        double ipkBaru = input.nextDouble();
        
        daftar[i].updateIpk(ipkBaru);
        System.out.println("Data berhasil diperbarui !");
        System.out.println();

        daftar[i].tampilkanInfo();
       }
    }
    /*If dibawah adalah in case user memasukkan NIM yang salah/NIM tidak terdaftar,
    jika tidak ditemukan atau ditemukan tetep false, maka ditampilkan "NIM Tidak Ditemukan." */
    if(!ditemukan){
        System.out.println("NIM Tidak Ditemukan!");
    }
    input.close();

    }
    
}
