package day3;

public class day3_hw7 {
      public static void main(String[] args) {
        int[] arr = {15, 8, 27, 12, 40};

        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("Largest Element = " + max);
    }
}

