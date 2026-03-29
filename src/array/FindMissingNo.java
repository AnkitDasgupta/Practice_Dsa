package array;

public class FindMissingNo {

    public static void main(String[] args) {

        int [] arr ={5,2,6,4,3,8};

        int n = 8;

        System.out.println(missingElement(arr,n));

}
     public static int missingElement(int[] arr,int n){

        int totalSumNo = n*(n+1)/2;
        int actualSumNo = 0;

        for(int num : arr){

            actualSumNo += num;
        }

        return totalSumNo - actualSumNo;
     }

}
