import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FilterFactoryTest {
    @Test
    public void testCreateSignatureFilter() {
        FilterFactory factory = new FilterFactory();
        ScanFilter filter = factory.createFilter("signature");
        assertTrue(filter instanceof SignatureFilter, "Should create a SignatureFilter");
    }

    @Test
    public void testCreateBehavioralFilter() {
        FilterFactory factory = new FilterFactory();
        ScanFilter filter = factory.createFilter("behavioral");
        assertTrue(filter instanceof BehavioralFilter, "Should create a BehavioralFilter");
    }
}
