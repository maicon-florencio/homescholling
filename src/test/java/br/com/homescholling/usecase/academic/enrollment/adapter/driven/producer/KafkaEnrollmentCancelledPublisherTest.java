package br.com.homescholling.usecase.academic.enrollment.adapter.driven.producer;

import br.com.homescholling.usecase.academic.enrollment.event.EnrollmentCancelledEvent;
import java.time.Instant;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.apache.kafka.common.TopicPartition;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class KafkaEnrollmentCancelledPublisherTest {

    private static final String TOPIC = "academic.enrollment-cancelled.v1";

    @Mock
    private KafkaTemplate<String, Object> kafkaTemplate;

    private KafkaEnrollmentCancelledPublisher publisher() {
        return new KafkaEnrollmentCancelledPublisher(kafkaTemplate, TOPIC);
    }

    private EnrollmentCancelledEvent newEvent() {
        return new EnrollmentCancelledEvent(
            UUID.randomUUID(),
            UUID.randomUUID(),
            UUID.randomUUID(),
            "student transferred",
            Instant.now()
        );
    }

    @Test
    void shouldPublishEventWithAggregateEnrollmentAsKey() {
        EnrollmentCancelledEvent event = newEvent();
        String expectedKey = event.aggregateEnrollment().toString();
        CompletableFuture<SendResult<String, Object>> future = new CompletableFuture<>();

        when(kafkaTemplate.send(TOPIC, expectedKey, event)).thenReturn(future);

        publisher().publish(event);

        verify(kafkaTemplate).send(TOPIC, expectedKey, event);
        verifyNoMoreInteractions(kafkaTemplate);
    }

    @Test
    void shouldNotThrowWhenSendFails() {
        EnrollmentCancelledEvent event = newEvent();
        CompletableFuture<SendResult<String, Object>> future = new CompletableFuture<>();
        future.completeExceptionally(new RuntimeException("broker unavailable"));

        when(kafkaTemplate.send(TOPIC, event.aggregateEnrollment().toString(), event)).thenReturn(future);

        assertDoesNotThrow(() -> publisher().publish(event));
        verify(kafkaTemplate).send(TOPIC, event.aggregateEnrollment().toString(), event);
    }

    @Test
    void shouldNotThrowWhenSendSucceeds() {
        EnrollmentCancelledEvent event = newEvent();
        RecordMetadata metadata = new RecordMetadata(
            new TopicPartition(TOPIC, 0), 0L, 0, 0L, 0, 0
        );
        @SuppressWarnings("unchecked")
        SendResult<String, Object> sendResult = mock(SendResult.class);
        when(sendResult.getRecordMetadata()).thenReturn(metadata);

        CompletableFuture<SendResult<String, Object>> future = CompletableFuture.completedFuture(sendResult);
        when(kafkaTemplate.send(eq(TOPIC), eq(event.aggregateEnrollment().toString()), eq(event)))
            .thenReturn(future);

        assertDoesNotThrow(() -> publisher().publish(event));
        verify(kafkaTemplate).send(TOPIC, event.aggregateEnrollment().toString(), event);
    }

    @Test
    void shouldThrowWhenKafkaTemplateIsNull() {
        NullPointerException exception = assertThrows(NullPointerException.class,
            () -> new KafkaEnrollmentCancelledPublisher(null, TOPIC));

        assertNull(exception.getMessage());
        verifyNoInteractions(kafkaTemplate);
    }

    @Test
    void shouldThrowWhenTopicIsNull() {
        NullPointerException exception = assertThrows(NullPointerException.class,
            () -> new KafkaEnrollmentCancelledPublisher(kafkaTemplate, null));

        assertNull(exception.getMessage());
        verifyNoInteractions(kafkaTemplate);
    }
}
