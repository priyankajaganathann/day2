package day3;

public class day3_hw2 {
  //smallelement//
    public static void main(String[] args) {
        int[] arr = {15, 8, 27, 12, 40};

        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("Smallest Element = " + min);
    }
}

