
fun getDistinctNumbers(numbers: List<Int>) {

    val distinctNumbers = mutableListOf<Int>()

    for (i in numbers) {

        if (!distinctNumbers.contains(i)) {
            distinctNumbers.add(i)
        }
    }

    println("The number of distinct numbers is ${distinctNumbers.size}")

    print("The distinct numbers are: ")

    for (i in distinctNumbers) {
        print("$i ")
    }
}

fun main() {
    val numbers = listOf(1, 2, 3, 2, 1, 6, 3, 4, 5, 2)

    getDistinctNumbers(numbers)
}
