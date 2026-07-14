CREATE KEYSPACE IF NOT EXISTS activity_logs
    WITH replication = {
        'class': 'NetworkTopologyStrategy',
        'datacenter1': 3
        };