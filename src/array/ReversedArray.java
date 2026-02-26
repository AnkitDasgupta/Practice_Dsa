package array;

public class ReversedArray {

    public static void main(String[] args) {

        int [] arr = {1,2,3,4,5,6};

        ReversedArray reverse = new ReversedArray();

        reverse.reversedElements(arr);
        System.out.println("Reversed array --- >");

        for(int num : arr){

            System.out.println(num);
        }
    }
    public void reversedElements(int [] arr){

         int left = 0;
         int right = arr.length-1;

         while(left<right){

             int temp = arr[left];
             arr[left] = arr[right];
             arr[right] = temp;

             left++;
             right--;
        }
    }
}
