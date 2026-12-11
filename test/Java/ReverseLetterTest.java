import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ReverseLetterTest {

    @Test
    void normalLine() {
        ReverseLetter checks1 = new ReverseLetter("J@va the be$t!123");
        assertEquals("t@eb eht av$J!123", checks1.reverseLetter());
    }

    @Test
    void emptyLine() {
        ReverseLetter checks1 = new ReverseLetter("");
        assertEquals("", checks1.reverseLetter());
    }

    @Test
    void oneletter() {
        ReverseLetter checks1 = new ReverseLetter("a");
        assertEquals("a", checks1.reverseLetter());
    }

    @Test
    void lineWithoutLetter() {
        ReverseLetter checks1 = new ReverseLetter("123 !@#");
        assertEquals("123 !@#", checks1.reverseLetter());
    }

    @Test
    void SymbolsAtTheEdgesAndInTheMiddle() {
        ReverseLetter checks1 = new ReverseLetter("1J@va th3e be$t!123");
        assertEquals("1t@eb eh3t av$J!123", checks1.reverseLetter());
    }

    @Test
    void letterCase() {
        ReverseLetter checks1 = new ReverseLetter("J@va The Be$t!123");
        assertEquals("t@eB ehT av$J!123", checks1.reverseLetter());
    }

    @Test
    void nullTest() {
        ReverseLetter checks1 = new ReverseLetter(null);
        assertEquals("", checks1.reverseLetter());
    }
}
