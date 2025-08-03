package io.github.ms.krpc.server

import io.github.ms.krpc.KrpcTcpTransport
import io.ktor.network.sockets.ABoundSocket
import io.ktor.network.sockets.AConnectedSocket
import io.ktor.network.sockets.ASocket
import io.ktor.network.sockets.Socket
import kotlinx.coroutines.CoroutineScope
import kotlinx.rpc.krpc.KrpcConfigBuilder
import kotlinx.rpc.krpc.rpcServerConfig
import kotlinx.rpc.krpc.server.KrpcServer

class KrpcTcpSocket internal constructor(
    socket: Socket,
    configure: KrpcConfigBuilder.Server.() -> Unit,
) : KrpcServer(rpcServerConfig(configure), KrpcTcpTransport(socket)),
    ASocket by socket,
    ABoundSocket by socket,
    AConnectedSocket by socket,
    CoroutineScope by socket
