import kotlinx.coroutines.flow.Flow
import kotlinx.rpc.annotations.Rpc

@Rpc
interface CounterService {
    fun updates(): Flow<Int>

    suspend fun getNum(): Int

    suspend fun plus(): Int

    suspend fun minus(): Int
}
