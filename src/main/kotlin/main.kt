package main.kotlin

fun main() {
    while (true) {
        println("Enter any command:")
        val cmd = commandManager(readln())

        if (cmd == -1) {
            println("Program exited successfully")
            break
        }
        if (cmd == 2) {
            saveSpending(write(decodeSpending()))}
        else if (cmd == 4) {
            commandFour()}
    }

}