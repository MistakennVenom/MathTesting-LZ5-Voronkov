import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ArrayProcessorTest {
    
    private static final Logger LOG = LogManager.getLogger(ArrayProcessorTest.class);
    private ArrayProcessor processor;

    @Before
    public void setUp() {
        processor = new ArrayProcessor();
    }

    @Test
    public void testMaxWithPositiveNumbers() {
        LOG.info("--- Запуск тесту: testMaxWithPositiveNumbers ---");
        int[] arr = {1, 5, 23, 2, 9};
        Assert.assertEquals(23, processor.findMax(arr));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEmptyArrayThrowsException() {
        LOG.warn("--- Запуск тесту: testEmptyArrayThrowsException (Очікується виключення) ---");
        processor.findMax(new int[]{});
    }
}
