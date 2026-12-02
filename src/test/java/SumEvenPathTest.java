import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class SumEvenPathTest {

    @Test // P1: 1-2-6
    void path1_emptyArray() {
        assertEquals(0, SumEven.sumEven(new int[]{}));
    }

    @Test // P2: 1-2-3-4-5-2-6
    void path2_oneEvenElement() {
        assertEquals(4, SumEven.sumEven(new int[]{4}));
    }

    @Test // P3: 1-2-3-5-2-6
    void path3_oneOddElement() {
        assertEquals(0, SumEven.sumEven(new int[]{3}));
    }

    @Test // Lặp nhiều lần, đan xen nhánh đúng/sai
    void path4_loopManyTimes_mixed() {
        assertEquals(12, SumEven.sumEven(new int[]{1, 2, 3, 4, 5, 6}));
    }
}
