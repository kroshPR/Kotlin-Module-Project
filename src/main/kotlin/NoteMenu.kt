import java.util.Scanner

class NoteMenu(
    private val note: Note,
    scanner: Scanner
) {
    private val menu = Menu("Заметка: ${note.name}", scanner)

    fun start() {

        menu.addMenuItem("Посмотреть текст заметки") {
            println(note.content)
        }
        menu.start()
    }
}