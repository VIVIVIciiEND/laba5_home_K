class Weapon {
    val name : String = "Оружие"
    val damage : Int = 10
    val durability : Int = 100
    val type : String = "Обычное"
    fun showInfo(){
        println("$name , $damage , $durability , $type")
    }
    fun use(){
        if (durability <= 0 ){
            println("Оружие сломано!" )
        } else {
            println(durability+ 10)
        }
    }
    fun upgrade(bonus: Int){
        println(damage + bonus)
    }
}