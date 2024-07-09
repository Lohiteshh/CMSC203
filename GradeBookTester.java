package lab3;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GradeBookTest {
    GradeBook g1;
    GradeBook g2;

    @BeforeEach
    void setUp() {
        g1 = new GradeBook(5);
        g2 = new GradeBook(5);

        initializeGradeBook(g1, new double[]{85, 90, 78, 88});
        initializeGradeBook(g2, new double[]{65, 75, 85, 95});
    }

    @AfterEach
    void tearDown() {
        g1 = null;
        g2 = null;
    }

    private void initializeGradeBook(GradeBook gradeBook, double[] scores) {
        for (double score : scores) {
            gradeBook.addScore(score);
        }
    }

    @Test
    void testAddScore() {
        g1.addScore(92);
        g2.addScore(82);
        assertEquals("85.0 90.0 78.0 88.0 92.0 ", g1.toString());
        assertEquals("65.0 75.0 85.0 95.0 82.0 ", g2.toString());
    }

    @Test
    void testSum() {
        assertEquals(341, g1.sum(), 0.001);
        assertEquals(320, g2.sum(), 0.001);
    }

    @Test
    void testMinimum() {
        assertEquals(78, g1.minimum(), 0.001);
        assertEquals(65, g2.minimum(), 0.001);
    }

    @Test
    void testFinalScore() {
        assertEquals(263, g1.finalScore(), 0.001);
        assertEquals(255, g2.finalScore(), 0.001);
    }

    @Test
    void testGetScoreSize() {
        assertEquals(4, g1.getScoreSize());
        assertEquals(4, g2.getScoreSize());
    }

    @Test
    void testToString() {
        assertEquals("85.0 90.0 78.0 88.0 0.0 ", g1.toString());
        assertEquals("65.0 75.0 85.0 95.0 0.0 ", g2.toString());
    }
}