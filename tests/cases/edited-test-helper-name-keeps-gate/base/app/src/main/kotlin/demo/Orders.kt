package demo

interface Orders {
    fun total(): Int
    fun count(): Int
}

class OrdersImpl : Orders {
    override fun total(): Int = 10

    override fun count(): Int = 1
}
