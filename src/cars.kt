class Cars{
    var name:String=""
    var make:String=""
    var model:String=""
    var color:String=""
    var year:Int=0
    var mileage:Int=0

    fun displayinfo(){
        println("This is a $name $make $model , $color in color made in year $year and has a mileage of $mileage")
    }

}
fun main(){
    val car1 = Cars()
    car1.name="Volvo"
    car1.make="elec"
    car1.model="404"
    car1.color="Blue"
    car1.year=1949
    car1.mileage=234098
    car1.displayinfo()

    val car2 = Cars()
    car2.name="Peugeot"
    car2.make="saloon"
    car2.model="405"
    car2.color="Black"
    car2.year=1978
    car2.mileage=46798
    car2.displayinfo()

    val car3 = Cars()
    car3.name="Nissan"
    car3.make="sunny"
    car3.model="e98"
    car3.color="Beige"
    car3.year=1999
    car3.mileage=4670
    car3.displayinfo()

    val car4 = Cars()
    car4.name="BMW"
    car4.make="Golf"
    car4.model="GTI"
    car4.color="Matte red"
    car4.year=1996
    car4.mileage=46
    car4.displayinfo()
}