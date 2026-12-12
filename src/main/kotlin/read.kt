package main.kotlin

fun read(): Int {
    val days = decodeSpending()
    var chosenDay: Day
    var spendingText = ""

    while (true) {
        try {
            println("Please key in a date in the format [DD\\MM\\YYYY]. Entering nothing will default to today.")
            val keyInDate = readln()
            val deconstructedDate = readDay(keyInDate)

            val chosenDayIndex = days.indexOfFirst { it.date == deconstructedDate }
            chosenDay = days[chosenDayIndex]
            break
        } catch (e: Exception) {
            println("Error: ${e.message}. Please try again.")
        }
    }

    for ((purpose, spendingSen) in chosenDay.spending) {
        val floatSen = spendingSen.toFloat()
        spendingText += "$purpose: RM ${"%.2f".format(floatSen/100)}\n"
    }
    val text = "The date \"${chosenDay.date}\" has the following spendings:\n" + spendingText + "Total: RM ${"%.2f".format(chosenDay.totalSen.toFloat()/100)}"
    println(text)

    return 1
}
