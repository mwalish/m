fun main(){
val myObject=Square()
myObject.Area()
myObject.Perimeter()
}
class Square{
    val width=5
    val length=5

    fun Area(){
        val area=width*length
        println("the square of the area is $area")
    }
    fun Perimeter(){
        
        val perimeter=(width+length+width+length)
        println("the perimeter of the square is $perimeter")
    }

}