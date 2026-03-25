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
    databaseConduit.process(transaction);
    try {
        IncentiveResponse incentive = restTemplate.postForObject(
            "http://localhost:8080/incentive", t, IncentiveResponse.class);
        BigDecimal incAmount = (incentive != null) ? incentive.getAmount() : BigDecimal.ZERO;
        t.setIncentiveAmount(incAmount);
    } catch (Exception e) {
        t.setIncentiveAmount(BigDecimal.ZERO);
    }

}

public class IncentiveResponse {
    private BigDecimal amount;
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
}
