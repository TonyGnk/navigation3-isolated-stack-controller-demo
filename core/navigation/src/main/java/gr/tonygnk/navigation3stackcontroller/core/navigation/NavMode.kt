package gr.tonygnk.navigation3stackcontroller.core.navigation

enum class NavMode {
    /** Add to the stack, even if already present. */
    Push,
    /** If the key is already on top, do nothing. */
    SinglePush,
    /** If the key exists, pop everything above it. Otherwise, push. */
    PopToExisting,
    /** If the key exists, move it to the top. Otherwise, push. */
    MoveToTop,
}
