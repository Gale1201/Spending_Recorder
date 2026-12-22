package com.example.a1k2spendingrecorder

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import kotlinx.serialization.Serializable
import androidx.lifecycle.ViewModel
//import kotlinx.serialization.json.Json
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
//import com.example.a1k2spendingrecorder.decodeSpending
import kotlin.io.path.div

@Composable
fun getData(fileStr: String): Path {
    val context = LocalContext.current
    val basePath = Paths.get(context.filesDir.absolutePath, "data", fileStr)
    return basePath
}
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

data class InfoState (
    val budgetLeft: MutableList<Day>
)

class BudgetExtractor: ViewModel() {
    var infoState by mutableStateOf(InfoState(
        mutableListOf(
            Day(
                "22/12/2026",
                "52",
                "2026",
                1000,
                mutableMapOf("Lunch" to 1000)
            )
        )
    ))
        private set

    fun write() {

    }
}