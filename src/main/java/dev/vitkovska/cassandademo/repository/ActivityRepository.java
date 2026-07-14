package dev.vitkovska.cassandademo.repository;

import dev.vitkovska.cassandademo.entity.ActivityKey;
import dev.vitkovska.cassandademo.entity.ActivityLog;
import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.data.cassandra.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Repository
public interface ActivityRepository extends CassandraRepository<ActivityLog, ActivityKey> {

    List<ActivityLog> findByKeyUserId(UUID userId);

    List<ActivityLog> findByKeyUserIdAndKeyActivityTimeBetween(UUID userId, Instant from, Instant to);

    @Query("""
                SELECT *
                FROM user_activity
                WHERE user_id = ?0
                LIMIT ?1
            """)
    List<ActivityLog> findRecentActivities(UUID userId, int limit);
}
