import kotlinx.coroutines.*
suspend fun main() = coroutineScope {
    println("--- Молочные изделия ---\n")
    val products = Array(3) { i ->
        println("\n--- Продукт ${i + 1} ---")
        print("Название: ")
        val name = readln()
        print("Вес (кг): ")
        val weight = readln().toDouble()
        print("Жирность (%): ")
        val fat = readln().toDouble()
        print("Производитель: ")
        val manufacturer = readln()
        print("Цена (руб): ")
        val price = readln().toDouble()
        DairyProd(name, weight, fat, manufacturer, price)
    }
    println("\n--- Функция с задержкой ---")
    products.forEach { it.showWithDelay() }
    print("\nСколько раз запустить в сопрограмме? ")
    val n = readln().toInt()
    println("\n--- Сопрограммы ---")
    products.forEach { product ->
        launch {
            product.processWithDelay(n)
        }
    }
    delay(3000)
    println("\nГотово")
}