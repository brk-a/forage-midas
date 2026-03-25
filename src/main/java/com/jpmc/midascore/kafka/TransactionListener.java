package com.jpmc.midascore.kafka;

import com.jpmc.midascore.foundation.Transaction;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class TransactionListener {

    @KafkaListener(topics = "#{@general.kafka-topic}", groupId = "midas")
    public void handleTransaction(Transaction transaction) {
        log.info("Received transaction: {}", transaction);
        // No processing needed yet
    }
}

@Autowired
private DatabaseConduit databaseConduit;

@KafkaListener(...)
public void handleTransaction(Transaction transaction) {
    databaseConduit.process(transaction);  // Injects validation, balance check, persist if valid
}
