interface Product {
    fun getInfo()
    suspend fun processWithDelay(n: Int)
}