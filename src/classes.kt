/* class is a blue print /template of creating objects
  object is an instance of a class

class has properties and methods
 */
class Person{
    //properties of a person
    var name:String=""
    var age:Int=0
    var gender:String= ""
    var height:Int=0
    var weight:Int=0

    fun displayinfo(){
        println("Name is $name, age is $age,gender is $gender,height is $height and weight is $weight")
    }
}
fun main(){
    //create an object
    val person1= Person()
    person1.name="Jon"
    person1.age= 22
    person1.gender="Male"
    person1.height= 7
    person1.weight= 30
    //call the function
    person1.displayinfo()
    //create another object
    val person2= Person()
    person2.name="Bloom"
    person2.age= 20
    person2.gender="female"
    person2.height= 5
    person2.weight= 30
    person2.displayinfo()
    //another object
    val person3= Person()
    person3.name="Johan"
    person3.age=77
    person3.gender="Male"
    person3.height= 5
    person3.weight= 30
    person3.displayinfo()

}