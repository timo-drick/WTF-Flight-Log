package de.drick.flightlog

import dev.nucleusframework.application.Window
import dev.nucleusframework.application.nucleusApplication

fun main(args: Array<String>) = nucleusApplication(args) {
    Window(
        onCloseRequest = ::exitApplication,
        title = "FlightLog",
    ) {
        App()
    }
}
