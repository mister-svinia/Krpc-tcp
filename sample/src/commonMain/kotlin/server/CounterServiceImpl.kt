package server

import CounterService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class CounterServiceImpl : CounterService {
    private val flow = MutableSharedFlow<Int>()
    private val mutex = Mutex()

    private var counter = 0

    override fun updates(): Flow<Int> {
        return flow
    }

    override suspend fun getNum(): Int {
        mutex.withLock {
            return counter
        }
    }

    override suspend fun plus(): Int {
        mutex.withLock {
            val newValue = counter + 1
            flow.emit(newValue)
            counter = newValue
            return newValue
        }
    }

    override suspend fun minus(): Int {
        mutex.withLock {
            val newValue = counter - 1
            flow.emit(newValue)
            counter = newValue
            return newValue
        }
    }
}
