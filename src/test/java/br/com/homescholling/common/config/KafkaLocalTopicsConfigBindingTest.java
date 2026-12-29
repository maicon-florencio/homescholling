package br.com.homescholling.common.config;

import br.com.homescholling.common.config.KafkaLocalTopicsConfig.LocalTopicSettings;
import java.util.Map;
import org.apache.kafka.clients.admin.NewTopic;
import org.junit.jupiter.api.Test;
import org.springframework.boot.context.properties.bind.Bindable;
import org.springframework.boot.context.properties.bind.Binder;
import org.springframework.boot.context.properties.source.MapConfigurationPropertySource;

import static org.junit.jupiter.api.Assertions.*;

class KafkaLocalTopicsConfigBindingTest {

    @Test
    void shouldBindTopicsAndLocalDefaultsFromApplicationYamlStructure() {
        Map<String, Object> props = Map.of(
            "app.kafka.topics.enrollment-cancelled", "academic.enrollment-cancelled.v1",
            "app.kafka.topics-local.defaults.partitions", "1",
            "app.kafka.topics-local.defaults.replicas", "1"
        );
        Binder binder = new Binder(new MapConfigurationPropertySource(props));

        Map<String, String> names = binder.bind("app.kafka.topics", Bindable.mapOf(String.class, String.class))
            .orElseThrow(() -> new AssertionError("app.kafka.topics not bound"));
        LocalTopicSettings settings = binder.bind("app.kafka.topics-local", LocalTopicSettings.class)
            .orElseThrow(() -> new AssertionError("app.kafka.topics-local not bound"));

        NewTopic[] topics = new KafkaLocalTopicsConfig().newTopics(names, settings);
        assertEquals(1, topics.length);
        assertEquals("academic.enrollment-cancelled.v1", topics[0].name());
        assertEquals(1, topics[0].numPartitions());
        assertEquals((short) 1, topics[0].replicationFactor());
    }
}
