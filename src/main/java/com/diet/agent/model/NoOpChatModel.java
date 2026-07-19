package com.diet.agent.model;

import io.agentscope.core.message.Msg;
import io.agentscope.core.model.ChatResponse;
import io.agentscope.core.model.GenerateOptions;
import io.agentscope.core.model.Model;
import io.agentscope.core.model.ToolSchema;
import reactor.core.publisher.Flux;

import java.util.List;

/**
 * 无外部 API key 时的启动兜底模型。
 * 仅用于让 Spring 容器完成初始化；一旦真正调用模型，则给出明确错误。
 */
public class NoOpChatModel implements Model {
    private final String modelName;

    public NoOpChatModel(String modelName) {
        this.modelName = modelName;
    }

    @Override
    public Flux<ChatResponse> stream(List<Msg> messages, List<ToolSchema> tools, GenerateOptions options) {
        return Flux.error(new IllegalStateException("agentscope.dashscope.api-key is not configured"));
    }

    @Override
    public String getModelName() {
        return modelName;
    }
}