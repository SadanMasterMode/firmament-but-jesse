

package moe.nea.jesse.events

/**
 * An event that can be fired by a [JesseEventBus].
 *
 * Typically, that event bus is implemented as a companion object
 *
 * ```
 * class SomeEvent : JesseEvent() {
 *     companion object : JesseEventBus<SomeEvent>()
 * }
 * ```
 */
abstract class JesseEvent {
    /**
     * A [JesseEvent] that can be [cancelled]
     */
    abstract class Cancellable : JesseEvent() {
        /**
         * Cancels this is event.
         *
         * @see cancelled
         */
        fun cancel() {
            cancelled = true
        }

        /**
         * Whether this event is cancelled.
         *
         * Cancelled events will bypass handlers unless otherwise specified and will prevent the action that this
         * event was originally fired for.
         */
        var cancelled: Boolean = false
    }
}
