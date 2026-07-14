package dev.vitkovska.cassandademo.service;

import dev.vitkovska.cassandademo.dto.ActivityRequest;
import dev.vitkovska.cassandademo.dto.ActivityResponse;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface ActivityService {

    ActivityResponse logActivity(ActivityRequest request);

    List<ActivityResponse> getActivities(UUID userId);

    List<ActivityResponse> getActivities(UUID userId, Instant from, Instant to);

    List<ActivityResponse> getRecentActivities(UUID userId, int limit);
}
