package application.controller;

import application.producer.KafkaMessageProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class MessageController {
    @Autowired
    private KafkaMessageProducer producer;

    @PostMapping("/send")
    public ResponseEntity<String> sendMessageToKafka(@RequestParam(value = "topic", defaultValue = "my_topic") String topic,
                                     @RequestParam(value = "key", defaultValue = "my_key") String key,
                                     @RequestParam(value = "message", defaultValue = "Hello world!") String message) {
        producer.sendMessage(topic, key, message);
        return ResponseEntity.ok(message);
    }
}
