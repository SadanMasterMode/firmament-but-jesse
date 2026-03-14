package moe.nea.jesse.features.misc

import com.mojang.brigadier.arguments.IntegerArgumentType
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds
import moe.nea.jesse.Jesse
import moe.nea.jesse.annotations.Subscribe
import moe.nea.jesse.commands.DurationArgumentType
import moe.nea.jesse.commands.RestArgumentType
import moe.nea.jesse.commands.get
import moe.nea.jesse.commands.thenArgument
import moe.nea.jesse.commands.thenExecute
import moe.nea.jesse.events.CommandEvent
import moe.nea.jesse.events.TickEvent
import moe.nea.jesse.util.CommonSoundEffects
import moe.nea.jesse.util.FirmFormatters
import moe.nea.jesse.util.MC
import moe.nea.jesse.util.MinecraftDispatcher
import moe.nea.jesse.util.TimeMark
import moe.nea.jesse.util.clickCommand
import moe.nea.jesse.util.lime
import moe.nea.jesse.util.red
import moe.nea.jesse.util.tr
import moe.nea.jesse.util.yellow

object TimerFeature {
	data class Timer(
		val start: TimeMark,
		val duration: Duration,
		val message: String,
		val timerId: Int,
	) {
		fun timeLeft() = (duration - start.passedTime()).coerceAtLeast(0.seconds)
		fun isDone() = start.passedTime() >= duration
	}

	// Theoretically for optimal performance this could be a treeset keyed to the end time
	val timers = mutableListOf<Timer>()

	@Subscribe
	fun tick(event: TickEvent) {
		timers.removeAll {
			if (it.isDone()) {
				MC.sendChat(tr("jesse.timer.finished",
				               "The timer you set ${FirmFormatters.formatTimespan(it.duration)} ago just went off: ${it.message}")
					            .yellow())
				Jesse.coroutineScope.launch {
					withContext(MinecraftDispatcher) {
						repeat(5) {
							CommonSoundEffects.playSuccess()
							delay(0.2.seconds)
						}
					}
				}
				true
			} else {
				false
			}
		}
	}

	fun startTimer(duration: Duration, message: String) {
		val timerId = createTimerId++
		timers.add(Timer(TimeMark.now(), duration, message, timerId))
		MC.sendChat(
			tr("jesse.timer.start",
			   "Timer started for $message in ${FirmFormatters.formatTimespan(duration)}.").lime()
				.append(" ")
				.append(
					tr("jesse.timer.cancelbutton",
					   "Click here to cancel the timer."
					).clickCommand("/firm timer clear $timerId").red()
				)
		)
	}

	fun clearTimer(timerId: Int) {
		val timer = timers.indexOfFirst { it.timerId == timerId }
		if (timer < 0) {
			MC.sendChat(tr("jesse.timer.cancel.fail",
			               "Could not cancel that timer. Maybe it was already cancelled?").red())
		} else {
			val timerData = timers[timer]
			timers.removeAt(timer)
			MC.sendChat(tr("jesse.timer.cancel.done",
			               "Cancelled timer ${timerData.message}. It would have been done in ${
				               FirmFormatters.formatTimespan(timerData.timeLeft())
			               }.").lime())
		}
	}

	var createTimerId = 0

	@Subscribe
	fun onCommands(event: CommandEvent.SubCommand) {
		event.subcommand("cleartimer") {
			thenArgument("timerId", IntegerArgumentType.integer(0)) { timerId ->
				thenExecute {
					clearTimer(this[timerId])
				}
			}
			thenExecute {
				timers.map { it.timerId }.forEach {
					clearTimer(it)
				}
			}
		}
		event.subcommand("timer") {
			thenArgument("time", DurationArgumentType) { duration ->
				thenExecute {
					startTimer(this[duration], "no message")
				}
				thenArgument("message", RestArgumentType) { message ->
					thenExecute {
						startTimer(this[duration], this[message])
					}
				}
			}
		}
	}
}
