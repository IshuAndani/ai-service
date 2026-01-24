package com.fitness.aiservice.messaging.consumer;

import com.fitness.aiservice.dto.ActivityRequest;
import com.fitness.aiservice.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class ActivityMessageListener {
    private final RecommendationService recommendationService;

    @RabbitListener(queues = "${rabbitmq.queue.name}")
    public void processActivity(ActivityRequest activityRequest){
        log.info("Received activity: {}", activityRequest);
        //create AI-gen recommendation for the activity received using gemini-api
        recommendationService.createRecommendation(activityRequest);
    }
}
