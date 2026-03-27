fun main(){
    /*
    for loops - used to iterate through a collection:array, list
     */
    val students = listOf("JAck", "Magdalene", "Kamau", "Wangeci")
    println(students)
    //loop through lists
    for(x in students)
        println(x)
    //looping through arrays
    var fruits = arrayOf("apples", "oranges", "bananas")
    for(fruit in fruits){
        println(fruit)
    }
    //looping through a range  2..8
    for(y in 2..8){
        println(y)
    }
    //loop through range e-j
    for(z in 'e'..'j')
        println(z)
}