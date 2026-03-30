fun main(){
val obj=Car()
obj.move()
obj.hoot()
}
open class Vehicle{
    fun move(){
    println("the vehicle can move ")
    }
}
class Car:Vehicle(){
    fun hoot(){
    println("the car can hoot")
    }
}
