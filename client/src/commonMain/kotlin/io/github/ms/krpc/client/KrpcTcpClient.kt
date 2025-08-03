package io.github.ms.krpc.client

import io.github.ms.krpc.KrpcTcpTransport
import io.ktor.network.selector.SelectorManager
import io.ktor.network.sockets.SocketAddress
import io.ktor.network.sockets.SocketOptions
import io.ktor.network.sockets.aSocket
import kotlinx.rpc.krpc.KrpcConfig
import kotlinx.rpc.krpc.KrpcConfigBuilder
import kotlinx.rpc.krpc.KrpcTransport
import kotlinx.rpc.krpc.client.KrpcClient
import kotlinx.rpc.krpc.rpcClientConfig

class KrpcTcpClient(
    selectorManager: SelectorManager,
    private val address: SocketAddress,
    private val configure: KrpcConfigBuilder.Client.() -> Unit = { },
) : KrpcClient() {
    private val builder = aSocket(selectorManager)

    override suspend fun initializeTransport(): KrpcTransport {
        val socket = builder.tcp().connect(address)
        return KrpcTcpTransport(socket)
    }

    override fun initializeConfig(): KrpcConfig.Client {
        return rpcClientConfig(configure)
    }
}
