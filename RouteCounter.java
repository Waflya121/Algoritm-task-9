public class RouteCounter {
    public long countRoutes(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        // Если старт или финиш — препятствие
        if (grid[0][0] == '#' || grid[rows - 1][cols - 1] == '#') {
            return 0;
        }

        // dp[i][j] — количество путей до клетки (i, j)
        long[][] dp = new long[rows][cols];

        // Начальное значение: в стартовую клетку можно попасть 1 способом
        dp[0][0] = 1;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == '#') {
                    dp[i][j] = 0;
                    continue;
                }

                if (i == 0 && j == 0) continue;

                long fromTop = (i > 0) ? dp[i - 1][j] : 0;
                long fromLeft = (j > 0) ? dp[i][j - 1] : 0;

                dp[i][j] = fromTop + fromLeft;
            }
        }

        return dp[rows - 1][cols - 1];
    }
}
