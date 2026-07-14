package dev.vitkovska.cassandademo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.cassandra.core.mapping.Column;
import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.Table;

@Table("user_activity")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActivityLog {

    @PrimaryKey
    private ActivityKey key;

    @Column("activity_type")
    private String activityType;
}