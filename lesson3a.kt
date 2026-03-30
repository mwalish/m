fun main(){
    for(number in 1..10){
        println(number)
    }
    println("<<>>")

    for(counter in 20..50){
        println("the counter is $counter")
    }
    println("<<>>")
    // to skip a number
    for (i in 10..50 step 2){
        println("the number is $i")

        println("<<>>")
    }
    for(x in 50..60 step 2){
        println("the counter is $x")
    }
    
    for(numbers in 10 downTo 1){
        println("the number is $numbers")
    }
}