
fun analyzeScores(scores: List<Int>) {

    var sum = 0

    for (i in scores) {
        sum = sum + i
    }

    val average = sum.toDouble() / scores.size

    var above = 0
    var below = 0
    var equal = 0

    for (i in scores) {
        if (i > average) {
            above++
        } else if (i < average) {
            below++
        } else {
            equal++
        }
    }

    println("Above average: $above")
    println("Below average: $below")
    println("Equal average: $equal")
}

fun main() {
    val scores = listOf(8, 5, 1, 3)

    analyzeScores(scores)
}
