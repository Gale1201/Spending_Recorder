package main.kotlin

fun help(): Int {
    println("<!-- Help Center --!>")
    println("Here are the list of command:\n" +
            "\"-1\" OR \"exit\" OR \"ex\"               exit the program\n" +
            "\"0\" OR \"help\" OR \"hp\"                ask for help (this message)\n" +
            "\"1\" OR \"read\" OR \"rd\"                read the record for one day\n" +
            "\"2\" OR \"write\" OR \"wr\"               write the record for one day\n" +
            "\"3\" OR \"budget\" OR \"bg\"              give a budget for a week\n" +
            "\"4\" OR \"destroy\" OR \"ds\"             remove all records from storage.\n" +

            "\nIn the \"write\" section, you may be asked to gave a purpose for the spending. Here are some shortcuts that can be used: \n" +
            "\n\"0\" OR \"Drk\"                   Drink\n" +
            "\"1\" OR \"Lnh\"                   Lunch\n" +
            "\"2\" OR \"Dnr\"                   Dinner\n"
    )
    return 1
}