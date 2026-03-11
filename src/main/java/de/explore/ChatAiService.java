package de.explore;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;

@RegisterAiService
public interface ChatAiService {

    @SystemMessage("Ты помощник телеграм-бота. Отвечай кратко и по делу, говорить на том же языке что и юзер.") // тут стиль общения
    String chat(@UserMessage String userMessage);
}
