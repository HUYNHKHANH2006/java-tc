import java.util.Scanner;

public class chuvi {
    public static void main(String[] args) {
        // Viết hoa chữ S và có 2 chữ n
        Scanner sc = new Scanner(System.in); 
        
        System.out.println("hay nhap ban kinh hinh tron: ");
        double r = sc.nextDouble();
        
        double chuVi = 2 * Math.PI * r;
        double dienTich = Math.PI * r * r;
        
        System.out.println("chu vi hinh tron la: " + chuVi);
        System.out.println("dien tich hinh tron la: " + dienTich);
        
        // Nên có thêm lệnh này ở cuối để giải phóng bộ nhớ
        sc.close(); 
    }
}