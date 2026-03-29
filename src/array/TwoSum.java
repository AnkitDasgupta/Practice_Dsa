package array;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    public static void main(String[] args) {

        int [] arr = {4,6,5,9};

        int n =14;
        int[] result = sumOfTwoNo(arr, n);
        System.out.println("Indices: " + result[0] + ", " + result[1]);


    }
    public static int[] sumOfTwoNo(int[] arr , int n){

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {

            int complement = n - arr[i];

            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }

            map.put(arr[i], i);
        }

        throw new IllegalArgumentException("No two sum solution");
    }



}
