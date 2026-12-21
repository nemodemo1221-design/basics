
fun getSecondSmallest(numbers: List<Int>): Int {

    var min = numbers[0]
    var second = Int.MAX_VALUE

    for (i in numbers) {
        if (i < min) {
            second = min
            min = i
        } else if (i > min && i < second) {
            second = i
        }
    }

    return second
}

fun main() {
    val numbers = listOf(1, 9, 0, 5, 4, 2)

    println(getSecondSmallest(numbers))
}
