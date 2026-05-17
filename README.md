# 📦 Kafka Playground (KRaft + Docker + Spring Boot Ready)

This project is a learning and development environment for **Apache Kafka in KRaft mode (without ZooKeeper)**, using the official Apache Kafka Docker image. It is prepared for integration with Spring Boot applications and future evolution to Avro + Schema Registry.

---

## 🚀 Current Stack

* Apache Kafka (KRaft mode, no ZooKeeper)
* Docker (single Kafka container)
* PowerShell (Windows)
* Kafka CLI tools inside the container
* Ready for Spring Boot (Gradle + Java)
* Prepared for future Avro integration

---

## 🧱 Current Architecture

```
Spring Boot / External Apps
        ↓
host.docker.internal:9092
        ↓
Kafka (Docker - KRaft mode)
        ↓
Topics (payoutInitiated, etc.)
```

---

## 🐳 Kafka Docker (KRaft mode)

Kafka runs using the official Apache Kafka image:

```powershell
docker run -d --name kafka `
  -p 9092:9092 `
  -p 9093:9093 `
  -e KAFKA_NODE_ID=1 `
  -e KAFKA_PROCESS_ROLES=broker,controller `
  -e KAFKA_CONTROLLER_QUORUM_VOTERS=1@localhost:9093 `
  -e KAFKA_LISTENERS=PLAINTEXT://:9092,CONTROLLER://:9093 `
  -e KAFKA_ADVERTISED_LISTENERS=PLAINTEXT://host.docker.internal:9092 `
  -e KAFKA_CONTROLLER_LISTENER_NAMES=CONTROLLER `
  -e KAFKA_INTER_BROKER_LISTENER_NAME=PLAINTEXT `
  -e KAFKA_LOG_DIRS=/tmp/kraft-combined-logs `
  apache/kafka:latest
```

---

## 🧪 Container Management

### Start Kafka

```powershell
docker start kafka
```

### Stop Kafka

```powershell
docker stop kafka
```

### Logs

```powershell
docker logs -f kafka
```

### Access container

```powershell
docker exec -it kafka bash
```

---

## 📊 Kafka CLI (inside container)

> Inside the container use `/opt/kafka/bin/`

### List topics

```bash
/opt/kafka/bin/kafka-topics.sh --bootstrap-server localhost:9092 --list
```

### Create topic

```bash
/opt/kafka/bin/kafka-topics.sh --bootstrap-server localhost:9092 \
  --create --topic payoutInitiated \
  --partitions 1 \
  --replication-factor 1
```

### Describe topic

```bash
/opt/kafka/bin/kafka-topics.sh --bootstrap-server localhost:9092 \
  --describe --topic payoutInitiated
```

---

## 📤 Producer (manual test)

```bash
/opt/kafka/bin/kafka-console-producer.sh \
  --bootstrap-server localhost:9092 \
  --topic payoutInitiated
```

---

## 📥 Consumer (read messages)

```bash
/opt/kafka/bin/kafka-console-consumer.sh \
  --bootstrap-server localhost:9092 \
  --topic payoutInitiated \
  --from-beginning
```

---

## 🌐 External connection (Spring Boot / apps)

Always use:

```
host.docker.internal:9092
```

---

## 🧠 Current Topics (example)

* `payoutInitiated`

---

## ⚙️ Spring Boot Preparation (Gradle)

The project is ready for integration with:

* Spring Kafka
* Producer / Consumer
* JSON (current state)
* Future migration to Avro

---

## 🚀 Project Roadmap

### ✔️ Current

* Kafka KRaft in Docker
* Basic topics
* Manual CLI producer/consumer
* External connectivity ready

---

### 🔜 Next steps

* Spring Boot integration (Gradle)
* Real Java producer/consumer
* Event DTOs

---

### 🔥 Future (pro stage)

* Avro + Schema Registry
* Event versioning
* Kafka UI dashboard
* Microservices event-driven architecture

---

## 🧠 Important notes

* This setup is **single-node (dev only)**
* KRaft replaces ZooKeeper
* Kafka CLI must be executed inside the container
* Schema Registry will be required for Avro

---

## 👨‍💻 Author

Learning project for Kafka + event-driven architecture + Spring Boot integration.
