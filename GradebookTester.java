import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;


public class GradebookTester {
    private GradeBook g1;
    private GradeBook g2;

    @Before
    public void setUp() {
        g1 = new GradeBook(5);
        g2 = new GradeBook(5);

        g1.addScore(88.5);
        g1.addScore(92.0);
        g1.addScore(75.0); //
        g2.addScore(70.0);
        g2.addScore(85.5);
        g2.addScore(90.0); //

    }
    @After
    public void tearDown() throws Exception {
        g1 = null;
        g2 = null;
    }
    @Test
    public void testAddScore(){
        assertTrue(g1.toString().equals("88.5 92.0 75.0"));
        assertTrue(g2.toString().equals("70.0 85.5 90.0"));
        assertEquals(3,g1.getScoresSize());
        assertEquals(3, g2.getScoresSize());
        assertTrue(g1.addScore(100.0));
        assertTrue(g1.addScore(65.5));
        assertFalse(g1.addScore(80.0));
    }
    @Test
    public void testSum(){
        assertEquals(88.5 + 92.0 + 75.0, g1.sum(), 0.001);
        assertEquals(70.0 + 85.5 + 90.0, g2.sum(), 0.001);
    }
    @Test
    public void testMinimum(){
        assertEquals(75.0, g1.minimum(), 0.001);
        assertEquals(70.0, g2.minimum(),0.001);
    }
    @Test
    public void testFinalScore() {
        assertEquals((88.5 + 92.0 + 75.0)-75.0, g1.finalScore(), 0.001);
        assertEquals((70.0 + 85.5 + 90.0)-70.0, g2.finalScore(), 0.001);
    }
    @Test
    public void testGetScoreSize() {
        assertEquals(3, g1.getScoresSize());
        assertEquals(3, g2.getScoresSize());
    }
    @Test
    public void testToString() {
        assertEquals("88.5 92.0 75.0", g1.toString());
        assertEquals("70.0 85.5 90.0", g2.toString());
    }
}