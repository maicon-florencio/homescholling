package br.com.homescholling.usecase.academic.enrollment.adapter.driven.producer;

import br.com.homescholling.usecase.academic.enrollment.event.EnrollmentCancelledEvent;
import br.com.homescholling.usecase.academic.enrollment.port.out.EnrollmentCancelledEventPublisherOutputPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;

@Component
public class KafkaEnrollmentCancelledPublisher implements EnrollmentCancelledEventPublisherOutputPort {
    private static final Logger log = LoggerFactory.getLogger(KafkaEnrollmentCancelledPublisher.class);

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String topic;

    public KafkaEnrollmentCancelledPublisher(
            KafkaTemplate<String, Object> kafkaTemplate,
            @Value("${app.kafka.topics.enrollment-cancelled}") String topic
    ) {
        this.kafkaTemplate = Objects.requireNonNull(kafkaTemplate);
        this.topic = Objects.requireNonNull(topic);
    }

    @Override
    public void publish(EnrollmentCancelledEvent event) {
        String key = event.aggregateEnrollment().toString();

        CompletableFuture<SendResult<String, Object>> future =
                kafkaTemplate.send(topic, key, event);

        future.whenComplete((result, ex) -> {
            if (ex != null) {
                log.error(
                        "failed to publish EnrollmentCancelledEvent eventId={} aggregateEnrollment={} topic={}",
                        event.eventId(),
                        event.aggregateEnrollment(),
                        topic,
                        ex
                );
                return;
            }
            var metadata = result.getRecordMetadata();
            log.info(
                    "EnrollmentCancelledEvent publish eventId={} topic={} partition={} offset={}",
                    event.eventId(),
                    metadata.topic(),
                    metadata.partition(),
                    metadata.offset()
            );
        });
    }
}
