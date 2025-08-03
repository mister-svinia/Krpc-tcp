package server

import HelloService

object HelloServiceImpl : HelloService {
    override suspend fun hello(name: String): String {
        return "Hello, $name!"
    }
}
