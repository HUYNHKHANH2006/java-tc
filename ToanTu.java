/*class ToanTu 
{
    public static void main(String [] args)
    {
        int a = 10;
        int c = 21;
        c += a;  
        double b = (double) c / 2;  
        System.out.println("Tong cua a va b la: " + c);
        System.out.println("Gia tri cua b la: " + b);
        System.out.println("Gia tri cua a la: " + a);
        System.out.println("a co bang c khong? " + (a == c));
        System.out.println("a khong bang c khong? " + (a != c));
        System.out.println("a lon hon c khong? " + (a > c));
        System.out.println("a nho hon c khong? " + (a < c));
        System.out.println("a lon hon hoac bang c khong? " + (a >= c));
        System.out.println("a nho hon hoac bang c khong? " + (a <= c));
    }
}*/
public class ToanTu {
    public static void main(String[] args) {
        int a = 6;
/* A) a+=3 ?
B) a -= 5 ?
C) a *= 2 ?
D) a%=5 ?
E) cho b=2, rút gọn biểu thức a=a-(b+7) */
System.out.println("A) a+=3 là " + (a += 3)); // a = a + 3 -> a = 6 + 3 -> a = 9
System.out.println("B) a -= 5 la " + (a -= 5)); // a = a - 5 -> a = 9 - 5 -> a = 4
System.out.println("C) a *= 2 là " + (a *= 2)); // a = a * 2 -> a = 4 * 2 -> a = 8
System.out.println("D) a%=5 là " + (a %= 5)); // a = a % 5 -> a = 8 % 5 -> a = 3
int b = 2;
System.out.println("E) a=a-(b+7) là " + (a = a - (b + 7))); // a = a - (b + 7) -> a = 3 - (2 + 7) -> a = 3 - 9 -> a = -6
    }
}