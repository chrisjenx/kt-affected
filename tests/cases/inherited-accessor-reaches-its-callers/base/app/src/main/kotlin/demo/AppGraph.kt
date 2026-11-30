package demo

interface Accessors {
    val orders: Orders get() = OrdersImpl()
}

class AppGraph : Accessors {
    val invoiceCount: Int = 0
}
