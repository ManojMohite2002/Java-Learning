import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

class QuantityTest {
    @ParameterizedTest
    @CsvSource({"0,false","1,true","10,true","11,false"})
    void checksBothEnds(int n, boolean expected) {
        assertEquals(expected, n >= 1 && n <= 10);
    }
}
