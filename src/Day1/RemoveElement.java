package Day1;

import java.util.ArrayList;
import java.util.List;

public class RemoveElement {

    public static void main(String[] args) {

        int [] arr = {1,2,3,45,5,6};
        int remove = 45;

        List<Integer> newArr = new ArrayList<>();

        for(int num: arr){

            if(num != remove){

                newArr.add(num);

            }
        }

        System.out.println(newArr);
    }
}
