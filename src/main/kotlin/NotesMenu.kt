import java.util.Scanner

class NotesMenu(
    private val archive: Archive,
    private val scanner: Scanner
) {
    private val menu = Menu("Архив: ${archive.name}", scanner)

    fun start() {

        menu.addMenuItem("Создать заметку") {
            createNote()
        }

        archive.notes.forEach { note ->
            addNoteMenuItem(note)
        }
        menu.start()
    }

    private fun createNote() {

        val name = readNonEmptyInput(
            scanner,
            "Введите название заметки:",
            "Название заметки не может быть пустым!"
        ) ?: return

        val content = readNonEmptyInput(
            scanner,
            "Введите содержимое заметки:",
            "Содержимое заметки не может быть пустым!"
        ) ?: return

        val note = Note(name, content)

        archive.notes.add(note)

        addNoteMenuItem(note)


    }

    private fun addNoteMenuItem(note: Note) {

        menu.addMenuItem(note.name) {
            val noteMenu = NoteMenu(note, scanner)
            noteMenu.start()
        }
    }
}
