package latihan;


import java.util.Scanner;
public class array4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] angka = {10, 25, 30, 15, 40, 50};

        System.out.print("Masukkan angka yang dicari: ");
        int cari = input.nextInt();

        boolean ditemukan = false;

        for (int i = 0; i < angka.length; i++) {

            if (angka[i] == cari) {
                System.out.println("Angka ditemukan!");
                System.out.println("Indeks: " + i);

                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            System.out.println("Angka tidak ditemukan!");
        }

        input.close();
    }


    }
    

