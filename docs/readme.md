Payment Service (Spring Boot + Java 17)

Overview

A simple Spring Boot application demonstrating:
- Interface-based design for payment methods
- Encapsulation** for sensitive data (e.g., card number masking)
- Factory Pattern** to select payment method dynamically
- Spring Dependency Injection with `@Autowired`

Tech Stack
Java 17
Spring Boot 3.x
Maven

Class Diagram (Structure)
docs/architecture/class-diagram-structure.png

Flow Diagram (Execution)
docs/architecture/flow-diagram-execution.png

Combined Class Flow Diagram
docs/architecture/combined-class-flow-diagram.png

How to Run
Clone the repository

git clone <repo-url>
Navigate into the project folder

cd PaymentService
Build and run the project using Maven

mvn spring-boot:run
Test using curl:

curl -X POST "http://localhost:8080/api/payments/process?type=creditcard&amount=1500&cardNumber=1234567812345678"
curl -X POST "http://localhost:8080/api/payments/process?type=upi&amount=800&upiId=user@upi"