package demo

import kotlin.test.Test

class CountTest {
    @Test
    fun runs() {
        val o: Orders = OrdersImpl()
        o.count()
    }
}
