package com.lipalater.loan.activemq;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.node.ObjectNode;

/**
 * just a demo, can be deleted later
 */
@Slf4j
@Component
public class MqDemo {

  @Resource
  ActiveMqSendUtil activeMqSendUtil;

  @Resource
  JsonMapper jsonMapper;

  public void send() {
    ObjectNode jsonNode = jsonMapper.createObjectNode();
    jsonNode.put("id", 5);
    jsonNode.put("name", "test");
    Message message = Message.builder().businessId(123L).tag("test").data(jsonNode).build();
    activeMqSendUtil.sendTopicMq(MqTopicEnum.LMS, message);
  }

  @JmsListener(destination = "LMS", containerFactory = "topicListener")
  public void receiveLoansMessage(Message message) {
    log.info("监听到的信息:" + message.toString());

    Long businessId = message.getBusinessId();
    String tag = message.getTag();

    Integer id = message.getData().get("id").asInt();
    String name = message.getData().get("name").stringValue();
  }
}
