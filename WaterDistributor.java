public class WaterDistributor {

    private final int[] cost;
    private final int[] benefit;
    private final int n;
    private final int W;

    public WaterDistributor(int[] cost, int[] benefit, int W) {
        this.n = cost.length;
        this.cost = cost.clone();
        this.benefit = benefit.clone();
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

    private Integer[] sortIndices(int rule) {
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;

        for (int i = 1; i < n; i++) {
            Integer key = idx[i];
            int j = i - 1;
            while (j >= 0 && compare(idx[j], key, rule) > 0) {
                idx[j + 1] = idx[j];
                j--;
            }
            idx[j + 1] = key;
        }
        return idx;
    }

    private int compare(int a, int b, int rule) {
        if (rule == 1) {
            if (cost[a] != cost[b]) return Integer.compare(cost[a], cost[b]);
            if (benefit[a] != benefit[b]) return Integer.compare(benefit[b], benefit[a]);
            return Integer.compare(a, b);
        } else if (rule == 2) {
            if (benefit[a] != benefit[b]) return Integer.compare(benefit[b], benefit[a]);
            if (cost[a] != cost[b]) return Integer.compare(cost[a], cost[b]);
            return Integer.compare(a, b);
        } else {
            long left = (long) benefit[a] * cost[b];
            long right = (long) benefit[b] * cost[a];
            if (left != right) return Long.compare(right, left);
            if (cost[a] != cost[b]) return Integer.compare(cost[a], cost[b]);
            return Integer.compare(a, b);
        }
    }

    public Result run(int rule) {
        Integer[] idx = sortIndices(rule);

        int totalCost = 0;
        int totalBenefit = 0;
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
}
