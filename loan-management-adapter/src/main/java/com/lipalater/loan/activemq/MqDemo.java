package com.lipalater.loan.activemq;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

/**
 * just a demo, can be deleted later
 */
@Slf4j
@Component
public class MqDemo {

  @Resource
  ActiveMqSendUtil activeMqSendUtil;

  @Resource
  ObjectMapper objectMapper;

  public void send() {
    ObjectNode jsonNode = objectMapper.createObjectNode();
    jsonNode.put("id", 5);
    jsonNode.put("name", "test");
    Message message = Message.builder().businessId(123).tag("test").data(jsonNode).build();
    activeMqSendUtil.sendTopicMq(MqTopicEnum.LMS, message);
  }

  @JmsListener(destination = "LMS", containerFactory = "topicListener")
  public void receiveLoansMessage(Message message) {
    log.info("监听到的信息:" + message.toString());

    Integer businessId = message.getBusinessId();
    String tag = message.getTag();

    Integer id = message.getData().get("id").asInt();
    String name = message.getData().get("name").asText();
  }
}
