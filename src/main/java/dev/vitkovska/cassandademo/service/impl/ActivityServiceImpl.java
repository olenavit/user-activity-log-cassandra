package dev.vitkovska.cassandademo.service.impl;

import dev.vitkovska.cassandademo.dto.ActivityRequest;
import dev.vitkovska.cassandademo.dto.ActivityResponse;
import dev.vitkovska.cassandademo.entity.ActivityKey;
import dev.vitkovska.cassandademo.entity.ActivityLog;
import dev.vitkovska.cassandademo.mapper.ActivityMapper;
import dev.vitkovska.cassandademo.repository.ActivityRepository;
import dev.vitkovska.cassandademo.service.ActivityService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.cassandra.core.CassandraTemplate;
import org.springframework.data.cassandra.core.InsertOptions;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ActivityServiceImpl implements ActivityService {

    private final ActivityRepository repository;
    private final ActivityMapper mapper;
    private final CassandraTemplate cassandraTemplate;

    @Override
    public ActivityResponse logActivity(ActivityRequest request) {
        ActivityKey key = new ActivityKey(request.getUserId(), Instant.now(), UUID.randomUUID());
        ActivityLog activity = new ActivityLog(key, request.getActivityType());

        InsertOptions options = InsertOptions.builder()
                .ttl(30 * 24 * 60 * 60)
                .build();
        cassandraTemplate.insert(activity, options);

        return mapper.toResponse(activity);
    }

    @Override
    public List<ActivityResponse> getActivities(UUID userId) {
        return repository.findByKeyUserId(userId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public List<ActivityResponse> getActivities(UUID userId, Instant from, Instant to) {
        return repository.findByKeyUserIdAndKeyActivityTimeBetween(userId, from, to)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public List<ActivityResponse> getRecentActivities(UUID userId, int limit) {
        return repository.findRecentActivities(userId, limit)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}
