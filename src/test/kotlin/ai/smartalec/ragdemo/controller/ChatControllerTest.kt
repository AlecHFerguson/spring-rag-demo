package ai.smartalec.ragdemo.controller

import ai.smartalec.ragdemo.model.dto.ChatRequest
import ai.smartalec.ragdemo.model.dto.ChatResponse
import ai.smartalec.ragdemo.utils.Utils.objectMapper
import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.Test
import org.mockito.Mockito
import org.springframework.ai.chat.client.ChatClient
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest
import org.springframework.http.MediaType.APPLICATION_JSON
import org.springframework.test.context.bean.override.mockito.MockitoBean
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.post
import java.util.function.Consumer

private const val CONVERSATION_ID = "CosmicGirl"
private const val LLM_RESPONSE = "Not sure, you can probably just figure it out."

@WebMvcTest(controllers = [ChatController::class])
class ChatControllerTest {
    @Autowired
    private lateinit var mockMvc: MockMvc

    @MockitoBean
    private lateinit var chatClient: ChatClient

    @Test
    internal fun testRequest() {
        mockChatClient()

        val request = ChatRequest(message = "What is that beautiful house?", conversationId = CONVERSATION_ID)
        val expectedResponse = ChatResponse(message = LLM_RESPONSE, conversationId = CONVERSATION_ID)

        mockMvc
            .post("/chat") {
                contentType = APPLICATION_JSON
                content = objectMapper.writeValueAsString(request)
            }.andExpect {
                status { isOk() }
                content {
                    contentType(APPLICATION_JSON)
                    string(expectedContent = objectMapper.writeValueAsString(expectedResponse))
                }
            }
    }

    private fun mockChatClient() {
        val mockPrompt = mockk<ChatClient.ChatClientRequestSpec>()
        every { mockPrompt.advisors(any<Consumer<ChatClient.AdvisorSpec>>()) } returns mockPrompt
        every { mockPrompt.user(any<String>()) } returns mockPrompt

        val mockResponse = mockk<ChatClient.CallResponseSpec>()
        every { mockResponse.content() } returns LLM_RESPONSE
        every { mockPrompt.call() } returns mockResponse
        Mockito.`when`(chatClient.prompt()).thenReturn(mockPrompt)
    }
}
