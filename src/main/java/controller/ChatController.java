package controller;

import dto.TransferRequest;
import dto.TransferResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.function.Function;

@RestController
@RequestMapping("/api/v1/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatClient chatClient;
    private final Function<TransferRequest, TransferResponse> bankTransferTool;

    @PostMapping
    public String chat(@RequestParam String userMessage,
                       @RequestParam String conversationId){
        return chatClient.prompt()
                .system("""
                        Ban la tro ly RikkeiPay Assistant ho tro chuyen khoan:
                        
                        1. Thu thap thong tin tu nguoi dung: ID nguon, STK nhan, ma ngan hang, so tien, noi dung.
                        2. Su dung tool bankTransferTool de xu ly giao dich.
                        
                        Ket qua tra ve:
                        Ma giao dich: ...
                        Trang thai: ...
                        Thong bao: ...
                        """)
                .user(userMessage)
                .advisors(advisorSpec -> advisorSpec.param("chat_memory_conversation_id", conversationId))
                .tools(bankTransferTool)
                .call()
                .content();
    }
}