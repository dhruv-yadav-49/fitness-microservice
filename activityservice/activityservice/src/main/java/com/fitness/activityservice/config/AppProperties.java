package com.fitness.activityservice.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.Data;

@Configuration
@ConfigurationProperties(prefix = "app")
@Data
public class AppProperties {

    private final Rabbitmq rabbitmq = new Rabbitmq();

    @Data
    public static class Rabbitmq {
        private final Exchange exchange = new Exchange();
        private final Queue queue = new Queue();
        private final Routing routing = new Routing();

        @Data
        public static class Exchange {
            private String name;
        }

        @Data
        public static class Queue {
            private String name;
        }

        @Data
        public static class Routing {
            private String key;
        }
    }
}
