package application.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class MyKafkaListener {
    Random random = new Random();

    @KafkaListener(topics = "my_topic", groupId = "my-consumer-group")
    @RetryableTopic(attempts = "2", backoff = @Backoff(delay = 1000, multiplier = 2.0), dltTopicSuffix = "_dlq")
    public void listen(String message) throws Exception {
        if (random.nextFloat() < 0.7) throw new Exception("Better luck next time!");
        System.out.println("Received Message: " + message);
    }

    @KafkaListener(topics = "my_topic_dlq", groupId = "my-consumer-dlq-group")
    public void listenDLQ(String dlqMessage) {
        System.out.println("Received DLQ message: " + dlqMessage);
    }
}
