package io.github.ms.krpc.server

import io.ktor.network.sockets.ABoundSocket
import io.ktor.network.sockets.ASocket
import io.ktor.network.sockets.Acceptable
import io.ktor.network.sockets.ServerSocket
import kotlinx.rpc.krpc.KrpcConfigBuilder

class KrpcTcpServerSocket internal constructor(
    private val serverSocket: ServerSocket,
    private val configure: KrpcConfigBuilder.Server.() -> Unit,
) : ASocket by serverSocket, ABoundSocket by serverSocket, Acceptable<KrpcTcpSocket> {
    override suspend fun accept(): KrpcTcpSocket {
        return KrpcTcpSocket(serverSocket.accept(), configure)
    }
}
