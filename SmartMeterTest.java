import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class SmartMeterTest {

    @Test
    public void testLoadTokenReopensClosedValve() {

        SmartMeter meter = new SmartMeter("M001", 100);

        // Consume more than available credit
        meter.recordConsumption(3); // Cost = 150

        assertFalse(meter.isValveOpen());

        meter.loadToken(500);

        assertTrue(meter.isValveOpen());
    }

    @Test
    public void testConsumptionBeyondCreditClosesValve() {

        SmartMeter meter = new SmartMeter("M002", 100);

        meter.recordConsumption(5); // Cost = 250

        assertEquals(0, meter.getCreditBalance());

        assertFalse(meter.isValveOpen());
    }
}