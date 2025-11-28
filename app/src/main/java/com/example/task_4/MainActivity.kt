package com.example.task_4


import java.lang.Thread.sleep
import java.util.Queue
import java.util.concurrent.ArrayBlockingQueue
import java.util.concurrent.BlockingQueue



//class Consumer(val q: MutableList<Int>): Thread() {
//
//    @Volatile
//    private var handler: Handler? = null
//
//    private val handlerReadyLatch = CountDownLatch(1)
//
//    override fun run() {
//
//        Looper.prepare()
//
//        handler = Handler(Looper.myLooper()!!) {
//
//            println("Consumer removed ${q.removeAt(0)}")
//            true
//        }
//
//        handlerReadyLatch.countDown()
//
//        Looper.loop()
//    }
//
//    fun getHandler() : Handler{
//        handlerReadyLatch.await()
//        return handler!!
//    }
//}
//
//class Producer(val q: MutableList<Int>, val handler: Handler): Thread() {
//
//    companion object{
//        var id: Int = 0
//    }
//
//
//    override fun run(){
//
//        while (true) {
//            if (q.size < 5) {
//                q.add(Producer.id++)
//                println("Producer added ${Producer.id - 1}")
//                sleep((Producer.id % 5 * 100).toLong())
//                handler.post{"New arrival"}
//            } else {
//                println("Queue is full")
//                sleep(200)
//            }
//        }
//    }
//}
//
//
fun main(){

    val q: BlockingQueue<Int> = ArrayBlockingQueue(5)

    val consumer = Thread{
        while (true){
            println("Consumer: ${q.take()} now $q")
            sleep(400)
        }

    }

    val producer = Thread {
        var id = 0;
        while (true) {
            q.put(id++)
            println("Producer: ${id-1} now $q")
            sleep((id % 5 * 100).toLong())

        }
    }


    producer.start()
    consumer.start()

}




