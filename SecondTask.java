import java.util.Scanner;

public class FirstTask {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int cols = sc.nextInt();
        sc.nextLine(); // переходим на следующую строку после чисел

        char[][] grid = new char[rows][cols];
        for (int i = 0; i < rows; i++) {
            String line = sc.nextLine();
            grid[i] = line.toCharArray();
        }

        RouteCounter rc = new RouteCounter();
        System.out.println(rc.countRoutes(grid));

        sc.close();
    }
}
