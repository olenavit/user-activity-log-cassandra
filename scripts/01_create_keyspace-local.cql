CREATE KEYSPACE IF NOT EXISTS activity_logs
    WITH replication = {
        'class': 'SimpleStrategy',
        'replication_factor': 1
        };