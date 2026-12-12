package main.kotlin

fun read(): Int {
    while (true) {
        println("Please choose if you want to read the record's of a day [enter \"0\"], or a week [enter \"1\"].")
        val cmd = readln()
        val status = when (cmd) {
            "0" -> readDay()
            "1" -> pass()
            else -> 0
        }
        if (status == 1) {break}
        println("Invalid command. Please try again.")
    }
    return 1
}

fun readDay(): Int {
    val days = decodeSpending()
    var chosenDay: Day
    var spendingText = ""

    while (true) {
        try {
            println("Please key in a date in the format [DD\\MM\\YYYY]. Entering nothing will default to today.")
            val keyInDate = readln()
            val deconstructedDate = readDate(keyInDate)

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
