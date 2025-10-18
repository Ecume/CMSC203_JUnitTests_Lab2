import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GradeBookTester {

    private GradeBook gr1;
    private GradeBook gr2;

    @BeforeEach
    void setUp() {
        gr1 = new GradeBook(5);
        gr2 = new GradeBook(5);
        gr1.addScore(50.0);
        gr1.addScore(75.0);
        gr2.addScore(80.0);
        gr2.addScore(90.0);
    }

    @AfterEach
    void tearDown(){
        gr1 = null;
        gr2 = null;
    }

    @Test
    void addScore() {
        assertTrue(gr1.toString().equals("50.0 75.0"),  "gr1 scores should be '50.0 75.0'");
        assertTrue(gr2.toString().equals("80.0 90.0"),  "gr2 scores should be '80.0 90.0'");

        assertEquals(2, gr1.getScoreSize());

        assertEquals(2, gr1.getScoreSize(), "gr1 should have 2 scores");
        assertEquals(2, gr2.getScoreSize(), "gr2 should have 3 scores");

    }

    @Test
    void testSum() {
        assertEquals(125.0, gr1.sum(), 0.001, "Sum of gr1 should be 125.0");
        assertEquals(170.0, gr2.sum(), 0.001, "Sum of gr2 should be 170.0");


    }

    @Test
    void testMinimum() {
        assertEquals(50.0, gr1.minimum(), 0.001, "Minimum of gr1 should be 50.0");
        assertEquals(80.0, gr2.minimum(), 0.001, "Minimum of gr2 should be 80.0");
    }

    @Test
    void testFinalScore() {
        
        assertEquals(75.0, gr1.finalScore(), 0.001, "Final score of gr1 should be 75.0");

        
        assertEquals(90.0, gr2.finalScore(), 0.001, "Final score of gr2 should be 90.0");
    }
}