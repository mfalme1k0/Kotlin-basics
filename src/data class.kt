data class User(val name: String, val age: Int, val email: String){
    fun info() {
        println("Username is $name age is $age email is $email")
    }
    }
fun main() {
//create an object
    val User1 = User("Alice", 28, "Alice@protonmail.com")
    print(User1)
    User1.info()
    //copy()
    val User2 = User1.copy(name = "Kate", email = "katlyn@gmail.com")
    println(User2)
    User2.info()
}