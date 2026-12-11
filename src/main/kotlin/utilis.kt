package main.kotlin

import java.time.LocalDate
import java.time.format.DateTimeFormatter

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

import java.nio.file.Path
import java.nio.file.Files

val filePath: Path = Path.of("data","expenses.json")

@Serializable
data class Day (
    val date: String,
    var totalSen: Int,
    var spending: MutableMap<String, Int>,
)

fun decodeSpending(): MutableList<Day> {
    if (!Files.exists(filePath)) {
        return mutableListOf()
    }
    val jsonString = Files.readString(filePath)
    return Json.decodeFromString(jsonString)
}

fun commandFour(): Int {
    println("Invalid command. If you need help, type \"0\" in the command.")
    return 0
}

fun readDay(dateString: String): String {
    var deconstructedDate: String?

    if (dateString == "") { // default value
        val today = LocalDate.now()
        deconstructedDate = DateTimeFormatter.ofPattern("dd.MM.yyyy").format(today)
    } else {
        val givenDate = dateString.split("/","\\")
        val day = givenDate[0]; val month = givenDate[1]; val year = givenDate[2]

        deconstructedDate = "$day.$month.$year"
    }
    return deconstructedDate
}

fun commandManager(command: String): Int {
    val cmd = when (command) {
        "exit", "ex", "-1" -> -1
        "help", "hp", "0" -> 0
        "read", "rd", "1" -> 1
        "write", "wrt", "2" -> 2
        "tabulate", "tbl", "3" -> 3
        else -> 4
    }
    return cmd
}