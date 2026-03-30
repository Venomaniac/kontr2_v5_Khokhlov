class DairyProd(name: String,
                weight: Double,
                fatContent: Double,
                manufacturer: String,
                price: Double):AbsDairyProd(name, weight, fatContent, manufacturer, price) {
    override fun getType() = "Молочное изделие"
}