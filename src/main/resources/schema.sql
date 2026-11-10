CREATE TABLE IF NOT EXISTS users (
    user_id             VARCHAR(10)  PRIMARY KEY,
    username            VARCHAR(50)  NOT NULL UNIQUE,
    password            VARCHAR(50)  NOT NULL,
    user_type           VARCHAR(20)  NOT NULL,   
    address             VARCHAR(100),
    first_name          VARCHAR(50),
    surname             VARCHAR(50),
    id_number           VARCHAR(20),
    employed            BOOLEAN,
    company_name        VARCHAR(100),
    registration_number VARCHAR(30)
);


CREATE TABLE IF NOT EXISTS accounts (
    account_number  VARCHAR(10)   PRIMARY KEY,
    customer_id     VARCHAR(10)   NOT NULL,
    account_type    VARCHAR(20)   NOT NULL,   
    balance         DECIMAL(12,2) NOT NULL,
    branch          VARCHAR(50)   NOT NULL,
    status          VARCHAR(10)   NOT NULL,   
    company_name    VARCHAR(100),             
    company_address VARCHAR(100),             
    FOREIGN KEY (customer_id) REFERENCES users(user_id)
);


CREATE TABLE IF NOT EXISTS transactions (
    transaction_id  VARCHAR(20)   PRIMARY KEY,
    account_number  VARCHAR(10)   NOT NULL,
    type            VARCHAR(20)   NOT NULL,  
    amount          DECIMAL(12,2) NOT NULL,
    txn_date        VARCHAR(10)   NOT NULL,  
    balance_after   DECIMAL(12,2) NOT NULL,
    description     VARCHAR(100),
    FOREIGN KEY (account_number) REFERENCES accounts(account_number)
);