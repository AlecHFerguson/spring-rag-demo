package ai.smartalec.ragdemo.beans

import ai.smartalec.ragdemo.advisor.TopicClassificationGuardAdvisor
import ai.smartalec.ragdemo.appconfig.AppPropertiesLoader
import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor
import org.springframework.ai.chat.memory.ChatMemory
import org.springframework.ai.chat.model.ChatModel
import org.springframework.ai.vectorstore.VectorStore
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class ChatClientConfiguration(
    private val vectorStore: VectorStore,
    private val chatMemory: ChatMemory,
    private val propertiesLoader: AppPropertiesLoader,
) {
    @Bean
    fun chatClient(
        @Qualifier("ollamaChatModel") chatModel: ChatModel,
    ): ChatClient =
        ChatClient
            .builder(chatModel)
            .defaultAdvisors(
                TopicClassificationGuardAdvisor(vectorStore = vectorStore, similarityThreshold = propertiesLoader.similarityThreshold),
                MessageChatMemoryAdvisor.builder(chatMemory).order(10).build(),
            ).build()
}
