import java.util.Scanner

class ArchiveMenu {

    private val archives = mutableListOf<Archive>()
    private val scanner = Scanner(System.`in`)
    private val menu = Menu("Список архивов:", scanner)

    fun start() {

        menu.addMenuItem("Создать архив") {
            createArchive()
        }
        menu.start()
    }

    private fun createArchive() {

        val name = readNonEmptyInput(
            scanner,
            "Введите название архива:",
            "Название архива не может быть пустым!"
        ) ?: return

        val archive = Archive(name)
        archives.add(archive)
        menu.addMenuItem(archive.name) {
            val notesMenu = NotesMenu(archive, scanner)
            notesMenu.start()
        }
    }
}
