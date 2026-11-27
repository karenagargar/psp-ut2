package main.kotlin.es.dam.psp.ut2.descargas

import kotlin.concurrent.thread

fun main(){
    val descargas = listOf(
        Descarga("fotos",10),
        Descarga("video",25),
        Descarga("música",800),
        )
    descargas.forEach { println("${it.name}: ${it.state}")}

    val inicio= System.currentTimeMillis()

    descargas.forEach { it.start()  }
    println("Descargas lanzadas: ${descargas.size}")

    Thread.sleep(200)
    descargas.forEach { println("${it.name}: ${it.state}")}

    thread(isDaemon = true, name = "usuario"){ //isDaemon, se muere si no queda alguno
/*        Thread.sleep(3000)
        descargas[2].interrupt()*/
        while (true){
            val linea = readlnOrNull() ?: break
            val numero = linea.trim().toIntOrNull()
            if(numero != null && numero in 0 until descargas.size) {
                descargas[numero].interrupt()
            }
        }

    }


    //mientras alguno este vivo ejecuto lo de dentro, es decir,
    //hasta que no hayan acabado todos no va a continuar el programa gracias al while
    while (descargas.any { it.isAlive }){
        Thread.sleep(500)
        print(descargas.joinToString(" | "){"${it.name} ${it.porcentaje}% ${it.state}"})
    }


    //Con join los juntamos para esperarlos juntos y que no pase de esa linea hasta que pasen juntos pq han terminado
    //descargas.forEach { it.join()  }
    println("Descargas terminadas en : ${System.currentTimeMillis()-inicio} ms")

}