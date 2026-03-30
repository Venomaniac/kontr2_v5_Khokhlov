import kotlinx.coroutines.*
abstract class AbsDairyProd(protected val name: String,
                            protected val weight: Double,
                            protected val fatContent: Double,
                            protected val manufacturer: String,
                            protected val price: Double):Product {
    abstract fun getType(): String
    override fun getInfo()
    {
        println("Тип: ${getType()}" +
                "\nНазвание: $name" +
                "\nВес: $weight кг" +
                "\nЖирность: $fatContent" +
                "\nПроизводитель: $manufacturer" +
                "\nЦена: $price руб.\n")
    }
    fun showWithDelay() {
        println("Задержка для: $name")
        Thread.sleep(2000)
        getInfo()
    }
    override suspend fun processWithDelay(n: Int) {
        repeat(n) { i ->
            delay(1000)
            println("[$name] Запуск ${i + 1}/$n")
        }
    }
}