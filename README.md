📊 Sales & Store Analytics Backend — Spring Boot
A backend service that provides analytical insights for an FMCG-style business, including sales performance, YoY metrics, active stores tracking, and dashboard aggregation. Designed for integration with a dashboard UI (React/Angular/PowerBI-style charts).

🚀 Tech Stack
Layer	Technology
Language	Java 17+
Framework	Spring Boot 3
Database	H2 In-Memory (can switch to MySQL/PostgreSQL)
ORM	Hibernate / Spring Data JPA
Build Tool	Maven
Documentation	Swagger (optional)
🎯 Features
Sales analytics

Total sales by brand / product

Region & category based revenue

Top selling products

Year-over-year growth comparison

Store analytics

Active store count

Active stores by region

Active stores YoY comparison

Dashboard aggregation API

Date-range based filtering

Preloaded sample dataset with H2

🗂️ Project Structure
src/
 └─ main/java/com/example/analytics
     ├─ controller     → REST API endpoints
     ├─ service        → business logic & aggregations
     ├─ repository     → JPA queries
     ├─ dto            → response models for analytics
     ├─ entity         → database models
resources/
 ├─ application.properties
 └─ data.sql          → initial dataset for H2
📌 API Endpoints & cURL Examples
Replace 8080 with your port if changed.

🔹 Total Sales by Brand
GET /api/sales/total-by-brand?from=2024-01-01&to=2024-12-31
curl "http://localhost:8080/api/sales/total-by-brand?from=2024-01-01&to=2024-12-31"
🔹 Total Sales by Product
GET /api/sales/total-by-product?from=2024-01-01&to=2024-12-31
🔹 Top Selling Products (limit = N)
GET /api/sales/top-products?from=2024-01-01&to=2024-12-31&limit=5
🔹 Sales YoY — Category
GET /api/sales/yoy-category?year=2024
curl "http://localhost:8080/api/sales/yoy-category?year=2024"
🔹 Sales by Region
GET /api/sales/total-by-region?from=2024-01-01&to=2024-12-31
🔹 Active Stores Count
GET /api/stores/active-count?from=2024-01-01&to=2024-12-31
🔹 Active Stores YoY
GET /api/stores/active/yoy?year=2024
🔹 Active Stores by Region
GET /api/stores/active/region?from=2024-01-01&to=2024-12-31
curl "http://localhost:8080/api/stores/active/region?from=2024-01-01&to=2024-12-31"
📊 Dashboard Overview (aggregated KPIs)
GET /api/dashboard/overview?year=2024&from=2024-01-01&to=2024-12-31
curl "http://localhost:8080/api/dashboard/overview?year=2024&from=2024-01-01&to=2024-12-31"
📥 Example Dashboard Response (Partial)
{
  "totalSales": 123456.78,
  "activeStores": 85,
  "topProducts": [
    {"key":"Soap - Dove","value":22000.0}
  ],
  "salesByRegion": [
    {"key":"North","value":32000.0}
  ],
  "salesByCategory": [
    {"key":"Hair Care","value":50000.0}
  ],
  "yoyCategory": [
    {"category":"Personal Care","currentYear":50000,"previousYear":45000,"growthPercentage":11.1}
  ],
  "activeStoresByRegion": [
    {"region":"North","activeStores":18}
  ]
}
🧪 Run the Project
1️⃣ Build
mvn clean install
2️⃣ Run
mvn spring-boot:run
3️⃣ Access Application
UI	URL
API Root	http://localhost:8080
H2 Console	http://localhost:8080/h2-console
H2 JDBC URL

jdbc:h2:mem:testdb
🛠️ Switch to MySQL (optional)
application.properties

spring.datasource.url=jdbc:mysql://localhost:3306/analytics
spring.datasource.username=root
spring.datasource.password=yourpass
spring.jpa.hibernate.ddl-auto=update
👤 About This Project (Interview Summary)
Designed a backend analytics engine for FMCG business insights.
It computes regional/category sales, top products, YoY trends, and active store metrics with date-range filters.
The architecture follows layered design using Services for business logic and DTOs for decoupled responses, enabling scalable frontend dashboard development.
