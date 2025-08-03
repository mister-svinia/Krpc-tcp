package io.github.ms.krpc.server

import io.ktor.network.sockets.ServerSocket
import kotlinx.rpc.krpc.KrpcConfigBuilder

fun ServerSocket.krpc(configure: KrpcConfigBuilder.Server.() -> Unit = { }): KrpcTcpServerSocket {
    return KrpcTcpServerSocket(this, configure)
}
