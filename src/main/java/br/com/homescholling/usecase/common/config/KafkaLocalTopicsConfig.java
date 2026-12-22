package br.com.homescholling.usecase.common.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaAdmin;

import java.util.List;

@Configuration
@EnableConfigurationProperties(KafkaLocalTopicsConfig.TopicProperties.class)
@ConditionalOnProperty(name = "app.kafka.auto-create-topics", havingValue = "true")
public class KafkaLocalTopicsConfig {

    @Bean
    KafkaAdmin.NewTopics localTopics(TopicProperties props) {
        List<TopicProperties.TopicDefinition> defs = props.definitions() == null ? List.of() : props.definitions();

        NewTopic[] topics = defs.stream()
                .map(def -> TopicBuilder.name(def.name())
                        .partitions(def.partitions())
                        .replicas(def.replicas())
                        .build())
                .toArray(NewTopic[]::new);

        return new KafkaAdmin.NewTopics(topics);
    }

    @ConfigurationProperties(prefix = "app.kafka.topics-local")
    record TopicProperties(List<TopicDefinition> definitions) {
        TopicProperties {
            definitions = definitions == null ? List.of() : List.copyOf(definitions);
        }

        record TopicDefinition(String name, int partitions, int replicas) {}
    }
}
