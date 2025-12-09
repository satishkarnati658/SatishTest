public class MainTest {

    // Write unit tests for the Main method fibonacci
    @org.junit.Test
    public void testFibonacci() {
        // Test for n = 0
        org.junit.Assert.assertEquals(0, main.fibonacci(0));
        // Test for n = 1
        org.junit.Assert.assertEquals(1, main.fibonacci(1));
        // Test for n = 5
        org.junit.Assert.assertEquals(5, main.fibonacci(5));
        // Test for n = 10
        org.junit.Assert.assertEquals(55, main.fibonacci(10));
        // Test for n > 30
        try  {
            main.fibonacci(31);
            org.junit.Assert.fail("Expected IllegalArgumentException for n > 30");
        } catch (IllegalArgumentException e) {
            org.junit.Assert.assertEquals("n cannot be greater than 30", e.getMessage());
        }
    }

}
