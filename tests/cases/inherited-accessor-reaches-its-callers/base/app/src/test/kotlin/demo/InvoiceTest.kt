package demo

import kotlin.test.Test

class InvoiceTest {
    private val graph = AppGraph()

    @Test
    fun runs() {
        graph.invoiceCount
    }
}
