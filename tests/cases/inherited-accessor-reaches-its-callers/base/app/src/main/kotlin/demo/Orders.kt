package demo

interface Orders {
    fun total(): Int
    fun count(): Int
}

class OrdersImpl : Orders {
    private val rate = 1

    override fun total(): Int = 10 * rate

    override fun count(): Int = 1
}
