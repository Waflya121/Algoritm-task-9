import java.util.ArrayList;
import java.util.List;

public class MedicalKitSolver {

    private final int[] cost;
    private final int[] benefit;
    private final int n;
    private final int W;

    public MedicalKitSolver(int[] cost, int[] benefit, int W) {
        this.cost = cost.clone();
        this.benefit = benefit.clone();
        this.n = cost.length;
        this.W = W;
    }

    public static class Result {
        public final int totalCost;
        public final int totalBenefit;
        public final String indices;

        public Result(int totalCost, int totalBenefit, String indices) {
            this.totalCost = totalCost;
            this.totalBenefit = totalBenefit;
            this.indices = indices;
        }
    }

    // ======================= ЖАДНЫЙ АЛГОРИТМ =======================
    public Result greedy() {
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;

        // Сортируем вставками по убыванию benefit/cost
        for (int i = 1; i < n; i++) {
            Integer key = idx[i];
            int j = i - 1;
            while (j >= 0 && compareRatio(idx[j], key) > 0) {
                idx[j + 1] = idx[j];
                j--;
            }
            idx[j + 1] = key;
        }

        int totalCost = 0, totalBenefit = 0;
        StringBuilder selected = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int id = idx[i];
            if (totalCost + cost[id] <= W) {
                totalCost += cost[id];
                totalBenefit += benefit[id];
                if (selected.length() > 0) selected.append(" ");
                selected.append(id);
            }
        }

        return new Result(totalCost, totalBenefit, selected.toString());
    }

    // Сравнение отношения через перекрёстное умножение
    // Возвращает <0, если a "лучше" b
    private int compareRatio(int a, int b) {
        long left = (long) benefit[a] * cost[b];
        long right = (long) benefit[b] * cost[a];
        if (left != right) return Long.compare(right, left); // большее отношение — раньше
        if (cost[a] != cost[b]) return Integer.compare(cost[a], cost[b]); // меньше расход — раньше
        return Integer.compare(a, b); // меньше индекс — раньше
    }

    // ======================= DP 0/1-РЮКЗАК =======================
    public Result dp() {
        // dp[i][w] — макс. польза на первых i объектах при расходе не более w
        int[][] dp = new int[n + 1][W + 1];

        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= W; w++) {
                dp[i][w] = dp[i - 1][w];
                if (cost[i - 1] <= w) {
                    int candidate = dp[i - 1][w - cost[i - 1]] + benefit[i - 1];
                    if (candidate > dp[i][w]) {
                        dp[i][w] = candidate;
                    }
                }
            }
        }

        // Восстановление индексов
        List<Integer> chosen = new ArrayList<>();
        int w = W;
        for (int i = n; i >= 1; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                chosen.add(i - 1);
                w -= cost[i - 1];
            }
        }

        // Индексы в порядке возрастания (как их восстановили — наоборот)
        StringBuilder selected = new StringBuilder();
        int totalCost = 0;
        int totalBenefit = dp[n][W];
        for (int i = chosen.size() - 1; i >= 0; i--) {
            int id = chosen.get(i);
            totalCost += cost[id];
            if (selected.length() > 0) selected.append(" ");
            selected.append(id);
        }

        return new Result(totalCost, totalBenefit, selected.toString());
    }
}
