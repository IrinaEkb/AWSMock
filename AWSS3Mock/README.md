# AWS S3 Mock E-Commerce Project

## Overview
This project simulates AWS S3 and Lambda workflows for an e-commerce application.  
It demonstrates:

- Uploading product images to a mock S3 bucket
- Processing images via a simulated Lambda function
- Order placement and payment processing flows with Lambda triggers
- Inventory updates, email notifications, and event-driven actions
- Automated tests using TestNG

All AWS services (S3, Lambda) are simulated locally using Java classes (MockS3Client, LambdaHandlers)
The project demonstrates event-driven architecture in an e-commerce context
Tests are fully executable without AWS account

---

## Project Structure

src/
├ main/
│ ├ java/
│ │ ├ storage/ # Mock S3 client
│ │ ├ lambda/ # Lambda handlers
│ │ ├ services/ # Business logic services
│ │ ├ events/ # Event classes
│ │ └ config/ # Test configuration
│ └ resources/
│ └ product-images/ # Sample product images (apple.jpg, milk.jpg)
└ test/
└ java/
└ tests/ # TestNG test classes


## Features

1. **Product Image Management**
    - Upload images to a mock S3 bucket
    - Check if images exist
    - Delete images
    - Trigger image processing Lambda

2. **Order Placement Flow**
    - User places an order
    - Order saved in system
    - Order Lambda triggers:
        - Inventory updated
        - Confirmation email sent

3. **Payment Processing Flow**
    - Payment success triggers Payment Lambda:
        - Order status updated
        - Invoice generated
        - Warehouse notified
        - Event logged

---

## How to Run

1. **Clone the repository**

```bash
git clone <your-repo-url>
cd aws-s3-mock-ecommerce
Add product images
Place images in src/main/resources/product-images/. Default images:
apple.jpg
milk.jpg
Run tests using Maven
mvn test