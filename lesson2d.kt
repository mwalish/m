fun main(){
    val marks=110
    if(marks>=0 && marks<=30){
        println("below average")
    }
    else if (marks >=31 &&  marks<=50){
        println(" average")
    }

    else if (marks >=51 && marks <=71){
        println("above average")
    }
    else if (marks >=71 && marks<=100){
        println("passed")
    }
    else{
        println{"invalid marks"}
    }

}