USE activity_logs;

CREATE TABLE IF NOT EXISTS user_activity
(
    user_id       UUID,
    activity_time TIMESTAMP,
    activity_id   UUID,
    activity_type TEXT,
    PRIMARY KEY ((user_id), activity_time, activity_id)
) WITH CLUSTERING ORDER BY (activity_time DESC);