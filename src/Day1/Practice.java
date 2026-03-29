package Day1;

public class Practice {

    public static void main(String[] args) {

        int [] arr = {1,2,3,4,5};  // display largeNo and smallNo

        Practice p1 = new Practice();

        System.out.println("LargestNo  " + p1.maxNoOrMinNo(arr));

    }
    public int maxNoOrMinNo(int [] arr){

        int largeNo = arr[0];
        int smallNo = arr[0];

        for(int i=0 ; i<arr.length; i++){

            if(largeNo < arr[i]){

                largeNo = arr[i];

            }if(smallNo>arr[i]){

                smallNo = arr[i];
            }

        }
        System.out.println("SmallestNo " +smallNo);
        return largeNo;
    }
}
