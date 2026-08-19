package ra.demo.config;

import dto.TransferRequest;
import dto.TransferResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;
import service.BankingService;

import java.util.function.Function;

@Configuration
public class ChatClientConfig {

    @Bean
    public ChatMemory chatMemory(){
        return MessageWindowChatMemory.builder()
                .chatMemoryRepository(new InMemoryChatMemoryRepository())
                .maxMessages(20)
                .build();
    }

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder, ChatMemory chatMemory){
        return builder
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .build();
    }

    @Bean("bankTransferTool")
    @Description("Cong cu thuc hien giao dich chuyen khoan ngan hang RikkeiPay dua tren TransferRequest")
    public Function<TransferRequest, TransferResponse> bankTransferTool(BankingService bankingService) {
        return bankingService::executeTransfer;
    }
}