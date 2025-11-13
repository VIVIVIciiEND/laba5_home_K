class Student {
    var name : String = "имя"
    var age: Int = 18
    init {
        println("Создан студент")
    }
    fun introduce(){
        println("Меня зовут $name, мне $age лет" )
    }
    fun haveBirthday(){
        println("лет ${age+1}")
    }

}