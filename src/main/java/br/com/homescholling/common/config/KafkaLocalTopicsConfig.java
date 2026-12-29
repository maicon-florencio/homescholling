package br.com.homescholling.common.config;

import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaAdmin;

/**
 * Local-only Kafka topic provisioning.
 *
 * <p>The physical topic names come exclusively from {@code app.kafka.topics}
 * (logical key -&gt; physical name). This configuration derives {@link NewTopic}
 * instances from that map, applying local defaults or optional per-logical-key
 * overrides; no topic name is duplicated here.
 */
@Configuration
@EnableConfigurationProperties(KafkaLocalTopicsConfig.LocalTopicSettings.class)
@ConditionalOnProperty(name = "app.kafka.auto-create-topics", havingValue = "true")
public class KafkaLocalTopicsConfig {

    @Bean
    @ConfigurationProperties(prefix = "app.kafka.topics")
    Map<String, String> kafkaTopicNames() {
        return new LinkedHashMap<>();
    }

    @Bean
    KafkaAdmin.NewTopics localTopics(Map<String, String> kafkaTopicNames, LocalTopicSettings settings) {
        return new KafkaAdmin.NewTopics(newTopics(kafkaTopicNames, settings));
    }

    NewTopic[] newTopics(Map<String, String> kafkaTopicNames, LocalTopicSettings settings) {
        return kafkaTopicNames.entrySet().stream()
                .map(entry -> {
                    String key = entry.getKey();
                    String physicalName = entry.getValue();
                    LocalTopicSettings.TopicSettings override = settings.overrides().getOrDefault(
                        key, settings.defaults()
                    );
                    return TopicBuilder.name(physicalName)
                            .partitions(override.partitions())
                            .replicas(override.replicas())
                            .build();
                })
                .toArray(NewTopic[]::new);
    }

    @ConfigurationProperties(prefix = "app.kafka.topics-local")
    record LocalTopicSettings(TopicSettings defaults, Map<String, TopicSettings> overrides) {
        LocalTopicSettings {
            defaults = defaults != null ? defaults : new TopicSettings(1, 1);
            overrides = overrides == null ? Map.of() : new LinkedHashMap<>(overrides);
        }

        record TopicSettings(int partitions, int replicas) {}
    }
}
