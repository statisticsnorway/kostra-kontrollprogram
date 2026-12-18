package no.ssb.kostra.web
import io.kotest.core.spec.style.StringSpec
import io.micronaut.context.ApplicationContext
import io.micronaut.runtime.EmbeddedApplication

class KontrollProgramWebTest : StringSpec({
    "test the server is running" {
        ApplicationContext.run(EmbeddedApplication::class.java).use { application ->
            assert(application.isRunning)
        }
    }
})
