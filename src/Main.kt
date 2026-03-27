//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    print("Enter your name: ")
    var user_name= readlnOrNull()
    print("how old are you?")
    var age= readlnOrNull()
    println("hello, good afternoon $user_name,you are $age years old")
    //ask user for two numbers
    print("enter first number:")
    var num1 = readLine()!!.toInt()
    print("enter second number")
    var num2: Int = readLine()!!.toInt()
    var sum = num1 + num2
    println("sum is $sum")

}