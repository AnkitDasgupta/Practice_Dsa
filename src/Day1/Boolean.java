package Day1;

public class Boolean {

    public static void main(String[] args) {

        int []arr ={1,2,6,4,5};

        System.out.println( test(arr));


    }
    public static boolean test(int [] arr){

        for(int i =0; i<arr.length-1; i++){

            if(arr[i] > arr[i+1]){

                return false;


            }

        }
        return true;
    }
}
