import org.junit.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.Assert.*;

public class L2024130417_14_Test {

    @Test
    public void testValidIpAddresses() {
        Solution14 solution = new Solution14();
        List<String> res1 = solution.restoreIpAddresses("25525511135");
        assertEquals(2, res1.size());
        assertTrue(res1.contains("255.255.11.135"));
        assertTrue(res1.contains("255.255.111.35"));

        List<String> res2 = solution.restoreIpAddresses("101023");
        assertEquals(5, res2.size());
        assertTrue(res2.containsAll(Arrays.asList(
                "1.0.10.23", "1.0.102.3", "10.1.0.23", "10.10.2.3", "101.0.2.3"
        )));
    }

    @Test
    public void testLeadingZeros() {
        Solution14 solution = new Solution14();
        assertEquals(Arrays.asList("0.0.0.0"), solution.restoreIpAddresses("0000"));
        List<String> res = solution.restoreIpAddresses("010010");
        assertEquals(2, res.size());
        assertTrue(res.contains("0.10.0.10"));
        assertTrue(res.contains("0.100.1.0"));
    }

    @Test
    public void testInvalidAndOutOfRangeInputs() {
        Solution14 solution = new Solution14();
        assertTrue(solution.restoreIpAddresses("").isEmpty());
        assertTrue(solution.restoreIpAddresses("123").isEmpty());
        assertTrue(solution.restoreIpAddresses("9999999999999").isEmpty());
    }

    @Test
    public void testRepeatedCallsDoNotAccumulateResults() {
        Solution14 solution = new Solution14();
        List<String> first = solution.restoreIpAddresses("0000");
        List<String> second = solution.restoreIpAddresses("25525511135");
        assertEquals(Arrays.asList("0.0.0.0"), first);
        assertEquals(Arrays.asList("255.255.11.135", "255.255.111.35"), second);
    }
}
