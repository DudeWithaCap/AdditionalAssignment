import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

public class KMPTest {

    KMP kmp = new KMP();

    @Test
    public void testPatternFoundSingle() {
        String text = "This is a test to find the word";
        String pattern = "test";

        ArrayList<Integer> res = kmp.search(pattern, text);

        assertEquals(1, res.size(), "Pattern should be found once");
        assertEquals(10, res.get(0), "Pattern found at index 10");
    }

    @Test
    public void testPatternNotFound() {
        String text = "There is not pattern";
        String pattern = "text";

        ArrayList<Integer> res = kmp.search(pattern, text);

        assertTrue(res.isEmpty(), "Pattern should not be found");
    }

    @Test
    public void testPatternMultipleMatches() {
        String text = "DAA SDP WEB OS OS DAA SDP WEB";
        String pattern = "DAA";

        ArrayList<Integer> res = kmp.search(pattern, text);

        assertEquals(2, res.size(), "Pattern occurs twice");
        assertArrayEquals(new Integer[]{0, 18}, res.toArray(new Integer[0]));
    }

    @Test
    public void testEmptyText() {
        String text = "";
        String pattern = "Test";

        ArrayList<Integer> res = kmp.search(pattern, text);

        assertTrue(res.isEmpty(), "Empty text");
    }

    @Test
    public void testPatternLongerThanText() {
        String text = "Test";
        String pattern = "Testing";

        ArrayList<Integer> res = kmp.search(pattern, text);

        assertTrue(res.isEmpty(), "Pattern longer than text cant match");
    }

    @Test
    public void testSingleCharacterPattern() {
        String text = "aaaaa";
        String pattern = "a";

        ArrayList<Integer> res = kmp.search(pattern, text);

        assertEquals(5, res.size(), "Single-character pattern matches all positions");
    }


    @Test
    public void testLPSComputation() {
        String pattern = "ababaca";
        int[] expectedLPS = {0, 0, 1, 2, 3, 0, 1};

        int[] lps = new int[pattern.length()];
        KMP.constructLps(pattern, lps);

        assertArrayEquals(expectedLPS, lps, "LPS array should match expected values");
    }
}