
fun containsValue(numbers: List<Int>, target: Int) {

    var found = false

    for (i in numbers) {
        if (i == target) {
            found = true
        }
    }

    if (found) {
        println("Yes")
    } else {
        println("No")
    }
}

fun main() {
    val numbers = listOf(8, 0, 1, 5)

    containsValue(numbers, 1)
}
