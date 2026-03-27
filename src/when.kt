// when expression -checks a value or condition and runs the matching code
fun main() {
    //a program that asks user for number then displays the day of the week
    print("enter number to display day of the week:")
    var num = readlnOrNull()?.toIntOrNull()
    when (num) {
        1 -> println("Today is monday")
        2 -> println("Today is tuesday")
        3 -> println("Today is wednesday")
        4 -> println("Today is thursday")
        5 -> println("Today is friday")
        6 -> println("Today is saturday")
        7 -> println("Today is sunday")
        else -> println("invalid day")
   }
    //a program that asks users for marks then prints grade
  print("enter marks to print grade:")
    var marks = readln().toIntOrNull() ?:0
    when{
        marks in 90..100->println("Grade:A")
        marks >=80 -> println("Grade:B")
        marks>=70 -> println("Grade:C")
        marks>=60 -> println("Grade:D")
        else -> println("Fail")
    }
}