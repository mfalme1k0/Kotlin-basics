import kotlin.math.roundToInt

//block of code that does a specific task
    fun main(){
        println("Hello, from main function")
        firefox()
        greetings(name = "marvin", age = 17)
        greetings(name = "Mary", age = 23)
        greetings(name = "Michael")
        greetings()
       //store returned value in a variable
        var result = addtwonumbers(x = 65, y = 34)
        println(result)
        //print the returned value
        println(addtwonumbers(x = 82, y = 45))
        println( multiply(a = 25, b = 63))
    println( area(l = 13, w = 21))

    println( circle(r = 33))


    }


    //another function
    fun firefox(){
        println("hello, this is a kotlin function")
    }
//function with parameters
fun greetings(name:String="student", age: Int=18){
    println("Hello $name, you are $age years old")

}
    //functions with return keyword
    fun addtwonumbers(x: Int, y: Int):Int{
        return x + y

    }
    //function that multiplies two numbers
    //shorthand
    fun multiply(a:Int=7, b:Int=22) = a * b
//function that calculates area of a rectangle(length*width)
fun area(l:Int, w:Int):Int{
    return l * w
}
    //function to calculate area of a circle(3.14*r*r)
    fun circle(r:Int): Double {
        return (3.14*r*r)

    }