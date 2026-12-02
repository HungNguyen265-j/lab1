import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class SumEvenStatementTest {

    // Đi qua tất cả lệnh: khởi tạo, for, if (đúng), sum +=, i++, return
    @Test
    void coversAllStatements() {
        assertEquals(6, SumEven.sumEven(new int[]{2, 3, 4}));
    }
}
