package com.fitness.aiservice.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.Map;

@Data
public class ActivityRequest {
    private String id;
    private String userId;
    private String activityType;
    private Integer duration;
    private Integer caloriesBurned;
    private Map<String,Object> metrics;
}
