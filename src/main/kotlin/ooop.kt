

//fun main(){
//    print("ali")
//}

//
//fun main() {
//    class Car {
//        var brand: String = ""
//        var name: String = ""
//        var year: Int = 0
//
//    }
//
//    val car =Car()
//    car.brand="Toyota"
//    car.name="Toyota 2023"
//    car.year=23
//    println(car.brand)
//    println(car.name)
//    println(car.year)
//
////    we can create the multiple objects
//    val suz=Car()
//    suz.brand="Suz"
//    suz.name="Suz"
//    suz.year=2023
//    println(suz.name)
//    println(suz.year)
//    println(suz.brand)
//
//
//}



//Another way of the declaring is the constructor way

//class Truk(var x: Int, var y: Int)
//fun main(){
//    val truk = Truk(3,4)
//    val truk2= Truk(3,5)
//
//}

//        if we want to define funtion also in the class use tshi

//class Truk(var x: String, var y: String){
//
//    fun display(){
//        println("Truk owner name is : $x  driver name is : $y")
//    }
////    parmetersized is next
//fun speed(maxSpeed: Int) {
//    println("Max speed is: " + maxSpeed)
//}
//}
//
//fun main() {
//    val truk = Truk("ali", "aslam")
//    val truk2 = Truk("ahmad", "Yaqoob")
//    truk.display()
//    truk2.display()
//truk.speed(44)
//
//
//}




//inheritance in the kotlin

open class A{
    val x=4
}

class B: A(){
    fun dis(){
        println("val of the x in the Class A $x" )
    }
}

fun main(){
    var b = B()
    b.dis()

}

