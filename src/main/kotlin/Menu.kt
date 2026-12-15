import java.util.Scanner

class Menu(
    private val title: String,
    private val scanner: Scanner
) {
    private val items = mutableListOf<MenuItem>()

    fun addMenuItem(title: String, action: () -> Unit) {
        val menuItem = MenuItem(title, action)
        items.add(menuItem)
    }

    private fun showMenu() {
        println(title)

        items.forEachIndexed { index, menuItem ->
            println("$index. ${menuItem.title}")
        }
        println("${items.size}. Выход")
    }

    fun start() {

        while (true) {

            showMenu()

            if (!scanner.hasNextLine()) {
                return
            }
            val input = scanner.nextLine().trim().toIntOrNull()

            if (input == null) {
                println("Необходимо ввести число")
                continue
            }

            when (input) {

                in 0 until items.size -> items[input].action()
                items.size -> return
                else -> println("Такого пункта меню не существует!")

            }
        }
    }
}