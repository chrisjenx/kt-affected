package demo

import kotlin.test.Test

class OrderTest {
    private val graph = AppGraph()

    @Test
    fun runs() {
        graph.orders.total()
    }
}
