package latihan;

public class array2 {
   
    public static void main(String[] args) {

        int[] angka = {10, 15, 20, 25, 30, 35};
        for (int i = 0; i < angka.length; i++) {
            if (angka[i] % 2 == 0) {
                System.out.println("Angka: " + angka[i] +" Indeks: " + i);
            }

        }
    }
}

    
