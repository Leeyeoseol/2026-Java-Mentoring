
import java.util.Scanner;

public class Practice_20261219_03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] x = {6, 4, 3, 2, 1, 2, 8};

        System.out.print("검색할 값: ");
        int num = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < x.length; i++) {
            if (x[i] == num) {
                System.out.println("그 값이 x[" + i + "]에 있습니다");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("검색에 실패했습니다");
        }
    }
}
