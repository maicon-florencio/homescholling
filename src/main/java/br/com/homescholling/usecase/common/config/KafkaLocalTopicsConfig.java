package br.com.homescholling.usecase.common.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

import java.util.List;

@Configuration
@EnableConfigurationProperties(KafkaLocalTopicsConfig.TopicProperties.class)
@ConditionalOnProperty(name = "app.kafka.auto-create-topics", havingValue = "true")
public class KafkaLocalTopicsConfig {

    @Bean
    org.springframework.kafka.core.KafkaAdmin.NewTopics localTopics(TopicProperties props) {
        NewTopic[] topics = props.definitions().stream()
                .map(def -> TopicBuilder.name(def.name())
                        .partitions(def.partitions())
                        .replicas(def.replicas())
                        .build())
                .toArray(NewTopic[]::new);

        return new org.springframework.kafka.core.KafkaAdmin.NewTopics(topics);
    }

    @ConfigurationProperties(prefix = "app.kafka.topics-local")
    record TopicProperties(List<TopicDefinition> definitions) {
        record TopicDefinition(String name, int partitions, int replicas) {}
    }
}
