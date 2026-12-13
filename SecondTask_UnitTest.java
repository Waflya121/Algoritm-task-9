import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FirstTask_UnitTest {

    private final RouteCounter rc = new RouteCounter();

    @Test
    public void testTest1() {
        char[][] grid = {
            {'.', '.', '.', '.'},
            {'.', '#', '.', '.'},
            {'.', '.', '.', '.'}
        };
        assertEquals(6, rc.countRoutes(grid));
    }

    @Test
    public void testTest2() {
        char[][] grid = {
            {'.', '.', '.'},
            {'.', '.', '.'},
            {'.', '.', '.'}
        };
        assertEquals(6, rc.countRoutes(grid));
    }

    @Test
    public void testTest3() {
        char[][] grid = {
            {'.', '.', '.'},
            {'#', '#', '#'},
            {'.', '.', '.'}
        };
        assertEquals(0, rc.countRoutes(grid));
    }

    @Test
    public void test1x1Free() {
        char[][] grid = {
            {'.'}
        };
        assertEquals(1, rc.countRoutes(grid));
    }

    @Test
    public void testStartBlocked() {
        char[][] grid = {
            {'#', '.'},
            {'.', '.'}
        };
        assertEquals(0, rc.countRoutes(grid));
    }

    @Test
    public void testFinishBlocked() {
        char[][] grid = {
            {'.', '.'},
            {'.', '#'}
        };
        assertEquals(0, rc.countRoutes(grid));
    }

    @Test
    public void testSingleRow() {
        char[][] grid = {
            {'.', '.', '.', '.'}
        };
        assertEquals(1, rc.countRoutes(grid));
    }

    @Test
    public void testSingleColumn() {
        char[][] grid = {
            {'.'},
            {'.'},
            {'.'}
        };
        assertEquals(1, rc.countRoutes(grid));
    }
}
