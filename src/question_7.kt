
fun reverseArray(numbers: List<Int>) {

    for (i in numbers.size - 1 downTo 0) {
        print("${numbers[i]} ")
    }
}

fun main() {
    val numbers = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

    reverseArray(numbers)
}
