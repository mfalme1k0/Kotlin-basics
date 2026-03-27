import com.sun.org.apache.xalan.internal.lib.ExsltDatetime.year

class Student(var name:String="", var age:Int=0, var course:String="") {
    fun info(){
        println("Students name is $name , age is $age years and course is $course ")
    }
}
fun main(){
    val student1 = Student(name="Jane", age=20, course="MIT")
    student1.info()
    //another object
    val student2 = Student(name="Marco", age=26, course="Data science")
    student2.info()
    //another object
    val student3 = Student(name="khadija", age=17, course="cybersecurity")
}