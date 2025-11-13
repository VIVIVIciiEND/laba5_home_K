//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    //задание 1
    val weapon = Weapon()
    weapon.showInfo()
    weapon.use()
    weapon.upgrade(10)
    //задание 2
    var student = Student()
    student.name="Динара"
    student.age=18
    student.introduce()
    student.haveBirthday()
    //задание 3
    var student2 = Student()
    student2.name="Диана"
    student2.age=18
    var group = Group()
    group.groupName="ИСП-232"
    group.addStudent(student)
    group.addStudent(student2)
    group.listStudent()
    group.celebrateBirthdays()
    //задание 4
    val geom = GeometryCalculator()
    geom.rectangleInfo(4,5)
    geom.circleInfo(5.0)
    geom.triangleInfo(3,4,5)
}