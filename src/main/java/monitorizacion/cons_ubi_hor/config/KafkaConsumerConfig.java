package monitorizacion.cons_ubi_hor.config;

import java.util.HashMap;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import monitorizacion.cons_ubi_hor.model.HorarioActualizado;
import monitorizacion.cons_ubi_hor.model.UbicacionVehiculo;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.support.serializer.JsonDeserializer;
import java.util.Map;

@Configuration
public class KafkaConsumerConfig {
    @Value("${spring.kafka.bootstrap-servers}")
    private String bootstrapServers;

    @Value("${spring.kafka.consumer.group-id}")
    private String groupId;

    private Map<String, Object> baseConsumerProps() {
        Map<String, Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        props.put(ConsumerConfig.GROUP_ID_CONFIG, groupId);
        props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        return props;
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, UbicacionVehiculo> ubicacionesKafkaListenerFactory() {
        JsonDeserializer<UbicacionVehiculo> deserializer = new JsonDeserializer<>(UbicacionVehiculo.class);
        deserializer.setUseTypeHeaders(false);
        deserializer.addTrustedPackages("monitorizacion.cons_ubi_hor.model");

        DefaultKafkaConsumerFactory<String, UbicacionVehiculo> factory =
                new DefaultKafkaConsumerFactory<>(baseConsumerProps(), new StringDeserializer(), deserializer);

        ConcurrentKafkaListenerContainerFactory<String, UbicacionVehiculo> containerFactory =
                new ConcurrentKafkaListenerContainerFactory<>();
        containerFactory.setConsumerFactory(factory);
        return containerFactory;
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, HorarioActualizado> horariosKafkaListenerFactory() {
        JsonDeserializer<HorarioActualizado> deserializer = new JsonDeserializer<>(HorarioActualizado.class);
        deserializer.setUseTypeHeaders(false);
        deserializer.addTrustedPackages("monitorizacion.cons_ubi_hor.model");

        DefaultKafkaConsumerFactory<String, HorarioActualizado> factory =
                new DefaultKafkaConsumerFactory<>(baseConsumerProps(), new StringDeserializer(), deserializer);

        ConcurrentKafkaListenerContainerFactory<String, HorarioActualizado> containerFactory =
                new ConcurrentKafkaListenerContainerFactory<>();
        containerFactory.setConsumerFactory(factory);
        return containerFactory;
    }
}
