import java.util.Stack

fun main() {
    // First in Last Out aka FILO OR LIFO
    // It returns 1 based indexing rather than 0-based compared to others
    // and it returns that index from back / from top
    // It works like vertical towel
    // push() to add to the top
    // pop() to remove from the top

    // Can be used in scinerios:
    // 1. undo/redo feature in text editors
    // 2. moving back/forward through browser history
    // 3. backtracking algorithms (maze, file directories)
    // 4. calling functions (call stack)

    val stack = Stack<String>()

    stack.push("1")
    stack.push("2")
    stack.push("3")

    println(stack) // 1, 2, 3

    stack.pop()

    println(stack) // 1, 2

    println(stack.peek()) // 2

    println(stack.search("1")) // 2
    // -------- 👇 ----------
    // Why returns 2?
    // stack values - [1, 2] and we are looking for 1 which is usually in lists (0-based indexing) returns 0
    // because its in the first position but this is **stack** not list and its 2 (or 1 in 0-based indexing + lists)
    // is 1 (out of [1, 2]) because it behaves this way its like vertical towel LIFO (last in first out) and
    // if we'd like to get 2 out of our stack it would return 1 (which is 0 in 0-based indexing)
}