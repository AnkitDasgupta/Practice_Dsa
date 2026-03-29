package Day1;

public class P1 {

    public static void main(String[] args) {

//        int [] arr ={1,7,5,6,8,2}; // pick largeNo and SecondLargeNO
//
//        test(arr);
//    }
//    public static void test(int [] arr){
//
//        int largeNo= arr[0];
//        int secondLargeNo = arr[0];
//
//        for(int i=0; i<arr.length ; i++){
//
//            if(largeNo<arr[i]){
//
//                secondLargeNo = largeNo;
//
//                largeNo=arr[i];
//            }
//
//        }
//        System.out.println("LargestNo " + largeNo);
  //      System.out.println("SecondLargestNo " + secondLargeNo);

        String [] s = {"Ankit","Arka","Indranil"};

        String largeLength = s[0];

        for(int i=0; i<s.length;i++){

            if(largeLength.length() < s[i].length()){

                largeLength = s[i];

            }
        }

        System.out.println(largeLength);
    }
}
