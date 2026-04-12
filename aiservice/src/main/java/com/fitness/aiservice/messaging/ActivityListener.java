package com.fitness.aiservice.messaging;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import com.fitness.aiservice.dto.ActivityEvent;
import com.fitness.aiservice.model.Recommendation;
import com.fitness.aiservice.service.RecommendationService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@RequiredArgsConstructor
public class ActivityListener {

    private final RecommendationService recommendationService;

    @RabbitListener(queues = "${app.rabbitmq.queue.name}")
    public void handleActivityEvent(ActivityEvent event) {
        log.info("Received activity event: {}", event);

        // Mock AI recommendation logic
        String activityTitle = event.getType().toString().toLowerCase();
        
        Recommendation recommendation = Recommendation.builder()
                .activityId(event.getId())
                .userId(event.getUserId())
                .activityType(event.getType().toString())
                .recommendation("Great job on your " + activityTitle + " session!")
                .improvements("Try to maintain a consistent heart rate next time.")
                .suggestions("Based on your " + event.getDuration() + " min session, consider a 15 min cooldown.")
                .safety("Stay hydrated and listen to your body.")
                .build();

        recommendationService.createRecommendation(recommendation);
        log.info("Saved AI recommendation for activity: {}", event.getId());
    }
}
