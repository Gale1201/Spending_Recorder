package main.kotlin

import kotlinx.serialization.json.Json

import java.nio.file.Files
import java.nio.file.Path

fun saveSpending(expenses: MutableList<Day>, targetFile: Path): Int {
    val jsonStr = Json.encodeToString(expenses)

    Files.createDirectories(targetFile.parent) // if dont exist
    Files.writeString(targetFile, jsonStr)

    return 1
}

fun write(days: MutableList<Day>): MutableList<Day> {
    println("<!-- Write Expense for a Given Day --!>")
    fun askAmount(): Int { // ask amount
        var amount: Float
        val amountSen: Int

        println("Enter amount spent:")
        try {
            amount = readln().toFloat()
            require(amount > 0f) {"Amount should be greater than zero. Please try again."}
            amountSen = (amount*100).toInt()
            return amountSen
        } catch (e: Exception) {
            println("Error occurred: ${e.message}")
            return 0
        }
    }

    fun askPurpose(): String {
        println("Enter purpose of spending. Check \"help\" for quick keys:")
        val text = when (val purpose = readln()) {
            "0", "Drk" -> "Drink"
            "1", "Lnh" -> "Lunch"
            "2", "Dnr" -> "Dinner"
            else -> purpose
        }
        return text
    }

    println("Please key in a date in the format [DD\\MM\\YYYY]. Entering nothing will default to today.")
    val keyInDate = readln()
    val deconstructedDate = getDate(keyInDate)
    val day: Day

    val indexOfDay = days.indexOfFirst { it.date == deconstructedDate }
    day = if (indexOfDay == -1) {
        Day(deconstructedDate, getWeek(""), getYear("") ,0, mutableMapOf())
    } else {
        days[indexOfDay]
    }

    var amountSen: Int

    while (true) {

        while (true) {
            amountSen = askAmount()
            if (amountSen > 0) {break}
        }

        while (true) { // ask purpose of spending
            val text = askPurpose()

            if (day.spending.containsKey(text)) { // if there's conflicting records
                val record = day.spending[text]!!
                println("The date $deconstructedDate has already the listing \"$text\" of $record.\n" +
                        "Are you sure you want to overwrite the previous record? [Any non-zero (0) value will be treated as \"True\"]")
                val proceed = readln()
                if (proceed != "0") { // if to overwrite
                    day.spending[text] = amountSen
                    day.totalSen += amountSen
                    day.totalSen -= record
                    val displaySen = amountSen / 100
                    println("The listing \"$text\" has been successfully overwritten with the new amount \"$displaySen\".")
                }
                break
            }
            day.spending.getOrPut(text) { amountSen }
            day.totalSen += amountSen
            break
        }

        // check if there's more spending
        println("Is there any other spending for this day? [Any value that is not 0 will be treated as \"true\"].")
        val proceed = readln()
        if (proceed == "0") {break}
        else {continue}
    }
    if (indexOfDay == -1) {
        days.add(day)
    } else {
        days[indexOfDay] = day
    }

    return days
}