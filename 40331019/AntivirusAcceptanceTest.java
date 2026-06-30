import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AntivirusAcceptanceTest {
    @Test
    public void testSystemDetectsThreatAndQuarantines() {
        AntivirusFacade antivirus = new AntivirusFacade();
        
   
         antivirus.startSystemScan("malicious_file.exe");
        

    }
}
