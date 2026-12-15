package latihan;

public class array3 {
    public static void main(String[] args) {
        int nilai[] = {12,42,65,90,80};
        int maks = nilai[0], min = nilai[0];
        int iMaks = 0, iMin = 0;
        for (int i = 1; i < nilai.length; i++) {
            if (nilai[i] > maks) {
                maks = nilai[i]; iMaks = i;
            }
            if (nilai[i] < min) {
                min = nilai[i]; iMin = i;
            }
            System.out.println("Terbesar ="+maks);
            System.out.println("Indeks terbesar ="+iMaks);

            System.out.println("Terkecil ="+min);
            System.out.println("Indeks terkecil ="+iMin);

}
    }
    
}
