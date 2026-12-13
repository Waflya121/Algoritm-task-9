import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FirstTask_UnitTest {

    @Test
    public void testA() {
        int[] cost = {6, 5, 4, 3};
        int[] benefit = {30, 24, 20, 14};
        WaterDistributor wd = new WaterDistributor(cost, benefit, 10);

        WaterDistributor.Result r1 = wd.run(1);
        assertEquals(7, r1.totalCost);
        assertEquals(34, r1.totalBenefit);

        WaterDistributor.Result r2 = wd.run(2);
        assertEquals(10, r2.totalCost);
        assertEquals(50, r2.totalBenefit);

        WaterDistributor.Result r3 = wd.run(3);
        assertEquals(10, r3.totalCost);
        assertEquals(50, r3.totalBenefit);
    }

    @Test
    public void testB() {
        int[] cost = {7, 6, 5, 4};
        int[] benefit = {13, 12, 10, 8};
        WaterDistributor wd = new WaterDistributor(cost, benefit, 12);

        WaterDistributor.Result r1 = wd.run(1);
        assertEquals(9, r1.totalCost);
        assertEquals(18, r1.totalBenefit);

        WaterDistributor.Result r2 = wd.run(2);
        assertEquals(12, r2.totalCost);
        assertEquals(23, r2.totalBenefit);

        WaterDistributor.Result r3 = wd.run(3);
        assertEquals(9, r3.totalCost);
        assertEquals(18, r3.totalBenefit);
    }

    @Test
    public void testC() {
        int[] cost = {6, 5, 4, 3};
        int[] benefit = {11, 10, 8, 6};
        WaterDistributor wd = new WaterDistributor(cost, benefit, 9);

        WaterDistributor.Result r1 = wd.run(1);
        assertEquals(7, r1.totalCost);
        assertEquals(14, r1.totalBenefit);

        WaterDistributor.Result r2 = wd.run(2);
        assertEquals(9, r2.totalCost);
        assertEquals(17, r2.totalBenefit);

        WaterDistributor.Result r3 = wd.run(3);
        assertEquals(7, r3.totalCost);
        assertEquals(14, r3.totalBenefit);
    }
}
