#set( $D = '$' )
package ${package}.config;

import ${package}.common.constants.CommonConstants;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.support.serializer.JsonSerializer;

import java.util.HashMap;
import java.util.Map;

/**
 * Kafka Producer/Consumer 配置。
 *
 * @author geek
 * @version 1.0.0
 */
@Configuration
@EnableKafka
public class KafkaConfig {

    /** Kafka 集群地址（由 application.yml 的 spring.kafka.bootstrap-servers 提供）。 */
    @Value("${D}{spring.kafka.bootstrap-servers}")
    private String bootstrapServers;

    /**
     * Kafka Producer 工厂。
     *
     * @return Producer 工厂实例
     */
    @Bean
    public ProducerFactory<String, Object> producerFactory() {
        Map<String, Object> configProps = new HashMap<>();
        configProps.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        configProps.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        configProps.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);
        configProps.put(ProducerConfig.ACKS_CONFIG, "all");
        configProps.put(ProducerConfig.RETRIES_CONFIG, CommonConstants.MAX_RETRY_COUNT);
        return new DefaultKafkaProducerFactory<>(configProps);
    }

    /**
     * Kafka 模板。
     *
     * @return KafkaTemplate 实例
     */
    @Bean
    public KafkaTemplate<String, Object> kafkaTemplate() {
        return new KafkaTemplate<>(producerFactory());
    }
}
