import java.util.Scanner

fun readNonEmptyInput(
    scanner: Scanner,
    prompt: String,
    errorMessage: String
): String? {

    while (true) {
        println(prompt)

        if (!scanner.hasNextLine()) {
            return null
        }
        val input = scanner.nextLine()
        if (input.trim().isEmpty()) {
            println(errorMessage)
            continue
        }
        return input
    }
}
