public class SumEven {

    public static int sumEven(int[] a) {
        int sum = 0;                         // (1)
        for (int i = 0; i < a.length; i++) { // (2) vòng lặp
            if (a[i] % 2 == 0) {             // (3) rẽ nhánh
                sum += a[i];                 // (4)
            }
        }                                    // (5) i++
        return sum;                          // (6)
    }

    public static void main(String[] args) {
        int[] data = {1, 2, 3, 4, 5, 6};
        System.out.println("Tong cac so chan = " + sumEven(data));
    }
}
