import java.util.Scanner;

public class FirstTask {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int W = sc.nextInt();

        int[] cost = new int[n];
        int[] benefit = new int[n];

        for (int i = 0; i < n; i++) {
            cost[i] = sc.nextInt();
            benefit[i] = sc.nextInt();
        }

        MedicalKitSolver solver = new MedicalKitSolver(cost, benefit, W);

        MedicalKitSolver.Result greedy = solver.greedy();
        System.out.println(greedy.totalCost + " " + greedy.totalBenefit + " " + greedy.indices);

        MedicalKitSolver.Result dp = solver.dp();
        System.out.println(dp.totalCost + " " + dp.totalBenefit + " " + dp.indices);

        sc.close();
    }
}
