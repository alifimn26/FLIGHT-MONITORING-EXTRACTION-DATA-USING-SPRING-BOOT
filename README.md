[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/Run15Dqm)

## Requirements for Group Project

[Read the instruction](https://github.com/STIW3054-A232/class-activity-stiw3054/blob/main/GroupProject.md)

## Group Info:

Leader

1. Matric Number: 294556

   Name: MUHAMMAD ALIF IMAN BIN SANUSI

   Photo:
   ![Pic](https://github.com/user-attachments/assets/15f5ff00-58fa-4340-a0b3-e6125590a1f7)

   Phone Number: 01121020388

2. Matric Number: 294554

   Name: SHAHRAIN RAIMI BIN ZUKI

   Photo:
   ![image](https://github.com/user-attachments/assets/f92c036c-4ee8-474b-9ef8-1e35da3d26df)

   Phone Number: 01125711982

3. Matric Numbe: 294576

   Name: MUHAMMAD AQIL BIN ROSLAN

   Photo:

   ![photo_6228557784954287928_y (5)](https://github.com/user-attachments/assets/c184b811-572b-4230-9a46-a41a3fde2823)

   Phone Number: 0183173712

4. Matric Number: 292161

   Name: SITI NUR LIYANA BINTI ABDUL HALIM

   Photo:

   ![picture](https://github.com/user-attachments/assets/c8528a67-1e21-4785-b2e4-af0c61409b8c)

   Phone Number: 0102949445

5. Matric Number: 291805

   Name: NURSYUHAIDA BINTI SAIPUL-HIZAM

   Photo:

   ![WhatsApp Image 2025-01-26 at 17 31 27_bd2facf9 (1)](https://github.com/user-attachments/assets/38fa25ce-4410-43a3-b970-2fa4f4e795e1)

   Phone Number:0175519943

6. Matric Number : 288503

   Name : NUR IZAH BINTI MUHAMAD NAIM

   Photo :  
    ![formal photo](https://github.com/user-attachments/assets/3896ac95-4045-44b9-b6b2-5c27d3c9a143)

   Phone Number : 0142452633

## Title of your application (a unique title)

FLIGHT REAL-TIME DATA EXTRACTION USING MONITORING SYSTEM SPRING BOOT

## Abstract (in 300 words)

1.  Background

    In the fast-moving digital world of today, real-time data processing has become essential for keeping up the competitive edge of such industries as finance, e-commerce, healthcare, and telecommunications.

2.  Problem Statement (from articles or newspaper or social media)

    However, implementing real-time data processing presents several challenges, including managing high data velocity, ensuring low latency, maintaining data quality and accuracy, achieving scalability, processing complex events, and addressing security and privacy concerns.

3.  Main objective

    The project is mainly aimed at designing and implementing a real-time data extraction monitoring system using Spring Boot, which will be efficient in handling large datasets and capable of providing real-time data extraction from different sources. This will also cater to real-time monitoring of API health and performance by using a Telegram Bot, along with hassle-free deployment using Docker.

4.  Methodology

    The project involves selecting a dataset of over 1000 records, loading it into a MySQL database, and adding date_created and date_updated columns. Using Spring Boot, three APIs will be developed to interact with the data and support efficient paging. The main application will fetch updated data periodically using Spring Batch, processing it every minute and recording extraction times. A Telegram Bot will monitor API status and notify users of issues. All components will be containerized and deployed using Docker for seamless and scalable operation.

5.  Result

    It has handled large sets of data using Spring Boot and Spring Batch, achieving real-time data extraction and minute-by-minute updates. Integration of Telegram Bot ensured API health monitoring, while Docker enabled seamless and scalable deployment.

6.  Conclusion

    This project showcases a formidable solution for real-time data processing and monitoring, hence addressing the challenges of scalability, latency, and reliability, among other potential improvements that might include advanced analytics, machine learning integration, and security features.

## System Architecture (MUST be included in your presentation)

![Architecture Diag 2](https://github.com/user-attachments/assets/7f3a24c9-587e-4d35-abfe-4d5d808b82f9)

## UML Class Diagram

![PROJ UML CLASS DIAGRAM](https://github.com/user-attachments/assets/83d75920-d018-4f2c-aacf-049558092098)

## User manual/guideline for system configuration

### 1. Environment Setup

- Install Docker Desktop
- Install JDK 21
- Install MySQL 8.0
- Configure system environment variables for Java

### 2. Project Configuration

#### 2.1 Application Properties

```properties
# Main Database (flight_db1)
spring.datasource.url=jdbc:mysql://localhost:3306/flight_db1
spring.datasource.username=root
spring.datasource.password=

# Database 2 Configuration
spring.datasource.db2.url=jdbc:mysql://localhost:3307/flight_db2
spring.datasource.db2.username=root
spring.datasource.db2.password=

# Database 3 Configuration
spring.datasource.db3.url=jdbc:mysql://localhost:3308/flight_db3
spring.datasource.db3.username=root
spring.datasource.db3.password=
```

#### 2.2 Telegram Bot Configuration

```properties
# Add your Telegram Bot token in application.properties
telegram.bot.token=7812210996:AAFCS47zGz84NM-zDfkA8Jr1aR0N4kNs47k
telegram.bot.username=threadmastersbot
```

### 3. Docker Configuration

#### 3.1 Docker Images

```bash
# Pull MySQL 8.0 image for databases
docker pull mysql:8.0

# Pull Spring Boot application images
docker pull groupproject-thread-masters-main-app:latest
docker pull groupproject-thread-masters-flight-api3:latest
docker pull groupproject-thread-masters-flight-api2:latest
docker pull groupproject-thread-masters-flight-api1:latest

# Pull Telegram bot image
docker pull alif2603/telegram-bot:1.0.0
```

#### 3.2 Container Setup

```bash
# Start MySQL containers
docker-compose up -d mysql-db1 mysql-db2 mysql-db3

# Verify MySQL containers are running
docker ps | grep mysql

# Start application containers
docker-compose up -d main-app flight-api2 flight-api3
```

#### 3.3 Port Configuration

- Main Application: 8080
- API2: 8081
- API3: 8082
- MySQL DB1: 3306
- MySQL DB2: 3307
- MySQL DB3: 3308

### 4. Database Initialization

- Databases will be automatically created on container startup
- Tables will be created through Hibernate auto-ddl
- Initial data will be loaded through Spring Batch

## User manual/guideline for testing the system

### 1. Database Testing

#### 1.1 Connection Testing

```bash
# Test MySQL connections
mysql -h localhost -P 3306 -u root flight_db1
mysql -h localhost -P 3307 -u root flight_db2
mysql -h localhost -P 3308 -u root flight_db3
```

#### 1.2 Data Verification

```sql
-- Check table structure
DESCRIBE flights;

-- Verify data
SELECT COUNT(*) FROM flights;
SELECT * FROM flights LIMIT 5;
```

### 2. API Testing

#### 2.1 Main Application (Port 8080)

```http
# Test main endpoints
GET http://localhost:8080/api/flights
GET http://localhost:8080/api/flights/1
GET http://localhost:8080/api/flights/carrier/UA

# Test health endpoint
GET http://localhost:8080/api/flights/health
```

#### 2.2 API2 Service (Port 8081)

### Start API 2 using command

```
java "-Dspring.profiles.active=db2" "-Dserver.port=8081" -jar target/groupproject-thread-masters-0.0.1-SNAPSHOT.jar
```

```http
# Test API2 endpoints
GET http://localhost:8081/api/db2/flights
GET http://localhost:8081/api/db2/flights/health
```

#### 2.3 API3 Service (Port 8082)

### Start API 3 using command

```
java "-Dspring.profiles.active=db3" "-Dserver.port=8082" -jar target/groupproject-thread-masters-0.0.1-SNAPSHOT.jar
```

```http
# Test API3 endpoints
GET http://localhost:8082/api/db3/flights
GET http://localhost:8082/api/db3/flights/health
```

### 3. Web Interface Testing

1. Access http://localhost:8080
2. Test search functionality:
   - Search by Flight ID
   - Search by Carrier
   - View all flights
   - View updated flights
3. Test CRUD operations:
   - Create new flight
   - Update existing flight
   - Delete flight
   - View flight details

### 4. Telegram Bot Testing

1. Start bot conversation:
   https://t.me/threadmastersbot

   ```
   Search: @threadmastersbot
   Command: /start
   ```

2. Test bot commands:

   ```
   /status  - Check all API status
   /mainapi  - Check main API status
   /db2api  - Check db2 API status
   /db3api  - Check db3 API status
   ```

3. Verify bot responses:
   - Status updates
   - Error notifications
   - Health reports

### 5. Integration Testing

1. Test data synchronization between databases
2. Verify real-time updates
3. Check batch processing
4. Monitor API response times

### 6. Performance Testing

1. Monitor system resources:

   ```bash
   # Check container resources
   docker stats
   ```

2. Test concurrent requests:
   - Multiple user access
   - Batch processing load
   - API response times

### 7. Error Handling Testing

1. Test system recovery:

   - Stop/Start containers
   - Database connection loss
   - API service failures

2. Verify error messages:
   - API error responses
   - Database connection errors
   - Bot notification errors

## User manual for installing your application on AWS (Bonus 5%)

## Result/Output (Screenshot of the output)

**Web Application**

![Flight Data System - Home - Google Chrome 28_1_2025 10_50_19 PM](https://github.com/user-attachments/assets/4d1d7db4-28de-4c79-8f5a-63517c9c1fe1)
![Flight Data System - Home - Google Chrome 28_1_2025 10_50_52 PM](https://github.com/user-attachments/assets/a59850cb-b083-4732-abd9-ac0069c3a868)
![Screenshot 2025-01-29 000251](https://github.com/user-attachments/assets/9dabbe3d-5dc2-4a0c-89f8-7484637a11fa)
![Screenshot 2025-01-29 000335](https://github.com/user-attachments/assets/68ea302d-3778-442a-89ee-141a6a132486)
![Screenshot 2025-01-29 000521](https://github.com/user-attachments/assets/48316c80-b5f9-4a95-a544-44e752e94007)
![Screenshot 2025-01-29 000538](https://github.com/user-attachments/assets/a4373df7-31cf-48e3-af75-0abab0859019)
![Screenshot 2025-01-29 000556](https://github.com/user-attachments/assets/4ef94bc3-b559-4f52-94ce-9470afb11779)

**Telegram Bot**

![tele1](https://github.com/user-attachments/assets/7edfdafe-3285-4d13-b04a-6045f5c2d622)
![tele2](https://github.com/user-attachments/assets/1c46455d-1c8b-4072-856f-d369c509e852)
![tele6](https://github.com/user-attachments/assets/239b8077-7bdc-4a8a-9fc5-66c247dfef5e)

## References (Not less than 20)

1. Mark, & Mark. (2024, September 27). Real-Time data processing: challenges and solutions. Royal Earn. https://royalearn.org/real-time-data-processing-challenges-and-solutions/?utm_source=chatgpt.com

2. GeeksforGeeks. (2024, August 25). RealTime Data Processing: Challenges and solutions for streaming data. GeeksforGeeks. https://www.geeksforgeeks.org/real-time-data-processing-challenges-and-solutions-for-streaming-data/?utm_source=chatgpt.com

3. Richman, J. (2024, September 25). What is Real-Time Processing (In-depth guide for beginners). Estuary. https://estuary.dev/what-is-real-time-processing/#:~:text=Real%2Dtime%20data%20processing%20refers,the%20most%20recent%20data%20available.

4. T, P. (2024, November 23). Building REST API using Spring Boot: A comprehensive guide. Medium. https://medium.com/@pratik.941/building-rest-api-using-spring-boot-a-comprehensive-guide-3e9b6d7a8951

5. Mahoora00135. (2023, September 26). Flights. Kaggle. https://www.kaggle.com/datasets/mahoora00135/flights

6. GeeksforGeeks. (2025, January 2). Spring boot tutorial - learn spring boot. https://www.geeksforgeeks.org/spring-boot/

7. Thymeleaf. Tutorial: Thymeleaf + Spring. (n.d.). https://www.thymeleaf.org/doc/tutorials/3.0/thymeleafspring.html

8. Spring boot tutorial - javatpoint. www.javatpoint.com. (n.d.). https://www.javatpoint.com/spring-boot-tutorial

9. Johnston, J. (2024, July 9). What is a crud app and how to build one. Budibase. https://budibase.com/blog/crud-app/

10. Understand port mapping in Docker compose. Warp. (n.d.-b). https://www.warp.dev/terminus/docker-compose-port-mapping?gad_source=1&gclid=Cj0KCQiAhbi8BhDIARIsAJLOluejcN46Jx0QchPahKHoblKovaCwImO6nbiJjaTbjd7ZEuVV4EuMmFUaAlhUEALw_wcB

11. Use multiple compose files. Docker Documentation. (2024b, October 1). https://docs.docker.com/compose/how-tos/multiple-compose-files/

12. How to deploy on Remote Docker hosts with Docker-compose. Docker. (2021, April 23). https://www.docker.com/blog/how-to-deploy-on-remote-docker-hosts-with-docker-compose/

13. Use compose in production. Docker Documentation. (2024b, September 19). https://docs.docker.com/compose/how-tos/production/

14. MySQL documentation. MySQL. (n.d.). https://dev.mysql.com/doc/

15. Thymeleaf. (n.d.). https://www.thymeleaf.org/

16. Spring boot3.4.2. Spring Boot. (n.d.). https://spring.io/projects/spring-boot

17. Khullar, A. (2024, March 25). API design patterns and implementation. Medium. https://medium.com/@amitkhullaar/api-design-patterns-and-implementation-386c6b8946f7

18. Spring Boot. Spring Boot :: Spring Boot. (n.d.). https://docs.spring.io/spring-boot/index.html

19. MaybeBots. (n.d.). GitHub - MaybeBots/Bot-Status: A telegram bot that check alive status of telegram bots. GitHub. https://github.com/MaybeBots/Bot-Status

20. Integrate the Statuscake API with the Telegram Bot API - Pipedream. (n.d.). Pipedream. https://pipedream.com/apps/statuscake/integrations/telegram-bot-api

## Youtube Presentation (10%)

https://youtu.be/52j27aeaxHU

## Link for the Dataset

https://www.kaggle.com/datasets/mahoora00135/flights
