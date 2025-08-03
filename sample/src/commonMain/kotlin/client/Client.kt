package client

import CounterService
import HelloService
import io.github.ms.krpc.client.KrpcTcpClient
import io.ktor.network.selector.SelectorManager
import io.ktor.network.sockets.InetSocketAddress
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.rpc.krpc.serialization.json.json
import kotlinx.rpc.withService
import kotlin.time.Duration.Companion.seconds

suspend fun main() {
    val selectorManager = SelectorManager(Dispatchers.IO)
    val address = InetSocketAddress("localhost", 8590)

    val client = KrpcTcpClient(selectorManager, address) {
        serialization {
            json()
        }
    }

    val helloService = client.withService<HelloService>()
    println(helloService.hello("Kotlin"))

    val counterService = client.withService<CounterService>()
    coroutineScope {
        launch {
            counterService.updates().collect { event ->
                println("Take update: $event")
            }
        }

        println("Current num: ${counterService.getNum()}")
        repeat(10) { i ->
            println("Update value: ${counterService.publishRandom()}")
            delay(1.seconds)
        }
        println("Num: ${counterService.getNum()}")
    }
    client.close()
}

private suspend fun CounterService.publishRandom(): Int {
    return when (listOf(true, false).random()) {
        true -> plus()
        false -> minus()
    }
}
