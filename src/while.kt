/*
while executes a block of code as long as a conditiion is true
while(condition){
block of code to be executed if condition is true
}
 */
fun main (){
    var x=1
    while(x<=5){
        println(x)
        x++
    }
    //use a while loop to print 15..8
    /*
    do {
    block of code to be executed if condition is true
    }while(condition)
     */
    //print 3..9
    var y=3
    do{
        println("The number is ${y}")
        y++
    }while(y<=9)
}