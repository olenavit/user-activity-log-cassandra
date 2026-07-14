package dev.vitkovska.cassandademo.mapper;

import dev.vitkovska.cassandademo.dto.ActivityResponse;
import dev.vitkovska.cassandademo.entity.ActivityLog;
import org.springframework.stereotype.Component;

@Component
public class ActivityMapper {

    public ActivityResponse toResponse(ActivityLog activity) {
        return ActivityResponse.builder()
                .userId(activity.getKey().getUserId())
                .activityId(activity.getKey().getActivityId())
                .activityType(activity.getActivityType())
                .activityTime(activity.getKey().getActivityTime())
                .build();
    }

}
