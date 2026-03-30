fun main(){
// calling class persorn
val myObject=Persorn()
myObject.eat()
myObject.walk()
myObject.sleep()
}

// oop-object oriented programing
//  the way we organise  codes using objects/classes
class Persorn {
    // attributes of persorn object
    var name="joe"
    var age=20

    // behaviours of the persorn object
    fun eat(){
        println("the persorn $name can eat")
    }
    fun walk(){
        println("the person $name can walk well becouse he is $age years old")
    }
    fun sleep(){
        println("$name can sleep")
    }
} 