import org.example.metro_app.requireCall
import org.example.metro_app.requireCall2
import kotlin.test.Test

class PowerAssertTest {
  @Test
  fun testRequireFunction() {
    val value = ""
    require(value.isNotEmpty()) { "Value should not be empty" }
  }

  @Test
  fun call() {
    requireCall()
  }

  @Test
  fun call2() {
    requireCall2()
  }
}
