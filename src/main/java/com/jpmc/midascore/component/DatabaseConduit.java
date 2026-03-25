package com.jpmc.midascore.component;

import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.repository.UserRepository;
import org.springframework.stereotype.Component;

@Component
public class DatabaseConduit {
    private final UserRepository userRepository;

    public DatabaseConduit(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void save(UserRecord userRecord) {
        userRepository.save(userRecord);
    }

    @Transactional
    public void process(Transaction t) {
        UserRecord sender = userRepository.findById(t.getSenderId()).orElse(null);
        UserRecord recipient = userRepository.findById(t.getRecipientId()).orElse(null);
        if (sender == null || recipient == null || sender.getBalance().getAmount().compareTo(t.getAmount()) < 0) {
            return;  // Discard invalid
        }
        TransactionRecord record = new TransactionRecord(t, sender, recipient);
        sender.getBalance().subtract(t.getAmount());
        recipient.getBalance().add(t.getAmount());
        userRepository.save(sender);
        userRepository.save(recipient);
        // Assume TransactionRecord repo if needed, but balances via UserRecord
    }

}
