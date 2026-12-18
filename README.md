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


## Screenshots
# Lifeline Dashboard
<img width="1469" height="800" alt="Screenshot 2026-12-17 at 12 16 47 PM" src="https://github.com/user-attachments/assets/ed059af0-3cf1-4c0c-b4a3-19596aec2a7f" />

# Hospital Request
<img width="1469" height="800" alt="Screenshot 2026-12-17 at 12 18 24 PM" src="https://github.com/user-attachments/assets/4912b870-68f5-4903-9220-e852af046451" />

# Inventory Management
<img width="1469" height="800" alt="Screenshot 2026-12-17 at 12 18 03 PM" src="https://github.com/user-attachments/assets/8bf29bf1-49c4-4208-873b-4badecd72c81" />

# Blood Expiry Management
<img width="1469" height="800" alt="Screenshot 2026-12-17 at 12 18 36 PM" src="https://github.com/user-attachments/assets/f55b0c7e-42dd-4dab-b5f1-059d6b51cbd4" />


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
