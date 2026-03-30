// child inherit propety and functios from the parent
// child class -subclass
// parentclass-superclass
fun main(){
    val obj=Dog()
    obj.eat()
    obj.bark()
}
open class Animal{
    fun eat(){
        println("the animal can eat")
    }

}
class Dog:Animal(){
    fun bark(){
        println("the dog can bark")
    }
}