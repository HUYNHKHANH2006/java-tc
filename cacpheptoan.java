/*public class cacpheptoan {
    public static void main(String[] args) {
        int a = 11;
        int b = 5;

        // Phép cộng
        int sum = a + b;
        System.out.println("Tổng: " + sum);
        // Phép trừ
        int difference = a - b;
        System.out.println("Hiệu: " + difference);

        // Phép nhân
        int product = a * b;
        System.out.println("Tích: " + product);

        // Phép chia
        if (b != 0) {
            int quotient = a / b;
            System.out.println( "A/B: " + (double) a / b);
        } else {
            System.out.println("Không thể chia cho 0");
        }

        // Phép chia lấy dư
        if (b != 0) {
            int remainder = a % b;
            System.out.println("Dư: " + remainder);
        } else {
            System.out.println("Không thể chia cho 0");
        }
    }
}*/
/*  
Cho các biến với giá trị
i1=2
i2= 5
i3 = -3
d1=2.0
d2=5.0
d3 =- 0.5

(a) i1+(i2*i3)
(b) i1*(i2+ i3)
(c) i1/ (i2+i3)

(e) i1/i2+i3

(g) 3+4+5/ 3

(i) (3+4+5) /3

Cho biết kết quả của các lệnh sau:
(k) d1 + (d2*d3)
(1) d1+d2*d3
(m) d1/d2-d3
(n) d1 / (d2-d3)
(o) d1+d2+d3/3
(p)(d1+d2+d3)/3
(q) d1+d2+(d3/3)
(r) 3*(d1+d2)*(d1-d3)
*/
public class cacpheptoan {
    public static void main(String[] args) {
        int a = 11;
        int b = 5;

        // Phép cộng
        int sum = a + b;
        System.out.println("Tổng: " + sum);
        // Phép trừ
        int difference = a - b;
        System.out.println("Hiệu: " + difference);

        // Phép nhân
        int product = a * b;
        System.out.println("Tích: " + product);

        // Phép chia
        if (b != 0) {
            double quotient = (double) a / b;
            System.out.println( "A/B: " + quotient);
        } else {
            System.out.println("Không thể chia cho 0");
        }

        // Phép chia lấy dư
        if (b != 0) {
            int remainder = a % b;
            System.out.println("Dư: " + remainder);
        } else {
            System.out.println("Không thể chia cho 0");
        }
    }
}
