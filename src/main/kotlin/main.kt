package main.kotlin

fun exit(): Int {
    println("Program exited successfully")
    return 0
}

fun pass(): Int {
    return 1
}

fun main() {
    var status: Int
    while (true) {
        println("Enter any command:")
        val cmd = commandManager(readln())

        status = when (cmd) {
            -1 -> exit()
            0 -> help()
            1 -> read()
            2 -> saveSpending(write(decodeSpending()),expenseFilePath)
            3 -> pass()
            4 -> destroy()
            else -> commandFour()
        }
        if (status == 0) break
    }
}