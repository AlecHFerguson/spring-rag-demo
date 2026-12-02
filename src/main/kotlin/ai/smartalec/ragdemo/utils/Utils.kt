package ai.smartalec.ragdemo.utils

import tools.jackson.databind.ObjectMapper

object Utils {
    val objectMapper by lazy {
        ObjectMapper()
    }
}
