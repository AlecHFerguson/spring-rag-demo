package ai.smartalec.ragdemo.model.exception

const val MISSING_PROMPT_EXCEPTION_MESSAGE = "No prompt provided, please submit a prompt"

class MissingPromptException(
    override val message: String = MISSING_PROMPT_EXCEPTION_MESSAGE,
) : Exception()
