# 🌤️ Weather Dashboard (Backend API)

A robust, full-stack REST API built with Spring Boot, providing real-time weather and network condition data. This project was engineered to run efficiently on free-tier cloud infrastructure, featuring a serverless PostgreSQL database, Docker containerization, and JVM memory tuning.

## 🚀 Live Links
- **Frontend:** [Weather Dashboard on Vercel](https://weather-dashboard-pi-plum.vercel.app/)
- **Backend API:** [Live API on Render](https://weatherapp-backend-1t5g.onrender.com/actuator/health)
- **Database:** Serverless PostgreSQL via Neon

## 🛠️ Tech Stack
- **Language:** Java 21
- **Framework:** Spring Boot 3.2
- **Database:** PostgreSQL (Neon)
- **ORM:** Hibernate / Spring Data JPA
- **Containerization:** Docker (Multi-stage build)
- **Deployment:** Render (Free Tier)

## ✨ Key Engineering Highlights
This project goes beyond a standard CRUD app by solving real-world deployment constraints:

1. **Serverless Database Integration:** Migrated from MySQL to Neon (Serverless Postgres) to leverage a generous free tier. Implemented HikariCP connection pool tuning (`keepalive-time`) to prevent connection drops during Neon's auto-suspend periods.
2. **JVM Tuning for Low-Resource Environments:** The Docker container runs on a strict 512MB RAM limit. The JVM entrypoint was tuned using `-XX:MaxRAMPercentage=60` and the `SerialGC` to prevent OutOfMemory (OOM) crashes while maintaining performance.
3. **Multi-Stage Docker Build:** Optimized image size and build time by separating the Maven build phase from the lightweight JRE runtime phase.
4. **Zero-Cost Uptime:** Integrated with UptimeRobot to ping the `/actuator/health` endpoint every 5 minutes, keeping the Render instance awake and the Neon database warm, ensuring instant response times for users.

## 📦 API Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/dashboard?city={city}` | Get current weather & network data |
| `GET` | `/api/hourly?city={city}` | Get hourly forecast |
| `GET` | `/api/forecast?city={city}` | Get 7-day forecast |
| `GET` | `/api/monthly?city={city}` | Get monthly summary |
| `GET` | `/api/health?city={city}` | Custom health check |
| `GET` | `/actuator/health` | Spring Boot Actuator health |

## 🏗️ Local Development Setup

### Prerequisites
- Java 21+
- Maven
- Docker (optional)
- A Neon PostgreSQL database (or any Postgres instance)

### 1. Clone the Repository
```bash
git clone https://github.com/MziwamangwevuNtutu/WeatherApp_Backend.git
cd WeatherApp_Backend
