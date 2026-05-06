
/* Bài tập về toán tử 3 ngôi 
Bài tập Java 10:
Viết chương trình nhập vào điểm trung bình, và kết quả xếp loại của học sinh
theo tiêu chuẩn sau: ( dùng toán tử 3 ngôi)
Giỏi: Nếu Điểm >= 8
Khá: Nếu 8 > Điểm >= 6.5
Trung bình: Nếu 6.5 > Điểm >= 5
Yếu: Nếu Điểm < 5

Biến = biểu_thức_1 ? Biểu thức 2 : (biểu thức 1' ? Biểu thức 2' : biểu thức 3)
*/

import java.util.Scanner;

public class ToanTu3NgoiBt {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);    
        System.out.print("Nhap diem trung binh: ");
        double diemTrungBinh = scanner.nextDouble();
        String ketQua = (diemTrungBinh >= 8) ? "gioi" : ((diemTrungBinh >= 6.5) ? "kha" : ((diemTrungBinh >= 5) ? "trung binh" : "yeu"));
        System.out.println("Ket qua: " + ketQua);
    }
}
