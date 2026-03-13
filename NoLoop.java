public class NoLoop {
    public static void main(String[] args) {
        //IO.println("Hello");
        //IO.println("Hello");
        //IO.println("Hello");
        //IO.println("Hello");
        for (int i = 0; i < 100; i++) {
            if(i % 2 == 0) {
                IO.println("Hello " + i);
            }
        }
    }
}
