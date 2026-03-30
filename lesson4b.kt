fun main(){
addition()
subtraction()
division()
modulus()
product()
simpleintrest()
}

fun addition(){
    val num1=10
    val num2=22
    val add=num1+num2
    println("the sum is $add")
}
fun subtraction(){
    val num1=115
    val num2=86
    val sub=num1-num2
    println("the subtraction is $sub")
}
fun division(){
    val num1=1196
    val num2=6
    val div=num1/num2
    println("the division is $div")
}
fun modulus(){
    val num1=670
    val num2=6700
    val mod=num1%num2
    println("the mudulus is $mod")
}
fun product(){
    val num1=20
    val num2=30
    val mul=num1*num2
    println("the multiplication is $mul")
}
fun simpleintrest(){
    val principle=27000
    val rate=25/100
    val time=5
    val sim= principle*rate*time/100
    println("the intrest is $sim")
}