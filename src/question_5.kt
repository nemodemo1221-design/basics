
fun assignGrades(scores: List<Int>) {

    var best = scores[0]

    for (i in scores) {
        if (i > best) {
            best = i
        }
    }

    for (i in scores.indices) {

        var grade = "F"

        if (scores[i] >= best - 10) {
            grade = "A"
        } else if (scores[i] >= best - 20) {
            grade = "B"
        } else if (scores[i] >= best - 30) {
            grade = "C"
        } else if (scores[i] >= best - 40) {
            grade = "D"
        }

        println("Student ${i + 1} score is ${scores[i]} and grade is $grade")
    }
}

fun main() {
    val scores = listOf(40, 55, 70, 58)

    assignGrades(scores)
}
