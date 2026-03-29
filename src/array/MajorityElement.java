package array;

public class MajorityElement {

    public static void main(String[] args) {

        int[] arr ={2,2,1,1,3,3,3,3,4,4,4,4,4,4,4,4,4,4,2,2,2};
        System.out.println(findMajorityElement(arr));
    }
    public static int findMajorityElement(int [] arr){

        int count=0;
        int candidate =0;

        for(int num:arr){

            if(count==0){

                candidate=num;
            }
            if(num==candidate){
                count++;

            }else{
                count--;
            }

        }
        return candidate;
    }
}
