package com.fitness.aiservice.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.Map;

@Data
public class ActivityRequest {
    private String activityId;
    private String userId;
    private String activityType;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Integer caloriesBurned;
    private Map<String,Object> metrics;
}
