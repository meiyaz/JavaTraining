package examples;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.FixMethodOrder;
import org.junit.Ignore;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TestName;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class CalculatorTest {

    private Calculator calculator;

    @Rule
    public TestName testName = new TestName();

    @BeforeClass
    public static void beforeAll() {
        System.out.println("Starting CalculatorTest suite");
    }

    @AfterClass
    public static void afterAll() {
        System.out.println("Finished CalculatorTest suite");
    }

    @Before
    public void setUp() {
        calculator = new Calculator();
        System.out.println("Running: " + testName.getMethodName());
    }

    @After
    public void tearDown() {
        calculator = null;
    }

    @Test
    public void test01_addWorks() {
        assertEquals(9, calculator.add(4, 5));
    }

    @Test
    public void test02_subtractWorks() {
        assertEquals(3, calculator.subtract(10, 7));
    }

    @Test
    public void test03_multiplyWorks() {
        assertEquals(24, calculator.multiply(4, 6));
    }

    @Test(expected = IllegalArgumentException.class)
    public void test04_divideThrowsForZero() {
        calculator.divide(10, 0);
    }

    @Test(timeout = 100)
    public void test05_arrayMethodsWork() {
        assertEquals(15, calculator.sum(new int[]{1, 2, 3, 4, 5}));
        assertEquals(99, calculator.max(new int[]{10, 99, 4, 56}));
    }

    @Test
    public void test06_stringMethodsWork() {
        assertEquals("avaJ", calculator.reverse("Java"));
        assertTrue(calculator.isPalindrome("A man, a plan, a canal: Panama"));
        assertFalse(calculator.isPalindrome("hello"));
    }

    @Ignore("Demo for @Ignore annotation")
    @Test
    public void test07_skippedDemo() {
        assertTrue(false);
    }
}
