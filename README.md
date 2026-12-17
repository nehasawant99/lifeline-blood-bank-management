# Lifeline – Smart Blood Bank & Inventory Tracker


## Project Overview

Lifeline is a web-based Blood Bank Management System developed to manage donors, blood donations, inventory, hospital requests and blood expiry records. The project demonstrates the practical application of data structures in a real-world blood bank management scenario. Team of 3 members: Collaboratively developed the Lifeline – Smart Blood Bank & Inventory Tracker project, contributing to design, development, database management, and testing.

## Technologies Used

- Java
- Java Servlets (Jakarta)
- HTML, CSS, Bootstrap 5
- JavaScript
- SQLite
- Apache Tomcat

## Data Structures Used

| Data Structure / Algorithm | Application |
|---|---|
| Queue / Priority Queue | Managing hospital blood requests based on priority |
| Hashing (Modulo + Linear Probing) | Donor record lookup |
| Singly Linked List | Maintaining donation history |
| Insertion Sort | Sorting blood units by expiry date |

## Key Features

- **Donor Management:** Register and view donor details.
- **Donation Management:** Record blood donations and update inventory.
- **Blood Inventory:** Manage available blood units by blood group.
- **Hospital Requests:** Record and prioritize hospital requests.
- **Expiry Management:** Track and organize blood expiry records.
- **Dashboard:** Display live system statistics.

## Working Flow

1. Register donor details.
2. Record blood donations.
3. Update available blood inventory.
4. Receive and manage hospital requests.
5. Track blood expiry records.
6. View overall statistics on the dashboard.

## How to Run

1. Install JDK and Apache Tomcat 10.
2. Clone this repository.
3. Compile the Java source files using the Tomcat Servlet API and SQLite JDBC driver.
4. Deploy the `web` application files to Tomcat.
5. Start the Tomcat server.
6. Open `http://localhost:8080/Lifeline/` in your browser.

The SQLite database and required tables are initialised locally when the application starts.

## Academic Purpose
**MCA – Advanced Data Structures Mini Project**
This project demonstrates the application of Advanced Data Structures concepts in a practical web-based blood bank management system.
