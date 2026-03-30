fun main(){
    // arithematic operators-subtaction,addition,mulpiplication,modulus.division
    // $ is used to call our frunction
    val num1=80
    val num2=20
    val addition:Int=num1+num2
    println("the sum is: $addition")

    val  subtraction:Int=num1-num2
    println("the subt is: $subtraction")

    val product:Int=num1*num2
    println("the mulptiple is: $product")

    val division:Int=num1/num2
    println("the division is: $division")

    val modulus:Int=num2%num1
    println("the modulus is: $modulus")

    val weight=70
    val height=3
    val bmi:Int=weight/height*height
    println("the bmi is: $bmi")


    val principle=10000
    val rate=5
    val time=3
    val simpleintrest:Int=(principle*rate*time)/100
    println("the simpleintrest is: $simpleintrest")



}