package com.hilaleyn.vocabulary_api.rabbitmq;

import com.hilaleyn.vocabulary_api.config.RabbitMQConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class NotificationListener {
    @RabbitListener(queues = RabbitMQConfig.QUEUE_NAME)

    public void listenNotification(String notification){
        log.info("Notification successfully:{}", notification); //{}
    }
}
