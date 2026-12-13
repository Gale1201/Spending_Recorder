package main.kotlin

import java.time.temporal.WeekFields
import java.time.LocalDate
import java.time.format.DateTimeFormatter

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

import java.nio.file.Path
import java.nio.file.Files

val expenseFilePath: Path = Path.of("data","expenses.json")
val budgetFilePath: Path = Path.of("data","budget.json")

@Serializable
data class Day (
    val date: String,
    val week: String,
    val year: String,
    var totalSen: Int,
    var spending: MutableMap<String, Int>,
)

@Serializable
data class WeekBudget (
    val week: String,
    val year: String,
    val budgetSen: Int,
)

fun decodeSpending(): MutableList<Day> {
    if (!Files.exists(expenseFilePath)) {
        return mutableListOf()
    }
    val jsonString = Files.readString(expenseFilePath)
    return Json.decodeFromString(jsonString)
}

fun commandFour(): Int {
    println("Invalid command. If you need help, type \"0\" in the command.")
    return 1
}

fun destroy(): Int {
    println(
        "Are you sure you want to wipe all records stored in \"expenses.json\" and \"budget.json\"?\n" +
                "This action cannot be undone. [Enter 1 or \"True\" to proceed, enter 0 or \"False\" to cancel]"
    )
    val proceed = readln().lowercase()
    when (proceed) {
        "0", "true" -> {
            return 1
        }
        "1", "false" -> {
            saveSpending(mutableListOf(), expenseFilePath)
            saveSpending(mutableListOf(), expenseFilePath)
            return 1
        }
        else -> {
            println("Invalid command. Returning to command prompt.")
            return 2
        }
    }
}

fun getDate(dateString: String): String {
    var deconstructedDate: String?

    if (dateString == "") { // default value
        val today = LocalDate.now()
        deconstructedDate = DateTimeFormatter.ofPattern("dd.MM.yyyy").format(today)
    } else {
        val givenDate = dateString.split("/","\\","-")
        val day = givenDate[0]; val month = givenDate[1]; val year = givenDate[2]

        deconstructedDate = "$day.$month.$year"
    }
    return deconstructedDate
}

fun getWeek(dateString: String): String {
    var chosenDay: LocalDate = LocalDate.now()
    if (dateString != "") { // if date is given
        val givenDate = dateString.split("/","\\","-")
        val day = givenDate[0]; val month = givenDate[1]; val year = givenDate[2]

        val date = "$year-$month-$day"
        chosenDay = LocalDate.parse(date)
    }
    val sWeekFields = WeekFields.of(java.time.DayOfWeek.MONDAY, 1)
    val week = chosenDay.get(sWeekFields.weekOfYear())
    return week.toString()
}

fun getYear(dateString: String): String {
    if (dateString != "") {
        val givenDate = dateString.split("/","\\","-")
        return givenDate[2]
    }
    return LocalDate.now().year.toString()
}

fun commandManager(command: String): Int {
    val cmd = when (command) {
        "exit", "ex", "-1" -> -1
        "help", "hp", "0" -> 0
        "read", "rd", "1" -> 1
        "write", "wr", "2" -> 2
        "tabulate", "tb", "3" -> 3
        else -> 4
    }
    return cmd
}