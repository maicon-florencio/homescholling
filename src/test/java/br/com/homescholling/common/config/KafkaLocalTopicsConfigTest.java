package br.com.homescholling.common.config;

import br.com.homescholling.common.config.KafkaLocalTopicsConfig.LocalTopicSettings;
import br.com.homescholling.common.config.KafkaLocalTopicsConfig.LocalTopicSettings.TopicSettings;
import java.util.Map;
import org.apache.kafka.clients.admin.NewTopic;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KafkaLocalTopicsConfigTest {

    private final KafkaLocalTopicsConfig config = new KafkaLocalTopicsConfig();

    @Test
    void shouldDeriveNewTopicsFromLogicalTopicNamesUsingDefaults() {
        Map<String, String> topics = Map.of("enrollment-cancelled", "academic.enrollment-cancelled.v1");
        LocalTopicSettings settings = new LocalTopicSettings(new TopicSettings(1, 1), Map.of());

        NewTopic[] newTopics = config.newTopics(topics, settings);

        assertEquals(1, newTopics.length);
        assertEquals("academic.enrollment-cancelled.v1", newTopics[0].name());
        assertEquals(1, newTopics[0].numPartitions());
        assertEquals((short) 1, newTopics[0].replicationFactor());
    }

    @Test
    void shouldApplyPerLogicalKeyOverrideWithoutDuplicatingPhysicalName() {
        Map<String, String> topics = Map.of(
            "enrollment-cancelled", "academic.enrollment-cancelled.v1",
            "another-event", "academic.another-event.v1"
        );
        LocalTopicSettings settings = new LocalTopicSettings(
            new TopicSettings(1, 1),
            Map.of("enrollment-cancelled", new TopicSettings(3, 2))
        );

        NewTopic[] newTopics = config.newTopics(topics, settings);

        Map<String, NewTopic> byName = Map.of(
            newTopics[0].name(), newTopics[0],
            newTopics[1].name(), newTopics[1]
        );
        assertEquals(3, byName.get("academic.enrollment-cancelled.v1").numPartitions());
        assertEquals((short) 2, byName.get("academic.enrollment-cancelled.v1").replicationFactor());
        assertEquals(1, byName.get("academic.another-event.v1").numPartitions());
        assertEquals((short) 1, byName.get("academic.another-event.v1").replicationFactor());
    }

    @Test
    void shouldReturnEmptyNewTopicsWhenNoTopicNamesConfigured() {
        NewTopic[] newTopics = config.newTopics(Map.of(), new LocalTopicSettings(null, null));

        assertEquals(0, newTopics.length);
    }
}
