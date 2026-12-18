package main.kotlin

import kotlinx.serialization.json.Json
import java.nio.file.Files
import java.nio.file.Path

fun saveBudget(expenses: MutableList<WeekBudget>, targetFile: Path): Int {
    val jsonStr = Json.encodeToString(expenses)

    Files.createDirectories(targetFile.parent) // if dont exist
    Files.writeString(targetFile, jsonStr)

    return 1
}

fun budget(): Int {
    println("<!-- Giving the Budget for a Week --!>")
    val (week, year) = chooseWeek()
    val budgets = decodeBudget()

    println("Please provide a budget amount you will allocate for the ${week}th week of the year ${year}.")
    val budgetSen = (readln().toFloat()*100).toInt()
    require(budgetSen >= 0)

    val budgetCheck = budgets.indexOfFirst { (it.week == week) && (it.year == year) }
    if (budgetCheck == -1) {
        budgets.add(WeekBudget(
            week,
            year,
            budgetSen
        ))
        saveBudget(budgets, budgetFilePath)
    } else {
        val record = budgets[budgetCheck].budgetSen
        println("There seem to be already a budget of RM ${"%.2f".format(record.toFloat()/100)} planned for the ${week}th week of the year ${year}.\n" +
                "Are you sure you want to overwrite the previous budget [Any non-zero value will be considered as \"True\"]?")
        val proceed = readln()
        when (proceed) {
            "0" -> {
                return 2 }
            else -> {
                budgets[budgetCheck].budgetSen = budgetSen
                saveBudget(budgets, budgetFilePath)
            }
        }
    }
    println("Budget saved successfully.")
    return 1
}