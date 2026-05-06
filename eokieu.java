public class eokieu {
    public static void main(String[] args) {
        int a = 5;
        int b = 10;
        double kq = a / b;
        //System.out.println(kq); -> 0.0
        double kq2 = (double) a / b;
        System.out.println(kq2); // 0.5
    }
}
