package A1;

public class Test {

    static void check() throws Exception {
        throw new Exception("Your Balance is low");
    }

    public static void main(String[] args) {
        try {
            check();
        } catch (Exception e) {
            System.out.println( e.getMessage());
        }
    }
}
