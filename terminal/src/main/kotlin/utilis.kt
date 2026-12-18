package main.kotlin

import java.time.temporal.WeekFields
import java.time.LocalDate
import java.time.format.DateTimeFormatter

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

import java.nio.file.Path
import java.nio.file.Files
import java.io.File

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
    var budgetSen: Int,
)

fun chooseWeek(): List<String> {
    val week: String; val year: String
    while (true) {
        println(
            "Please key in one of the following to choose a week:\n" +
                    "A week identifier in the format [MM\\yyyy] where the week identifier is an integer from 1 - 52. [e.g. 16\\2026 means 16th week of 2026] OR\n" +
                    "A date in the format [DD\\MM\\YYYY], at which the week of that given day will be chosen. Entering nothing will default to this week."
        )
        val chosenIdentifier = readln()
        val deconstructedIdentifier = chosenIdentifier.split("/", "\\", "-")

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
    return listOf(week, year)
}

fun decodeSpending(filepath: Path = expenseFilePath): MutableList<Day> {
    if (!Files.exists(filepath)) {
        return mutableListOf()
    }
    val jsonString = Files.readString(filepath)
    return Json.decodeFromString(jsonString)
}

fun decodeBudget(filepath: Path = budgetFilePath): MutableList<WeekBudget> {
    if (!Files.exists(filepath)) {
        return mutableListOf()
    }
    val jsonString = Files.readString(filepath)
    return Json.decodeFromString(jsonString)
}

fun commandFive(): Int {
    println("Invalid command. If you need help, type \"0\" in the command.")
    return 1
}

fun destroy(): Int {
    println("<!-- Delete All Records --!>")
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
        if (givenDate.size < 3) throw IllegalArgumentException("Given date format is invalid")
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
        "budget", "bg", "3" -> 3
        "destroy", "ds", "4" -> 4
        else -> 5
    }
    return cmd
}

fun checkFile(path: String): Int {
    val file = File(path)
    file.createNewFile()
    return 1
}