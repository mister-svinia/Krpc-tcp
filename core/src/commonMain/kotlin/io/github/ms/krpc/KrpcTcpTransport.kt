package io.github.ms.krpc

import io.ktor.network.sockets.Socket
import io.ktor.network.sockets.openReadChannel
import io.ktor.network.sockets.openWriteChannel
import io.ktor.utils.io.readByteArray
import io.ktor.utils.io.readFully
import io.ktor.utils.io.readInt
import io.ktor.utils.io.writeFully
import io.ktor.utils.io.writeInt
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.rpc.krpc.KrpcTransport
import kotlinx.rpc.krpc.KrpcTransportMessage
import kotlin.coroutines.CoroutineContext

class KrpcTcpTransport(
    private val socket: Socket,
) : KrpcTransport {
    override val coroutineContext: CoroutineContext
        get() = socket.coroutineContext

    private val readMutex = Mutex()
    private val writeMutex = Mutex()

    private val readChannel = socket.openReadChannel()
    private val writeChannel = socket.openWriteChannel()

    override suspend fun send(message: KrpcTransportMessage) {
        writeMutex.withLock {
            when (message) {
                is KrpcTransportMessage.BinaryMessage -> {
                    writeChannel.writeInt(message.value.size)
                    writeChannel.writeFully(message.value)
                }

                is KrpcTransportMessage.StringMessage -> {
                    val encodedString = message.value.encodeToByteArray()
                    writeChannel.writeInt(-encodedString.size)
                    writeChannel.writeFully(encodedString)
                }
            }
            writeChannel.flush()
        }
    }

    override suspend fun receive(): KrpcTransportMessage {
        return readMutex.withLock {
            val messageLength = readChannel.readInt()
            if (messageLength < 0) {
                val data = readChannel.readByteArray(-messageLength)
                KrpcTransportMessage.StringMessage(data.decodeToString())
            } else {
                val array = ByteArray(messageLength)
                readChannel.readFully(array)
                KrpcTransportMessage.BinaryMessage(array)
            }
        }
    }
}
