import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FirstTask_UnitTest {

    @Test
    public void test1() {
        int[] cost = {6, 5, 4, 3};
        int[] benefit = {30, 24, 20, 14};
        MedicalKitSolver s = new MedicalKitSolver(cost, benefit, 10);

        MedicalKitSolver.Result g = s.greedy();
        MedicalKitSolver.Result d = s.dp();

        // Жадный: 50, DP: 50
        assertEquals(50, g.totalBenefit);
        assertEquals(50, d.totalBenefit);
    }

    @Test
    public void test2() {
        int[] cost = {7, 6, 5, 4};
        int[] benefit = {13, 12, 10, 8};
        MedicalKitSolver s = new MedicalKitSolver(cost, benefit, 12);

        MedicalKitSolver.Result g = s.greedy();
        MedicalKitSolver.Result d = s.dp();

        // Жадный: 18, DP: 23
        assertEquals(18, g.totalBenefit);
        assertEquals(23, d.totalBenefit);
    }

    @Test
    public void test3() {
        int[] cost = {6, 5, 4, 3};
        int[] benefit = {11, 10, 8, 6};
        MedicalKitSolver s = new MedicalKitSolver(cost, benefit, 9);

        MedicalKitSolver.Result g = s.greedy();
        MedicalKitSolver.Result d = s.dp();

        // Жадный: 14, DP: 18
        assertEquals(14, g.totalBenefit);
        assertEquals(18, d.totalBenefit);
    }

    @Test
    public void testEmptyItems() {
        int[] cost = {};
        int[] benefit = {};
        MedicalKitSolver s = new MedicalKitSolver(cost, benefit, 10);

        MedicalKitSolver.Result g = s.greedy();
        MedicalKitSolver.Result d = s.dp();

        assertEquals(0, g.totalBenefit);
        assertEquals(0, d.totalBenefit);
    }

    @Test
    public void testSingleItemFits() {
        int[] cost = {5};
        int[] benefit = {10};
        MedicalKitSolver s = new MedicalKitSolver(cost, benefit, 10);

        MedicalKitSolver.Result g = s.greedy();
        MedicalKitSolver.Result d = s.dp();

        assertEquals(10, g.totalBenefit);
        assertEquals(10, d.totalBenefit);
        assertEquals("0", g.indices);
        assertEquals("0", d.indices);
    }

    @Test
    public void testSingleItemTooBig() {
        int[] cost = {20};
        int[] benefit = {100};
        MedicalKitSolver s = new MedicalKitSolver(cost, benefit, 10);

        MedicalKitSolver.Result g = s.greedy();
        MedicalKitSolver.Result d = s.dp();

        assertEquals(0, g.totalBenefit);
        assertEquals(0, d.totalBenefit);
        assertEquals("", g.indices);
        assertEquals("", d.indices);
    }

    @Test
    public void testZeroCapacity() {
        int[] cost = {1, 2};
        int[] benefit = {10, 20};
        MedicalKitSolver s = new MedicalKitSolver(cost, benefit, 0);

        MedicalKitSolver.Result g = s.greedy();
        MedicalKitSolver.Result d = s.dp();

        assertEquals(0, g.totalBenefit);
        assertEquals(0, d.totalBenefit);
    }
}
