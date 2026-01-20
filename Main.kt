//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Student(){
    var name:String=" "
    var age:Int=0
    var number:String=" "
    var blood:String=" "
    var id:Int=0

    fun display()
    {
        println(" name:$name,age:$age,numver:$number,blood:$blood,id:$id")

    }
}
fun main(){
    val hasib=Student()
    hasib.name="hasibul"
    hasib.age=18
    hasib.blood="A+"
    hasib.id=1
    hasib.display()

    val Fahim=Student()
    Fahim.name="Fahim"
     Fahim.age=20
    Fahim.blood="B+"
    Fahim.id=2
    Fahim.display()

}