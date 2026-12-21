
fun getMin(numbers: List<Int>): Int {

    var min = numbers[0]

    for (i in numbers) {
        if (i < min) {
            min = i
        }
    }

    return min
}

fun main() {

    val numbers = listOf(8, 0, 1, 5)

    println(getMin(numbers))
}
