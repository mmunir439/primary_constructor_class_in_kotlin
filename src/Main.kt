// the constructor is within the class header. This is called the primary constructor.
// constructor automatically called when the object are created.
// init block is the body of the primary constuor.
// mutiple init blocks are allowed
//initializer block
class Student(name: String,age: Int){
    init{
        println("My name is $name")
    }
    init{
        println("my age is $age")
    }
}
fun main(){
    var s1=Student("Muhammad Munir",22);
}