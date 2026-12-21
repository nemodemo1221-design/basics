
fun calculateEven(numbers: List<Int>): Int {

    var sum = 0

    for (i in numbers) {
        if (i % 2 == 0) {
            sum = sum + i
        }
    }

    return sum
}

fun main() {
    val numbers = listOf(1, 4, 2, 5, -1, 8)

    println(calculateEven(numbers))
}
