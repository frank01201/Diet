package com.diet.agent.factory;

import io.agentscope.core.ReActAgent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 一个会话内可用的全部 Worker Agent。
 * Worker 只产出结构化结果，不直接读写 SessionState。
 */
@Data
@Accessors(fluent = true)
@AllArgsConstructor
public class AgentSet {
    private ReActAgent intent;
    private ReActAgent clarify;
    private ReActAgent recommendResponse;
}