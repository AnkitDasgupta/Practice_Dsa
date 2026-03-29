package LambdaStreamApi;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test {

    public static void main(String[] args) {


        List<Integer>fruits = List.of(2,3,5,8,4,6);

         fruits.stream()
                .sorted() //it helps us to sort the element
               // .collect(Collectors.toSet());

        //System.out.println(collect);
         //.map(e->e.length()) // the stream is converted from String to integer with the help of .length()
               .filter(e->e<5) // It makes a filtering of the list / here e variable represent Integer of list
                .forEach(f-> System.out.println(f)); // it creates for each loop / it is also known as terminal operator

    }
}


