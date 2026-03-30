fun main(){
    var marks=48

    when(marks){

        in 0..30->println("below average")
        in 31..50->println("average")
        in 51..70->println("above average")
        in 71..100->println("passed")

            else->println("invalid marks")

    }
    val day=4
    when(day){
        1->println("monday")
        2->println("tue")
        3->println("wed")
        4->println("thur")
        5->println("fri")
        6->println("sat")
        7->println("sun")
    }
}