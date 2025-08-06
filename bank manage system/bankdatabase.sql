create database bankmanagementsystem;
show databases; 

use bankmanagementsystem;
-- Signup Table
CREATE TABLE Signup (
    form_num INT PRIMARY KEY,
    name VARCHAR(50),
    father_Name VARCHAR(50),
    dob DATE,
    gender VARCHAR(10),
    email VARCHAR(100),
    marital_Status VARCHAR(15),
    address VARCHAR(100),
    city VARCHAR(30),
    state VARCHAR(30),
    zipcode VARCHAR(10)
);

-- Signuptwo Table
CREATE TABLE Signuptwo (
    form_num INT,
    religion VARCHAR(20),
    category VARCHAR(20),
    income INT,
    qualification VARCHAR(50),
    occupation VARCHAR(30),
    nid_no BIGINT,
    phone_no BIGINT,
    senior_citizen VARCHAR(5),
    emergency_contact BIGINT,
    FOREIGN KEY (form_num) REFERENCES Signup(form_num)
);
ALTER TABLE Signuptwo MODIFY income VARCHAR(20);


-- Signupthree Table
CREATE TABLE signupthree (
    form_num INT,
    account_type VARCHAR(30),
    card_number BIGINT PRIMARY KEY,
    pin_number INT NOT NULL UNIQUE,
    facilities VARCHAR(255),
    FOREIGN KEY (form_num) REFERENCES Signup(form_num)
);

-- Login Table
CREATE TABLE login (
    form_num INT,
    card_number BIGINT,
    pin_number INT NOT NULL,
    FOREIGN KEY (form_num) REFERENCES Signup(form_num),
    FOREIGN KEY (card_number) REFERENCES signupthree(card_number)
);

DESCRIBE login;

-- Bank Table
CREATE TABLE bank (
    transaction_id INT AUTO_INCREMENT PRIMARY KEY,
    pin_number INT NOT NULL,
    type VARCHAR(20),
    amount INT,
    FOREIGN KEY (pin_number) REFERENCES signupthree(pin_number)
);


-- This selects all details in every column
select * from Signup;
select *FROM Signuptwo;
select * from signupthree;
select * from login;
select * from bank;

-- selective data from a table
-- Retrieve all customer names and their email addresses
SELECT name, email FROM Signup;
-- List the phone numbers of all customers who are senior citizens
SELECT phone_no
FROM Signuptwo
WHERE senior_citizen = 'Yes';

-- SQL Aggregation Functions
-- What is the total deposited amount by each customer?
SELECT pin_number, SUM(CAST(amount AS UNSIGNED)) AS total_deposit
FROM bank
WHERE type = 'Deposit'
GROUP BY pin_number;
-- sub query
-- Users earning less than 10000
SELECT name FROM Signup WHERE form_num IN (SELECT form_num FROM Signuptwo WHERE CAST(income AS UNSIGNED) < 10000);
 
 -- CURD operations
 INSERT INTO Signup VALUES ('004', 'Diana', 'Mark', '1996-12-01', 'Female', 'diana@gmail.com', 'Unmarried', '101 Street D', 'Rajshahi', 'Rajshahi', '6200');
 INSERT INTO Signup (form_num, name, father_Name, dob, gender, email, marital_Status, address, city, state, zipcode) VALUES
('1001', 'John Doe', 'Richard Doe', '1990-05-15', 'Male', 'johndoe@email.com', 'Married', '123 Main St', 'Springfield', 'Illinois', '62704'),
('1002', 'Jane Smith', 'Michael Smith', '1985-11-20', 'Female', 'janesmith@email.com', 'Single', '456 Oak Ave', 'Shelbyville', 'Kentucky', '40065'),
('1003', 'Peter Jones', 'David Jones', '1972-03-01', 'Male', 'peterj@email.com', 'Married', '789 Pine Ln', 'Capital City', 'Oregon', '97301'),
('1004', 'Sarah Miller', 'Robert Miller', '1998-08-25', 'Female', 'smiller@email.com', 'Single', '101 Elm Dr', 'Greenville', 'Florida', '32003');

INSERT INTO Signuptwo (
    form_num, religion, category, income, qualification, occupation,
    nid_no, phone_no, senior_citizen, emergency_contact
) VALUES
(1001, 'Christian', 'General', 100000, 'Post-Graduate', 'Salaried', 1234567890, 5551234, 'No', 5555678),
(1002, 'Hindu', 'OBC', 50000, 'Graduate', 'Self-Employed', 987654321, 5559876, 'No', 5554321),
(1003, 'Muslim', 'SC', 100000, 'Post-Graduate', 'Salaried', 1122334455, 5551122, 'Yes', 5553344),
(1004, 'Christian', 'General', 25000, 'Graduate', 'Student', 5566778899, 5555566, 'No', 5557788);

UPDATE Signuptwo SET income = 8000 WHERE form_num = 1001;
UPDATE Signuptwo SET income = 7000 WHERE form_num = 1004;


 INSERT INTO signupthree (form_num, account_type, card_number, pin_number, facilities) VALUES
('1001', 'Savings', '4000123456789012', '1111', 'ATM Card, Internet Banking, Cheque Book'),
('1002', 'Current', '4000123456789013', '2222', 'ATM Card, Cheque Book'),
('1003', 'Fixed Deposit', '4000123456789014', '3333', 'Internet Banking'),
('1004', 'Savings', '4000123456789015', '4444', 'ATM Card');

INSERT INTO login (form_num, card_number, pin_number) VALUES
('1001', '4000123456789012', '1111'),
('1002', '4000123456789013', '2222'),
('1003', '4000123456789014', '3333'),
('1004', '4000123456789015', '4444');

INSERT INTO bank (pin_number, data, type, amount) VALUES
(1111, NOW(), 'Deposit', 10000),
(1111, NOW(), 'Withdrawal', 500),
(2222, NOW(), 'Deposit', 50000),
(2222, NOW(), 'Withdrawal', 25000),
(3333, NOW(), 'Deposit', 100000),
(4444, NOW(), 'Deposit', 5000),
(4444, NOW(), 'Withdrawal', 1500);

-- Update Diana's city to Dhaka
UPDATE Signup SET city = 'Dhaka' WHERE form_num = '004';
rollback;

-- JOIN que
-- Show name, account type, and card number
SELECT s.name, st.phone_no, st.occupation FROM Signup s JOIN Signuptwo st ON s.form_num = st.form_num;

 -- Display the names of users from the Signup table in uppercase
 SELECT UPPER(name) AS uppercase_name
FROM Signup;
commit;