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
    println("<!-- Read the Expenses and Budget for a Week --!>")
    val days = decodeSpending()
    val budgets = decodeBudget()

    val (week, year) = chooseWeek()

    val matchingDays = days.filter { (it.week == week) && (it.year == year) }
    val budgetWeek = budgets.filter { (it.week == week) && (it.year == year) }

    var totalSenWeek = 0
    var daysInTheWeek = 0
    var text: String?

    println("---- Start of Week ${week}/${year}'s Record ----")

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

    when (budgetWeek.isEmpty()) {
        true -> {
            text = "There seem to be no budget set for this week."
        }
        false -> {
            val budget = budgetWeek[0].budgetSen
            text = "For this week, a budget of RM ${"%.2f".format(budget.toFloat() / 100)} had been allocated."
            text += if (totalSenWeek > budget) {
                "\nYou seem to have overspent the said budget by RM ${"%.2f".format(
                    (totalSenWeek-budget).toFloat()/100)}."
            } else if (totalSenWeek < budget) {
                "\nYou have for now spent RM ${"%.2f".format(
                    (budget-totalSenWeek).toFloat()/100)} less than the given budget."
            } else {
                "\nYou spent exactly the same as the given budget."
            }
        }
    }

    println("For the ${week}th week of the Year $year:\n" +
            "Total spending of this week is RM ${"%.2f".format(totalSenWeek.toFloat()/100)}\n" +
            "Average spending of this week is RM ${"%.2f".format(totalSenWeek.toFloat() / 100 / daysInTheWeek)}\n" +
            text +
            "\n---- End of Week ${week}/${year}'s Record ----"
    )

    return 1
}

fun readDay(): Int {
    println("<!-- Read the Expenses for a Day --!>")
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
