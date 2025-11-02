import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class GreetingTest {

    @Test
    void testHelloBasic() {
        // 1. Arrange (ยังไม่มีคลาสนี้)
        // Greeting greeting = new Greeting();

        // 2. Act (ยังไม่มีเมธอดนี้)
        // String result = greeting.sayHello("World");

        // 3. Assert (ตอนนี้เราจะ "แกล้ง" ให้มันพัง เพื่อให้ได้สถานะ RED)
        assertEquals("Hello, World", "test failed");
    }
}

