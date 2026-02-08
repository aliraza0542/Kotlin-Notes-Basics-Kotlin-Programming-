import jdk.internal.util.StaticProperty
import jdk.internal.util.StaticProperty.userName

//fun main() {
//    println("Hello world!")
//}
//
//

//fun main(){
//
//    println("Hello world raza")
//    println("userName")
//
//}
//



//calculaitons

//fun main(){
//
//    println(2+8)
//}



// no new line while printing use print function

//fun main(){
//    val username ="ali"
//    print("Enter your name: ")
//    print(username + "   ")
//    print("Enter your age: ")
//}

/* Mulitline comments as in the c++ */

//variables in the kotlin
//var and val .val for permanent storage and var for temporary storage which
//mean we can change

//fun main() {
//    var name = "ali "
//    val aged = 42
//
//
//    println(name)
//    println(aged)
//
//}

//data type in kotlin ide understands itself that what is the data type.
//how ever we can specify the data type
//
//fun main(){
//val name :String= "ali raza"
//var age :Int= 21
//
////println("Hello $name, Your age is $age")
//
//println("Hello"+name+"age "+age)
//
//}
//
//

fun main(){

//val x: Float = 35E3F
//val y: Double = 12E4
//
//println(x)
//println(y)


//    val isKotlinFun: Boolean = true
//    val isFishTasty: Boolean = false
//    println(isKotlinFun)   // Outputs true
//    println(isFishTasty)


//    type conversion not easy from one tyep to other type.
//    val x: Int = 5
//    val y: Long = x
//    println(y) // Error: Type mismatch

//    you must have to use the functions
//    To convert a numeric data type to another type, you must use one of the
// following functions: toByte(), toShort(), toInt(), toLong(), toFloat(),
// toDouble() or toChar():


//    var x: Int = 5
//    val y: Char = x.toChar()
//    println(x)
//pre and post both work same as c++ Increment and Decrement
//    ++x
//    println(++x)
//x+=43
//    println("value of the x is $x")
//var z :Int=89
//    println(x >= z)


//If you want to declare the variabel first and then initialze then you
//    must have to define the type first other weise it will give error

    var naming :String
    naming ="john"
    println(naming)


//    Accessing the indexes work as same as in c++

//    println("first charcter is "+naming[0])
//    var first: Char=naming[0]
//    println(first)
//
//


//    lenght of the  string by .length fucniton without braces
/*
    var mystr: String="Abcdefghijklmnopqrstuvwxyz"
    println("lenth of string  is "+ mystr.length)
*/


//    built in functions toupper tolower with the braces also
//    println(mystr.uppercase())
//    println(mystr.lowercase())

//    there is one comparing fucniton returns 0 if true txt1.compareTo().txt2

var t1="a"
    var t2="A"
    println(t1.compareTo(t2))


// we can concatenate using .plus() function
    print(t1.plus(t2))
println("")
//    boolean expressions
    println(10==90)


//    if else in the kotlin
    if (4>22){
        println("Large")

    }
    else{
        println("small")
    }

//    Another approcah of the ifelse

    val result=if(2>5){
        "morning "
    }
    else{
        "evening"
    }

    println(result)


//    when expression or you can say switch

//var day=33
//    var res=when(day){
//        1 -> "Monday"
//        2 -> "Tuesday"
//        3 -> "Wednesday"
//        4 -> "Thursday"
//        5 -> "Friday"
//        6 -> "Saturday"
//        7 -> "Sunday"
//        else -> "Invalid Input"
//    }
//    println(res)
//
//}



// while loop in the kotlin

//var i=0
//    while (i<5){
//        println(i)
//i++
//    }


//
//    do{
//        println(i)
//        i++
//if (i==8){
//    break
//    continue}

//    }while (i<15)
//
//

//Arrays in the kotlin
    val cars = arrayOf("Volvo", "BMW", "Ford", "Mazda")

    println(cars[0])
//check if any car is in the string

    if ("Volvo" in cars){
        println("It Exists ")
    }
    else{
        println("It does not Exists ")
    }



    for (x in cars) {
        println(x)
    }

    for (x in 'a'..'h')
    {
        println(x)
    }


    fun myFunction() {
        println("I just got executed!")
    }

    myFunction()

//    function with the parameters

    fun myFunction(fname: String, age: Int) {
        println(fname + " is " + age)
    }


        myFunction("John", 35)
        myFunction("Jane", 32)
        myFunction("George", 15)



}

