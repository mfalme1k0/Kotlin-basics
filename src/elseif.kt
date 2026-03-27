/*
else...if - tests if another condition is true
if(condition1){
//block of code executed if condition1 is true
}else if (condition2){
//block of code is executed if condition 2 is true
}else{
//block of code executed if all conditions are false
 */
fun main () {
    print("enter marks to print grade:")
    var marks = readLine()!!.toIntOrNull() ?:0
    if (marks in 90..100) {
        println("Grade:A")
    }else if (marks >=80){
        println("Grade:B")
    }else if(marks>=70){
        println("Grade:C")
    }else if(marks>=60) {
        println("Grade:D")
    }else{
            println("FAIL")
    }
    }



