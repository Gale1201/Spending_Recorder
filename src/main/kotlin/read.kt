package main.kotlin

fun read(): Int {
    while (true) {
        println("Please choose if you want to read the record's of a day [enter \"0\"], or a week [enter \"1\"].")
        val cmd = readln()
        val status = when (cmd) {
            "0" -> readDay()
            "1" -> readWeek()
            else -> 0
        }
        if (status == 1) {break}
        println("Invalid command. Please try again.")
    }
    return 1
}

fun readWeek(): Int {
    val days = decodeSpending()
    val week: String
    val year: String

    while (true) {
        println("Please key in one of the following to choose a week:\n" +
                "A week identifier in the format [MM\\yyyy] where the week identifier is an integer from 1 - 52. [e.g. 16\\2026 means 16th week of 2026] OR\n" +
                "A date in the format [DD\\MM\\YYYY], at which the week of that given day will be chosen. Entering nothing will default to this week.")
        val chosenIdentifier = readln()
        val deconstructedIdentifier = chosenIdentifier.split("/","\\","-")

        when (deconstructedIdentifier.size) {
            3 -> { //date identifier
                week = getWeek(chosenIdentifier)
                year = deconstructedIdentifier[2]
                break
            }

            2 -> { //week identifier
                week = deconstructedIdentifier[0]
                year = deconstructedIdentifier[1]
                break
            }

            1 -> {
                week = getWeek("")
                year = getYear("")
                break
            }

            else -> {
                println("Incorrect Identifier. Please try again.\n")
            }
        }
    }

    val matchingDays = days.filter { (it.week == week) && (it.year == year) }
    var totalSenWeek = 0
    var daysInTheWeek = 0

    for ((date, _, _, totalSen, spending) in matchingDays.reversed()) {
        daysInTheWeek += 1
        var spendingText = ""
        for ((purpose, spendingSen) in spending) {
            val floatSen = spendingSen.toFloat()
            spendingText += "$purpose: RM ${"%.2f".format(floatSen/100)}\n"
        }
        val text = "The date \"$date\" has the following spending:\n$spendingText" + "Total: RM ${"%.2f".format(
            totalSen.toFloat()/100)}"
        totalSenWeek += totalSen
        println(text)
    }

    println("The ${week}th week of the Year $year: " +
            "Total spending of this week is RM ${"%.2f".format(totalSenWeek.toFloat()/100)}\n" +
            "Average spending of this week is RM ${"%.2f".format(totalSenWeek.toFloat() / 100 / daysInTheWeek)}\n")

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
            val deconstructedDate = getDate(keyInDate)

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
    val text = "The date \"${chosenDay.date}\" has the following spending:\n" + spendingText + "Total: RM ${"%.2f".format(chosenDay.totalSen.toFloat()/100)}"
    println(text)

    return 1
}
