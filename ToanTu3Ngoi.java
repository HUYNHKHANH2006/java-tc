import java.util.Scanner;

public class ToanTu3Ngoi {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.print("Nhập số thứ nhất: ");
            int a = sc.nextInt();  
            System.out.print("Nhập số thứ hai: ");
            int b = sc.nextInt();
            System.out.print("Nhập số thứ ba: ");
            int c = sc.nextInt();

            // Sử dụng toán tử 3 ngôi để tìm giá trị lớn nhất
            int max = (a > b) ? ((a > c) ? a : c) : ((b > c) ? b : c);// Toán tử 3 ngôi: (điều kiện) ? giá trị nếu đúng : giá trị nếu sai
            // Cách trên có thể được hiểu như sau:
            // Nếu a > b, thì tiếp tục so sánh a với c để tìm giá trị lớn nhất giữa a và c. Nếu a > c, thì max sẽ là a, ngược lại max sẽ là c.
            // Nếu a không lớn hơn b, thì tiếp tục so sánh b với c để tìm giá trị lớn nhất giữa b và c. Nếu b > c, thì max sẽ là b, ngược lại max sẽ là c.

            System.out.println("Giá trị lớn nhất là: " + max);
        }
    }
}
