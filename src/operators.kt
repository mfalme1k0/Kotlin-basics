//arithmetic operators + - * / %
//used to perform operations on variables
//+ -addition
fun main (){
    var x = 10
    var y = 5
    println("the sum of $x and $y is ${x + y}")
    //subtraction -
    println("The difference is ${x - y}")
    //multiplication *
    println("The product of x and y is ${x * y}")
    //division /
    println("the division is ${x / y}")
    //modulus % the remainder of division
    println("the remainder of division is ${x % y}")
    //increment
    ++x //x + 1
    println("the new value of x is ${x}")
    //decrement
    --y //y - 1
    println("the new value of y is ${y}")
    //assignment operators
    //assign values to varisbles
    var a = 30
    println("a is $a")
    //additional assignments operator +=
    a += 5 // x = x+ 5
    println("the new value of a is ${a}")

    //logical operators and &&, or ||, not !
    //and && returns true if both statements are true
    var b = 5
    println(b>3 && b<10)
    // or || returns true if one statement is true
    println(b<3||b<10)
    //not ! returns the reverse
    println(!(b<3))
    //comparison operators >, <, >=, <=, ==
    var c = 30
    var d = 50
    println("is $c greater than $d ${c>d}")
    println("is $c less than $d ${c<d}")
    println("is $c equalto $d ${c==d}")
    println("is $c greater than or equal to $d ${c>=d}")
    println("is $c less than or equal to $d ${c<=d}")
    println("is $c not equal to $d ${c!=d}")
    //null safety operators
    // ?.-safe call operators - checks for null before calling a function
    //?elvis operator - provides a default operator if the value on the left is null
    //!! -not -null assertion-forces kotlin to treat something as non-null




}
