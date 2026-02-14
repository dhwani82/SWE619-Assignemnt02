package assignment02;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class FindDupSolutionTest {

    // Tests for Minimal Version

    @Test
    public void testPreMatchAtZero() {
        int[] a = {4, 2, 3};
        int[] b = {4, 9, 8};
        assertEquals(0, FindDupSolution.findDupPre(a, b));
    }

    @Test
    public void testPreSimpleMatch() {
        int[] a = {7, 13, 5};
        int[] b = {5, 13, 5};
        assertEquals(1, FindDupSolution.findDupPre(a, b));
    }

    // Tests for Total Version

    @Test
    public void testTotalNullInputs() {
        assertEquals(-1, FindDupSolution.findDupTotal(null, new int[]{1}));
        assertEquals(-1, FindDupSolution.findDupTotal(new int[]{1}, null));
    }

    @Test
    public void testTotalNoMatch() {
        int[] a = {1, 2, 3};
        int[] b = {4, 5, 6};
        assertEquals(-1, FindDupSolution.findDupTotal(a, b));
    }

    @Test
    public void testTotalDifferentLengths() {
        int[] a = {1, 2, 3};
        int[] b = {0, 2};
        assertEquals(1, FindDupSolution.findDupTotal(a, b));
    }

    @Test
    public void testTotalValidMatch() {
        int[] a = {10, 20, 30};
        int[] b = {5, 20, 40};
        assertEquals(1, FindDupSolution.findDupTotal(a, b));
    }
}