package com.lipalater.loan.activemq;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.collect.Maps;
import jakarta.annotation.Resource;
import jakarta.jms.Queue;
import jakarta.jms.Topic;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.apache.activemq.ScheduledMessage;
import org.apache.activemq.command.ActiveMQQueue;
import org.apache.activemq.command.ActiveMQTopic;
import org.springframework.jms.core.JmsMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class ActiveMqSendUtil {

  @Resource
  private JmsMessagingTemplate jmsMessagingTemplate;

  @Resource
  private ObjectMapper objectMapper;

  public void sendQueueMq(MqQueueEnum mqQueueEnum, Message message) {
    try {
      Queue queue = new ActiveMQQueue(mqQueueEnum.name());
      jmsMessagingTemplate.convertAndSend(queue, message);
      log.info("sendQueue message success: {} , queue:{}", objectMapper.writeValueAsString(message),
          mqQueueEnum.name());
    } catch (Exception e) {
      log.error("sendQueue error", e);
    }
  }

  public void sendDelayQueueMq(MqQueueEnum mqQueueEnum, Message message, Long deploySeconds) {
    try {
      Queue queue = new ActiveMQQueue(mqQueueEnum.name());
      Map<String, Object> headers = Maps.newHashMap();
      headers.put(ScheduledMessage.AMQ_SCHEDULED_DELAY, deploySeconds * 1000);
      jmsMessagingTemplate.convertAndSend(queue, message, headers);
      log.info("sendDelayQueue message success: {} ,deploySeconds :{} , queue:{}",
          objectMapper.writeValueAsString(message), deploySeconds, mqQueueEnum.name());
    } catch (Exception e) {
      log.error("sendDelayQueue error", e);
    }
  }

  public void sendTopicMq(MqTopicEnum mqTopicEnum, Message message) {
    try {
      Topic topic = new ActiveMQTopic(mqTopicEnum.name());
      jmsMessagingTemplate.convertAndSend(topic, message);
      log.info("sendTopic message success: {} , queue:{}", objectMapper.writeValueAsString(message),
          mqTopicEnum.name());
    } catch (Exception e) {
      log.error("sendTopic error", e);
    }
  }

  public void sendDelayTopicMq(MqTopicEnum mqTopicEnum, Message message, Long deploySeconds) {
    try {
      Topic topic = new ActiveMQTopic(mqTopicEnum.name());
      Map<String, Object> headers = Maps.newHashMap();
      headers.put(ScheduledMessage.AMQ_SCHEDULED_DELAY, deploySeconds * 1000);
      jmsMessagingTemplate.convertAndSend(topic, message, headers);
      log.info("sendDelayTopic message success: {} ,deploySeconds :{} , queue:{}",
          objectMapper.writeValueAsString(message), deploySeconds, mqTopicEnum.name());
    } catch (Exception e) {
      log.error("sendDelayTopic error", e);
      e.printStackTrace();
    }
  }
}
