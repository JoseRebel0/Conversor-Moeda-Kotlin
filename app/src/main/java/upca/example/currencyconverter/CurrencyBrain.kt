package upca.example.currencyconverter

enum class Currency(val code: String, val rate: Double) {
    EUR("EUR", 1.0),
    USD("USD", 1.08),
    GBP("GBP", 0.85),
    BRL("BRL", 5.90),
    JPY("JPY", 163.0);

    companion object { // Permite a troca de moeda
        fun next(current: Currency): Currency {
            return when (current) {
                EUR -> USD
                USD -> GBP
                GBP -> BRL
                BRL -> JPY
                JPY -> EUR
            }
        }
    }
}

class CurrencyBrain {
    fun convert(amount: Double, from: Currency, to: Currency): Double {
        return amount / from.rate * to.rate
    }
}