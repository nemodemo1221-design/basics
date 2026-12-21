
fun countGeneral(numbers: List<Int>) {

    val checkedNumbers = mutableListOf<Int>()

    for (i in numbers) {

        if (!checkedNumbers.contains(i)) {

            var count = 0

            for (j in numbers) {
                if (i == j) {
                    count++
                }
            }

            println("$i->$count")

            checkedNumbers.add(i)
        }
    }
}

fun main() {
    val numbers = listOf(1, 2, 3, 1, 3, 6)

    countGeneral(numbers)
}
