// using if statement or when statement create a program to find if a given year is leap year or not
fun main(){
    val year=2024
    if(year%4==0){
        println("leap year")
    }

    val year=2024
    when(year%4){
       0-> println("leap")
    }
      else ->println("not leap")
}

// using  idf statment check if a given number is odd or even