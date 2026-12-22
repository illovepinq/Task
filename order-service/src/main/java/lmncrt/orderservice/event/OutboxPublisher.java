package lmncrt.orderservice.event;

import lmncrt.orderservice.entity.OutboxEntity;
import lmncrt.orderservice.repository.OutboxRepository;
import lmncrt.orderservice.service.OutboxClaimService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Component
@Slf4j
@AllArgsConstructor
public class OutboxPublisher {

    private final OutboxRepository outboxRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final OutboxClaimService outboxClaimService;

    @Scheduled(fixedDelay = 1000)
    public void publishBatch() {
        var listOutboxEntities = outboxClaimService.claimBatch();

        for  (OutboxEntity outboxEntity : listOutboxEntities) {

            try {
                CompletableFuture<SendResult<String, String>> send = kafkaTemplate.send(
                        "orders.events",
                        outboxEntity.getOrderId().toString(),
                        outboxEntity.getPayload()
                );

                send.whenComplete(
                        (res, ex) -> {
                            if (ex != null) {
                                log.error("Неуспешная отправка сообщения", ex);
                            } else {
                                log.info("Сообщение отправлено");
                            }
                        });

            } catch (RuntimeException e) {
                log.error("{}: id = {}", e.getClass(), outboxEntity.getEventId(), e);
                return;
            }
        }
    }

}
