package dev.vitkovska.cassandademo.controller;

import dev.vitkovska.cassandademo.dto.ActivityRequest;
import dev.vitkovska.cassandademo.dto.ActivityResponse;
import dev.vitkovska.cassandademo.service.ActivityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/activities")
@RequiredArgsConstructor
public class ActivityController {

    private final ActivityService activityService;

    @PostMapping
    public ActivityResponse logActivity(@Valid @RequestBody ActivityRequest request) {
        return activityService.logActivity(request);
    }

    @GetMapping("/{userId}")
    public List<ActivityResponse> getActivities(@PathVariable UUID userId) {
        return activityService.getActivities(userId);
    }

    @GetMapping("/{userId}/recent")
    public List<ActivityResponse> getRecentActivities(@PathVariable UUID userId,
                                                      @RequestParam(defaultValue = "10") int limit) {
        return activityService.getRecentActivities(userId, limit);
    }

    @GetMapping("/{userId}/range")
    public List<ActivityResponse> getActivitiesByTimeRange(
            @PathVariable UUID userId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant to) {
        return activityService.getActivities(userId, from, to);
    }
}