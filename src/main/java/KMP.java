import java.util.ArrayList;

public class KMP {
    static long comparisons = 0;
    static long timeTaken = 0;
    static long spaceUsed = 0;

    static void constructLps(String pat, int[] lps) {
        int len = 0;
        lps[0] = 0;

        int i = 1;
        while (i < pat.length()) {
            comparisons++;

            if (pat.charAt(i) == pat.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
    }

    static ArrayList<Integer> search(String pat, String txt) {
        comparisons = 0;
        long start = System.nanoTime(); //started time metrics

        int n = txt.length();
        int m = pat.length();

        spaceUsed = 4L * m;

        int[] lps = new int[m];
        ArrayList<Integer> res = new ArrayList<>();

        constructLps(pat, lps);

        int i = 0, j = 0;

        while (i < n) {
            comparisons++; // counting txt[i] == pat[j] comparison

            if (txt.charAt(i) == pat.charAt(j)) {
                i++;
                j++;

                if (j == m) {
                    res.add(i - j);
                    j = lps[j - 1];
                }
            } else {
                if (j != 0)
                    j = lps[j - 1];
                else
                    i++;
            }
        }

        long end = System.nanoTime();
        timeTaken = end - start;

        return res;
    }

    static void runWithMetrics(String txt, String pat) {
        ArrayList<Integer> result = search(pat, txt);

        System.out.println("ID: 1");
        System.out.println("Text: " + txt);
        System.out.println("Pattern: " + pat );
        System.out.println("Matches at indices: " + result);
        System.out.println("Comparisons: " + comparisons);
        System.out.println("Time: " + timeTaken + " ns");
        System.out.println("Space used: " + spaceUsed + " bytes (LPS array-wise)");
    }

    public static void main(String[] args) {

        String txt = "This is a test to find the word test";
        String pat = "test";

        runWithMetrics(txt, pat);
    }
}
