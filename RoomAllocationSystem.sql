CREATE DATABASE room_allocation;
USE room_allocation;
CREATE TABLE customer (
    id INT PRIMARY KEY,
    name VARCHAR(50),
    cnic VARCHAR(20),
    phone VARCHAR(15)
);
CREATE TABLE rooms (
    id INT PRIMARY KEY,
    room_number VARCHAR(10),
    capacity INT
);
CREATE TABLE allocations (
    allocation_id INT PRIMARY KEY AUTO_INCREMENT,
    customer_id INT,
    room_id INT,
    FOREIGN KEY (customer_id) REFERENCES customer(id),
    FOREIGN KEY (room_id) REFERENCES rooms(id)
);
INSERT INTO rooms(id, room_number, capacity) VALUES
(1, 'A101', 2),
(2, 'B201', 3);
SHOW DATABASES;
SELECT * FROM customer;
SELECT * FROM rooms;
SELECT * FROM allocations