package server

import CounterService
import HelloService
import io.github.ms.krpc.server.krpc
import io.ktor.network.selector.*
import io.ktor.network.sockets.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.isActive
import kotlinx.rpc.krpc.serialization.json.json
import kotlinx.rpc.registerService

suspend fun main() {
    val selectorManager = SelectorManager(Dispatchers.IO)
    val address = InetSocketAddress("localhost", 8590)

    val serverSocket = aSocket(selectorManager).tcp().bind(address).krpc {
        serialization {
            json()
        }
    }

    println("Run server...")
    coroutineScope {
        while (isActive) {
            val socket = serverSocket.accept()
            socket.registerService<HelloService> { HelloServiceImpl }
            socket.registerService<CounterService> { CounterServiceImpl() }
        }
    }
}
