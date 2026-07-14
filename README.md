# User Activity Log System using Apache Cassandra

## Features

* Store user activity logs
* Retrieve all activities for a user
* Retrieve recent activities
* Retrieve activities within a time range
* Automatic record expiration using TTL

---

## Start Cassandra

Start Cassandra:

```bash
docker compose up -d
```

Check that Cassandra is running:

```bash
docker ps
```

---

## Initialize Database

Create the keyspace:

```bash
docker exec -it cassandra cqlsh -f /scripts/01_create_keyspace-local.cql
```

Create the table:

```bash
docker exec -it cassandra cqlsh -f /scripts/02_create_tables.cql
```

---

## Run the Application

```bash
./mvnw spring-boot:run
```

or

```bash
mvn spring-boot:run
```

---

## REST API

### Create Activity

**POST**

```
/api/activities
```

Request body:

```json
{
  "userId": "7b8dc1f8-d8e9-4df4-85c3-6f23b2b6f4d4",
  "activityType": "LOGIN"
}
```

---

### Get All Activities

**GET**

```
/api/activities/{userId}
```

Example:

```
GET /api/activities/7b8dc1f8-d8e9-4df4-85c3-6f23b2b6f4d4
```

---

### Get Recent Activities

**GET**

```
/api/activities/{userId}/recent?limit=10
```

---

### Get Activities Within Time Range

**GET**

```
/api/activities/{userId}/range?from=2026-07-01T00:00:00Z&to=2026-07-31T23:59:59Z
```

---
