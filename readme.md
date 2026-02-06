# OLTP to OLAP Data Warehouse using Spring Batch

## 📌 Project Overview
This project demonstrates an end-to-end **ETL pipeline** built using **Java and Spring Batch** to migrate data from an **OLTP MySQL database** to an **OLAP PostgreSQL Data Warehouse**.

The goal is to transform transactional order data into analytical-friendly dimension tables.

---

## 🏗 Architecture
- **Source (OLTP):** MySQL  
- **Target (OLAP):** PostgreSQL  
- **ETL Framework:** Spring Batch  
- **Processing Style:** Batch Processing  

---

## 🔄 Data Flow
1. Read order data from MySQL (OLTP)
2. Transform customer information
3. Load data into PostgreSQL dimension tables

---

## 📊 Tables
### Source
- `orders`

### Target
- `dim_customer`

---

## 🧰 Tech Stack
- Java 21
- Spring Boot
- Spring Batch
- JDBC
- MySQL
- PostgreSQL
- Maven

---

## 🚀 Features
- Multiple DataSource configuration
- Spring Batch Job & Step configuration
- Transaction management
- Restartable batch jobs
- Production-style ETL design

---

## 📌 Learning Outcomes
- Real-world ETL pipeline design
- OLTP vs OLAP data modeling
- Spring Batch internals
- Debugging batch jobs and data issues

---

## ▶ How to Run
```bash
mvn clean install
mvn spring-boot:run

⚠ Note: This project is a learning-focused implementation and can be extended with incremental loading and cloud deployment.
