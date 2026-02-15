# Transporter Assignment on Lanes

A Spring Boot application that optimally assigns transporters to lanes based on quotes, minimizing total cost while respecting transporter count constraints.

## Prerequisites

- **Java**: JDK 21 or higher
- **Maven**: 3.6 or higher
- **MySQL**: 8.0 or higher
- **Git**: For cloning the repository

## Installation

### 1. Clone the Repository

```bash
git clone <repository-url>
cd transporter_assignment_on_lanes
```

### 2. Configure Database

Create a MySQL database or let the application create it automatically:

```sql
CREATE DATABASE Transporter_Assignment_on_Lanes;
```

Update database credentials in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/Transporter_Assignment_on_Lanes?createDatabaseIfNotExist=true
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. Build the Project

```bash
./mvnw clean install
```

For Windows:

```bash
mvnw.cmd clean install
```

### 4. Run the Application

```bash
./mvnw spring-boot:run
```

For Windows:

```bash
mvnw.cmd spring-boot:run
```

The application will start on `http://localhost:8080`

## API Documentation

### Base URL

```
http://localhost:8080/api/v1/transporters
```

### Endpoints

#### 1. Save Input Data

Stores lanes and transporters with their quotes in the database.

**Endpoint:** `POST /api/v1/transporters/input`

**Request Body:**

```json
{
	"lanes": [
		{
			"origin": "CityA",
			"destination": "CityB"
		},
		{
			"origin": "CityC",
			"destination": "CityD"
		}
	],
	"transporters": [
		{
			"name": "Transporter1",
			"laneQuotes": [
				{
					"laneId": 1,
					"quote": 1500.5
				},
				{
					"laneId": 2,
					"quote": 2000.0
				}
			]
		},
		{
			"name": "Transporter2",
			"laneQuotes": [
				{
					"laneId": 1,
					"quote": 1400.75
				},
				{
					"laneId": 2,
					"quote": 2100.0
				}
			]
		}
	]
}
```

**Response:**

```json
{
	"status": "success",
	"message": "Input data saved successfully."
}
```

**Status Code:** `200 OK`

---

#### 2. Generate Assignment

Generates the optimal transporter assignment for all lanes, minimizing total cost while keeping the number of transporters within the specified limit.

**Endpoint:** `GET /api/v1/transporters/assignment`

**Request Body:**

```json
{
	"maxTransporters": 2
}
```

**Response:**

```json
{
	"status": "success",
	"totalCost": 3500,
	"assignments": [
		{
			"laneId": 1,
			"transporterId": 2
		},
		{
			"laneId": 2,
			"transporterId": 1
		}
	],
	"selectedTransporters": [1, 2]
}
```

**Status Code:** `200 OK`

**Response Fields:**

- `status`: Indicates the success of the operation
- `totalCost`: Total cost of the assignment (sum of all selected quotes)
- `assignments`: List of lane-transporter assignments
  - `laneId`: ID of the lane
  - `transporterId`: ID of the assigned transporter
- `selectedTransporters`: List of transporter IDs used in the assignment

---

## Example Usage

### Step 1: Insert Data

```bash
curl -X POST http://localhost:8080/api/v1/transporters/input \
  -H "Content-Type: application/json" \
  -d '{
    "lanes": [
      {"origin": "Mumbai", "destination": "Delhi"},
      {"origin": "Bangalore", "destination": "Chennai"}
    ],
    "transporters": [
      {
        "name": "FastShip",
        "laneQuotes": [
          {"laneId": 1, "quote": 5000.00},
          {"laneId": 2, "quote": 3000.00}
        ]
      },
      {
        "name": "QuickMove",
        "laneQuotes": [
          {"laneId": 1, "quote": 4800.00},
          {"laneId": 2, "quote": 3200.00}
        ]
      }
    ]
  }'
```

### Step 2: Get Optimal Assignment

```bash
curl -X GET http://localhost:8080/api/v1/transporters/assignment \
  -H "Content-Type: application/json" \
  -d '{
    "maxTransporters": 2
  }'
```

---

## Technologies Used

- **Spring Boot**: 4.0.2
- **Spring Data JPA**: Database operations
- **MySQL**: Database
- **Lombok**: Reduce boilerplate code
- **Maven**: Dependency management

## License

This project is licensed under the terms specified in the LICENSE file.
