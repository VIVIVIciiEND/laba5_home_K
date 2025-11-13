class Group {
    var groupName : String ="название группы"
    val students = mutableListOf<Student>()
    init{
        println("Создана группа")
    }
    fun addStudent(student: Student){
        students.add(student)
    }
    fun listStudent(){
        for ( student in students){
            println("Студент ${student.name} добавлен в группу$groupName")
        }
    }
    fun celebrateBirthdays(){
        for(student in students)
        {
            student.haveBirthday()
        }
    }

}