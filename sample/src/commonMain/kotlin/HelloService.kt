import kotlinx.rpc.annotations.Rpc

@Rpc
interface HelloService {
    suspend fun hello(name: String): String
}
