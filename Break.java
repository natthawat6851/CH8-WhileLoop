public class Break {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                IO.println("พบเลข 5 แล้ว หยุด!");
                break;
            }
            System.out.println(i);
        }
    }
}
