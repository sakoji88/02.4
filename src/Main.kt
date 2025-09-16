fun main() {
    println("Введите выражение в формате: ЧИСЛО1 ЧИСЛО2 ОПЕРАЦИЯ")
    println("Например: 5.5 3.2 +")

    val input = readLine() ?: ""
    val parts = input.trim().split(" ")

    if (parts.size != 3) {
        println("Ошибка: неверный формат ввода")
        return
    }

    try {
        val number1 = parts[0].toDouble()
        val number2 = parts[1].toDouble()
        val operation = parts[2]

        val result = when (operation) {
            "+" -> number1 + number2
            "-" -> number1 - number2
            "*" -> number1 * number2
            "/" -> {
                if (number2 == 0.0) {
                    println("Ошибка: деление на ноль")
                    return
                } else {
                    number1 / number2
                }
            }
            else -> {
                println("Ошибка: неизвестная операция '$operation'")
                println("Доступные операции: +, -, *, /")
                return
            }
        }

        // Форматируем результат: если это целое число, выводим без дробной части
        if (result == result.toInt().toDouble()) {
            println("Результат: ${result.toInt()}")
        } else {
            println("Результат: $result")
        }

    } catch (e: NumberFormatException) {
        println("Ошибка: некорректные числа")
    }
}