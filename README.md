SmartCampus JAX-RS REST API
5COSCO22C
Client Server Architecture Coursework

SmartCampus is a Maven based Java EE web application.
This provides RESTful HTTP API for managing campus rooms and IoT sensors.

Built using Jersey 2.48 - JAX-RS reference implementation

System have three core resources

Rooms
Sensors
Sensor Readings

There is no any usage of database applications. Data persists through requests using HashMap data structure DAO implementation.

The working layers follows as below

Resources -> Services -> DAO

1. API Design Overview

Project structure

com.csa.smartcampus - Include the application implemented layer/the access point class
com.csa.smartcampus.models - All core entity classes
com.csa.smartcampus.resources - All resource files which accept the http requests and provide responses
com.csa.smartcampus.exceptions - All custom exception mappings
com.csa.smartcampus.filter - Include the common request, response logging handler
com.csa.smartcampus.dao - Include the general dao class which provide common shared methods among core entities using generics and  Data structure database which include HashMaps to store instances
com.csa.smartcampus.services - Include all business logics in handling http requests and responses

2. Build Instructions

Prerequisites

Java 8 (JDK 1.8)
Apache Maven 3
Apache Tomcat 9.x (Servlet Container)
NetBeans IDE (Recommended)

Step by step setup

1. Clone the repository
2. Open the project in netbeans
3. Configure Tomcat - Go to services tab. Right click Servers and Add Server. Select Apache Tomcat and point to your local Tomcat installation directory. Provide credentials. After finishing right click on the tomcat and start the server.
4. Build the project - Right click on the project very root and select Clean and Build to download dependencies and .war file.
5. Run the Server - Right click the project as in the step 4 and select Run. Application will deploy to Tomcat, at http://localhost:8080/SmartCampus

The index entry point is - http://localhost:8080/SmartCampus/api/v1

3. Sample curl commands

1. Discover API
curl -X GET http://localhost:8080/SmartCampus/api/v1/

2. List all rooms
curl -X GET http://localhost:8080/SmartCampus/api/v1/rooms

3. Create new room
curl -X POST http://localhost:8080/SmartCampus/api/v1/rooms \
-H "Content-Type: application/json" \
-d '{"id": "5", "name": "6LA", "capacity": 10}'

4. Register new sensor to room
curl -X POST http://localhost:8080/SmartCampus/api/v1/sensors \
-H "Content-Type: application/json" \
-d '{"id": "1", "type": "CO2", "roomId": "5", "status": "ACTIVE"}'


4. Conceptual Coursework Report

1.Part 1

Question 1.1

The default lifecycle of the resource class which uses JAX-RS runtime is only valid for that request. Every time a request happens, new instance will be made, but after the response is given, the instance will go into the garbage collection. Because of this, we can't declare the storing data structure in the resource class. This implementation follows DAO (Data Access Object) pattern. A static data structure as a database is implemented to persist data between requests.

Question 1.2

• Self-describing API
This allows developers to find API endpoints easily. Developers don't need to go through documentation to find the relevant API pathways.

• Prevents breaking the client.
If the server changes the API endpoints, the client application will be broken. Using this will dynamically choose the changed API endpoints. This allows the server to change its paths without breaking the client application.

2.Part 2

Question 2.1

• Returning only IDs.
Returning only IDs will reduce the payload size. This is a good implication if the client just needs an overview. Fetching more details, take more HTTP request rounds. When multiple people are concurrently trying to access these details, it will be more HTTP requests.

• Returning full objects.
Returning full objects will be more payload size, but this is client friendly. This will reduce more round trips to fetch information. But in such cases, that pagination happens, it will be concerning the bandwidth.

Question 2.2

Creating multiple requests again and again will not be an issue since in the deletion implementation, it first checks whether the deleting instance exists. If it is not found, it will throw a not found exception with a 404 status code. Also, it will not allow deletion of the room if the room includes assigned sensors. Instead, it will throw a RoomNotEmptyException.
 
3.Part 3

Question 3.1

The purpose of consumes annotation is to declare what data type that is accepted from the method when there is a POST request. The method will accept only bodies with the data type that is declared under that annotation. If the client sends the request with another type of header instead of the accepting content type, JAX-RS will refuse to accept and sends status code 415 which is unsupported media type.

Question 3.2

Filtering with a query parameter such as ?type=CO2 is better than a path such as /sensors/type/CO2 since it is more flexible and matches better with REST design.

• Semantic correctness
Here the /sensors is the resource, and?type=CO2 is just a filter. A path such as /type/CO2 is misleading in that it implies that CO2 is a sub-resource.

• Flexibility
Query parameters are optional and can be easily combined (e.g. ?type=CO2&floor=3), whereas path-based filters are long, rigid and order-dependent.

4.Part 4

Question 4.1

In some classes, information can include another object from another class. As an example, the sensor can be one class, and the sensor reading is another class. When client needs to view the sensor using the id, they access to the sensor class. Even if the readings are related to the sensor, the readings are whole separated class. Sub resources help to organize logic in separate files. Also helps with reusability of the sub class within more than one parent classes.

5.Part 5

Question 5.2

Status code 422 is more accurate than 404 when the client sends a valid JSON payload, but the internal logic has failed to process the payload. Client can correctly identify that the sent JSON payload is not a mistake, but internal logic doesn't match the reference. A 404 status code is more suitable when there the server cannot reach the resources.
 
Question 5.4

The raw stack trace exposes many sensitive information which there can have vulnerabilities. The attackers may reveal the internal structure of the project, the frameworks and versions with known vulnerabilities can be identified and also the authentication and process logics. In the project all exceptions except the custom exceptions mapped into a general exception mapper to enclose the default raw stack traces.

Question 5.5

Using a common LoggingFilter class to automatically log all incoming requests and outgoing responses is preferred over manual logging since common logic can be written once and can be applied across all endpoints, keeping logging separate from business logic makes the code cleaner. The necessary logs can be missed easily when manually adding loggings for each file. In summary filters provide clean, reusable and maintainable workspace.

