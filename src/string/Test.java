package string;

public class Test {

    public static void main(String[] args) {

        //find a single character in a particular string and count the no of character present in a string.

        String s = "ankit Dasgupta";

       char[] j = s.toCharArray();

        char ch = 't';

        Test t1 = new Test();

       int count = t1.findChar(s,ch);

        System.out.println(count);



    }
    public int findChar(String s , char ch){

        int count = 0;
        for(int i = 0 ; i<s.length();i++){

            if(s.charAt(i) == ch){ //charAt is used basically to get the character at a specific position(index) in a string.

                count++;
            }
        }
        return count;
    }
}
