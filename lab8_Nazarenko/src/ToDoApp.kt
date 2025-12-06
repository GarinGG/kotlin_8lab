package files

import java.io.File

fun main() {
    val file = File("demo.txt")
    println("Создаём или перезаписываем файл...")
    file.writeText(text = "Привет!\n")
    println("Текущее содержимое файла:")
    println(file.readText())

    file.appendText(text = "Это новая строка!\n")
    println("Содержимое файла после добавления:")
    println(file.readText())

    println("Чтение файла построчно:")
    file.readLines().forEachIndexed { index, line ->
        println("${index + 1}: $line")
    }
}