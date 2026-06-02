package day3;

public class day3_hw5 {
     public static void main(String[] args) {
        int[] arr = {11, 22, 33, 44, 55, 66};

        int even = 0;
        int odd = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        System.out.println("Even Count = " + even);
        System.out.println("Odd Count = " + odd);
    }
}

