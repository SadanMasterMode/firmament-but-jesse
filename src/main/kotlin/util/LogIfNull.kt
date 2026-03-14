
package moe.nea.jesse.util


fun runNull(block: () -> Unit): Nothing? {
    block()
    return null
}
