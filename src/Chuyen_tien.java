import java.util.Scanner;

public class Chuyen_tien {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double vnd = 23.000;
        double usd;

        System.out.println("Moi nhap so tien usd:");
        usd = scanner.nextDouble();
        double soTien = usd * vnd;
        System.out.println("So tien sau khi chuyen doi:" + soTien);
    }
}
