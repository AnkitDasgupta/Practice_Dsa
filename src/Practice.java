public class Practice {

    static Practice p1;
    int i=10;

    Practice(){
        System.out.println("Ankit");
    }
    Practice(Practice p1){

        System.out.println(p1.i);
    }

    public static void main(String[] args) {

        p1 = new Practice();
             new Practice(p1);


    }
}
