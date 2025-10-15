package SeleniumAssignment;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

public class KillOddTest {

    // A test method to check the findLastPerson method for n = 100
    @Test
    public void testFindLastPerson100() {
        int n = 100;
        int expected = 64;
        int actual = KillOdd.findLastPerson(n);
        assertEquals(expected, actual);
    }

    // A test method to check the findLastPerson method for n = 10
    @Test
    public void testFindLastPerson10() {
        int n = 10;
        int expected = 8;
        int actual = KillOdd.findLastPerson(n);
        assertEquals(expected, actual);
    }

    // A test method to check the findLastPerson method for n = 1
    @Test
    public void testFindLastPerson1() {
        int n = 1;
        int expected = 1;
        int actual = KillOdd.findLastPerson(n);
        assertEquals(expected, actual);
    }
}
