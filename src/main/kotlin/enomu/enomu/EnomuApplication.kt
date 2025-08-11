package enomu.enomu

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class EnomuApplication

fun main(args: Array<String>) {
	runApplication<EnomuApplication>(*args)
}
