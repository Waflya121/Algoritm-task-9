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

        WaterDistributor wd = new WaterDistributor(cost, benefit, W);

        WaterDistributor.Result r1 = wd.run(1);
        System.out.println(r1.totalCost + " " + r1.totalBenefit + " " + r1.indices);

        WaterDistributor.Result r2 = wd.run(2);
        System.out.println(r2.totalCost + " " + r2.totalBenefit + " " + r2.indices);

        WaterDistributor.Result r3 = wd.run(3);
        System.out.println(r3.totalCost + " " + r3.totalBenefit + " " + r3.indices);

        sc.close();
    }
}
