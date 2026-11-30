package demo

import kotlin.test.Test

class HelperTest {
    private fun count(): Int = OrdersImpl().total()

    @Test
    fun runs() {
        count() + 1
    }
}
