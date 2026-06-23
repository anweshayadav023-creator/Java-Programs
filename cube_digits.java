import java.util.*;
class cube_digits {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        long a = sc.nextLong();
        long s = 0;
        while( a>0) {
            long b = a%10;
            s += b*b*b;
            a = a/10;
        }
        System.out.println("Cube of digits:" + s);
    }
}