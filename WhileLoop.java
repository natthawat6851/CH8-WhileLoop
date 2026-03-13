import java.util.Scanner;

void main (){
    Scanner scanner = new Scanner(System.in);
    int age = -1;
    
    while (age < 0 || age > 100) {
        IO.print("กรุณากรอกอายุของคุณ ( 0 - 100 ปี ): ");
        age = scanner.nextInt();
    }
    IO.println("ลงทะเบียนสำเร็จ");
    IO.println("อายุของคุณคือ: " + age+" ปี");
}
