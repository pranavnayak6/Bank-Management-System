create database bankmanagementsystem;

drop database bankmanagementsystem;

show databases;

use bankmanagementsystem;

create table signup(formno varchar(20),name varchar(20),fname varchar(20),dob varchar(20),gender varchar(20),email varchar(30),marital_status varchar(20),address varchar(40),city varchar(25),pincode varchar(20),state varchar(25));

show tables;

select * from signup;

create table signuptwo(formno varchar(20),religion varchar(20),category varchar(20),income varchar(20),education varchar(20),occupation varchar(20),pan varchar(20),aadhar varchar(20),seniorcitizen varchar(20),existingaccount varchar(20));

show tables;

select * from signuptwo;

create table signupthree(formno varchar(20),accountType varchar(40),cardno varchar(25),pin varchar(10),facility varchar(100));
create table login(formno varchar(20),cardnumber varchar(25),pin varchar(10));
select * from signupthree;

select * from login;

create table bank(pin varchar(10), date varchar(50), type varchar(1000), amount varchar(20));

drop table bank;

select * from bank;

CREATE TABLE large_withdrawals (
    id INT AUTO_INCREMENT PRIMARY KEY,
    pin VARCHAR(10),
    date VARCHAR(50),
    amount VARCHAR(20),
    message VARCHAR(100)
);



DELIMITER //

CREATE TRIGGER check_withdraw_limit
BEFORE INSERT ON bank
FOR EACH ROW
BEGIN
    IF NEW.type = 'Withdraw' AND NEW.amount > 50000 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'withdraw_limit_exceeded';
    END IF;
END//

DELIMITER ;

DELIMITER //
CREATE TRIGGER prevent_negative_transaction
BEFORE INSERT ON bank
FOR EACH ROW
BEGIN
    IF CAST(NEW.amount AS SIGNED) < 0 THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Transaction amount cannot be negative';
    END IF;
END;
//

DELIMITER ;
DROP TRIGGER IF EXISTS log_large_withdrawals;

ALTER TABLE bank MODIFY amount DECIMAL(10, 2);
ALTER TABLE large_withdrawals MODIFY amount DECIMAL(10, 2);

SHOW COLUMNS FROM signup;




