package com.lipalater.loan.activemq;

import com.google.common.collect.Lists;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.apache.activemq.ActiveMQConnectionFactory;
import org.apache.activemq.RedeliveryPolicy;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.annotation.EnableJms;
import org.springframework.jms.config.DefaultJmsListenerContainerFactory;
import org.springframework.jms.config.JmsListenerContainerFactory;
import org.springframework.jms.listener.DefaultMessageListenerContainer;

@Configuration
@Slf4j
@EnableJms
public class ActiveMqConfig {

  @Value("${spring.activemq.user}")
  private String userName;

  @Value("${spring.activemq.password}")
  private String password;

  @Value("${spring.activemq.broker-url}")
  private String brokerUrl;

  @Bean("activeMQConnectionFactory")
  public ActiveMQConnectionFactory connectionFactory() {
    ActiveMQConnectionFactory factory = new ActiveMQConnectionFactory(userName, password,
        brokerUrl);
    List<String> trustedPackages = Lists.newArrayList("org.apache.activemq", "java.lang",
        "com.fasterxml.jackson", "cn.hutool", "com.lipalater.loan");
    factory.setTrustedPackages(trustedPackages);
    // 禁用对所有包的信任
    factory.setTrustAllPackages(false);
    // 设置重发机制
    RedeliveryPolicy redeliveryPolicy = new RedeliveryPolicy();
    //重发次数,默认为6次   这里设置为10次 达到最大重传次数后抛异常。为-1时不限制次数，为0时表示不进行重传。默认值6
    redeliveryPolicy.setMaximumRedeliveries(10);
    //重发时间间隔,默认为1秒 重发延迟时间，当initialRedeliveryDelay=0时不生效，默认1000L
    redeliveryPolicy.setInitialRedeliveryDelay(1000L);

    //是否在每次尝试重新发送失败后,增长这个等待时间
    redeliveryPolicy.setUseExponentialBackOff(true);
    //第一次失败后重新发送之前等待500毫秒,第二次失败再等待500 * 2毫秒,这里的2就是value 重连时间间隔递增，只有值大于1和启用useExponentialBackOff参数时生效。默认5
    redeliveryPolicy.setBackOffMultiplier(2);
    //设置重发最大拖延时间-1 表示没有拖延只有UseExponentialBackOff(true)为true时生效
    redeliveryPolicy.setMaximumRedeliveryDelay(-1);

    //是否避免消息碰撞：设置防止冲突范围的正负百分比，只有启用useCollisionAvoidance参数时才生效。也就是在延迟时间上再加上一个时间波动范围。默认值0.15
    redeliveryPolicy.setUseCollisionAvoidance(false);

    factory.setRedeliveryPolicy(redeliveryPolicy);

    factory.setUseAsyncSend(true);//异步发送持久化消息

    return factory;
  }

  @Bean("queueListener")
  public JmsListenerContainerFactory<DefaultMessageListenerContainer> queueJmsListenerContainerFactory(
      @Qualifier("activeMQConnectionFactory") ActiveMQConnectionFactory connectionFactory) {
    DefaultJmsListenerContainerFactory factory = new DefaultJmsListenerContainerFactory();
    factory.setConnectionFactory(connectionFactory);
    factory.setPubSubDomain(false);//点到点queue
    factory.setSessionTransacted(true);
    factory.setSessionAcknowledgeMode(jakarta.jms.Session.AUTO_ACKNOWLEDGE);
    factory.setErrorHandler(t -> log.error("Error in Queue listener!", t));
    return factory;
  }

  @Bean("topicListener")
  public JmsListenerContainerFactory<DefaultMessageListenerContainer> jmsListenerContainerTopic(
      @Qualifier("activeMQConnectionFactory") ActiveMQConnectionFactory connectionFactory) {
    //设置为发布订阅模式, 默认情况下使用生产消费者方式
    DefaultJmsListenerContainerFactory factory = new DefaultJmsListenerContainerFactory();

    factory.setConnectionFactory(connectionFactory);
    factory.setPubSubDomain(true);
    factory.setSessionTransacted(true);
    factory.setSessionAcknowledgeMode(jakarta.jms.Session.AUTO_ACKNOWLEDGE);
    factory.setErrorHandler(t -> log.error("Error in Topic consumer!", t));
    return factory;
  }
}
