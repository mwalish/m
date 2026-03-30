fun main(){
    val point=200
    if (point>=0 && point <=100){
        println("you dont qulify")
    }
    else if(point>=101 && point <=400){
        println("you win a smart phone")
    }
    else if(point>=401 && point <=100){
        println{"you win a laptop"}
    }
     else if(point>=1000){
        println("you win a trip to canada")
     }
    
    else{
        println("the poni input cannot be negative")
    }
}