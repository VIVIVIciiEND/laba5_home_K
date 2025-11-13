class GeometryCalculator {
    var a: Int = 0
    var b: Int = 0
    var c: Int = 0
    var radius: Double = 0.0
    fun rectangleInfo(a: Int, b: Int){
        println("прямоугольник $a на $b")
        println("периметр: ${2*(a+b)}")
        println("площадь: ${a*b}")
    }
    fun triangleInfo(a: Int, b: Int, c: Int){
        println("треугольник со сторонами: $a, $b, $c")
        if ((a*a+b*b==c*c)||(a*a+c*c==b*b)||(b*b+c*c==a*a)){
            println("это прямоугольный треугольник!")
        }
        else {
            println("это не прямоугольный треугольник")
        }
        println("периметр: ${a+b+c}")

    }
    fun circleInfo(radius:Double){
        println("окружность с радуисом: $radius")
        println("длина окружности: ${2*Math.PI * radius}")
        println("площадь круга: ${Math.PI*radius*radius}")
    }
}