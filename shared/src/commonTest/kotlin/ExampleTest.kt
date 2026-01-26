import kotlin.test.assertTrue
import de.infix.testBalloon.framework.core.testSuite
import kotlin.test.assertFalse

val ExampleTest by testSuite {
    test("test") {
        assertTrue(true)
    }

    test("test 2") {
        assertFalse(true)
    }
}