package array;

public class FindSecondLargeNo {

    public static void main(String[] args) {

        int [] arr ={2,6,8,1};

        FindSecondLargeNo p = new FindSecondLargeNo();
        System.out.println(p.test(arr));


    }
    public int test(int[] arr){

        int largeNo = Integer.MIN_VALUE;
        int secondLargeNo = Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++){

            if(largeNo<arr[i]){

                secondLargeNo = largeNo;
                largeNo=arr[i];

            } else if (secondLargeNo<arr[i] || largeNo!=arr[i]) {

                secondLargeNo = arr[i];

            }
        }
        return secondLargeNo;
    }
}
