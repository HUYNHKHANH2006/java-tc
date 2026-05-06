import java.util.Scanner;

public class scaner {
    public static void main(String[] args) {
        // Khai báo đối tượng Scanner
        Scanner sc = new Scanner(System.in);
        
        // Nhập chuỗi
        System.out.print("Nhập tên: ");
        String name = sc.nextLine();
        
        // Nhập số nguyên
        System.out.print("Nhập tuổi: ");
        int age = sc.nextInt();
        
        // Nhập số thực
        System.out.print("Nhập chiều cao: ");
        double height = sc.nextDouble();
        
        sc.close(); // Đóng scanner sau khi sử dụng
    }
}   