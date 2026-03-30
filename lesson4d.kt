fun main(){
add(20,30)
subtraction(100,56)
product(25,30)
division(100,25)
modulus(11,20)
simpleintrest(3000,2,5)
bmi(90,7.2)
alpahabets()
}
fun add(num1:Int,num2:Int){
    var sum=num1+num2
    println("the sum is $sum")
}
fun subtraction(num1:Int,num2:Int){
    var sub=num1-num2
    println("the subtraction is $sub")
}
fun product(num1:Int,num2:Int){
    var mul=num1*num2
    println("the multiplication is $mul")
}
fun division(num1:Int,num2:Int){
    var div=num1/num2
    println("the division is $div")
}
fun modulus(num1:Int,num2:Int){
    var mod=num1%num2
    println("the modulus is $mod")
}
fun simpleintrest(principle:Int,rate:Int,time:Int){
    var simp=principle*rate/100*time
    println("the simp intrest is $simp")
}
fun bmi(weight:Int,height:Double){
    var index=weight/height*height
    println("patient bmi is $index")
}
fun alpahabets(){
    for (letters in 'A'..'Z'){
        println("$letters")
    }
}
