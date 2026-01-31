/* ======================================================
   1. CREATE DATABASE
====================================================== */

CREATE DATABASE IF NOT EXISTS taxtracker_db;
USE taxtracker_db;


/* ======================================================
   2. USERS (Updated to match Frontend)
====================================================== */

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    mobile VARCHAR(15) NOT NULL,        -- Matches frontend mobile state
    house_no VARCHAR(100),              -- Matches frontend houseNo state
    street VARCHAR(255),                -- Matches frontend street state
    city VARCHAR(100),                  -- Matches frontend city state
    state VARCHAR(100),                 -- Matches frontend state dropdown
    pincode VARCHAR(10),                -- Matches frontend pincode state
    active BOOLEAN DEFAULT TRUE,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

/* ======================================================
   3. USER SESSIONS
   Entity: UserSession
====================================================== */

CREATE TABLE user_sessions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    session_token VARCHAR(255) NOT NULL UNIQUE,
    login_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    logout_time DATETIME,
    active BOOLEAN DEFAULT TRUE,
    user_id BIGINT NOT NULL,
    CONSTRAINT fk_user_session_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE
);


/* ======================================================
   4. TRANSACTIONS
   Entity: Transaction
====================================================== */

CREATE TABLE transactions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    transaction_date DATE NOT NULL,
    organization VARCHAR(255) NOT NULL,
    transaction_type VARCHAR(50) NOT NULL,
    amount DECIMAL(12,2) NOT NULL,
    tax_amount DECIMAL(12,2),
    user_id BIGINT NOT NULL,
    CONSTRAINT fk_transaction_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE
);


/* ======================================================
   5. FORM 90C
   Entity: Form90c
====================================================== */

CREATE TABLE form_90c (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    financial_year VARCHAR(20) NOT NULL,
    status VARCHAR(50) NOT NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    user_id BIGINT NOT NULL,
    CONSTRAINT fk_form90c_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE
);


/* ======================================================
   6. FORM 90C TRANSACTIONS (JOIN TABLE)
   Entity: Form90cTransaction
====================================================== */

CREATE TABLE form_90c_transactions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    form_90c_id BIGINT NOT NULL,
    transaction_id BIGINT NOT NULL,
    CONSTRAINT fk_form90c_tx_form
        FOREIGN KEY (form_90c_id)
        REFERENCES form_90c(id)
        ON DELETE CASCADE,
    CONSTRAINT fk_form90c_tx_transaction
        FOREIGN KEY (transaction_id)
        REFERENCES transactions(id)
        ON DELETE CASCADE
);


/* ======================================================
   7. FORM SUBMISSIONS
   Entity: FormSubmission
====================================================== */

CREATE TABLE form_submissions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    submitted_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(50) NOT NULL,
    form_90c_id BIGINT NOT NULL,
    CONSTRAINT fk_submission_form
        FOREIGN KEY (form_90c_id)
        REFERENCES form_90c(id)
        ON DELETE CASCADE
);


/* ======================================================
   8. FORM STATUS HISTORY
   Entity: FormStatusHistory
====================================================== */

CREATE TABLE form_status_history (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    status VARCHAR(50) NOT NULL,
    changed_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    form_90c_id BIGINT NOT NULL,
    CONSTRAINT fk_status_form
        FOREIGN KEY (form_90c_id)
        REFERENCES form_90c(id)
        ON DELETE CASCADE
);


/* ======================================================
   9. UPLOADED DOCUMENTS
   Entity: UploadedDocument
====================================================== */

CREATE TABLE uploaded_documents (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    file_name VARCHAR(255) NOT NULL,
    file_type VARCHAR(100),
    file_size BIGINT,
    uploaded_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    form_submission_id BIGINT NOT NULL,
    CONSTRAINT fk_document_submission
        FOREIGN KEY (form_submission_id)
        REFERENCES form_submissions(id)
        ON DELETE CASCADE
);


/* ======================================================
   10. INSERT DUMMY USER
   Password = password123 (BCrypt)
====================================================== */

INSERT INTO users (
    full_name,
    email,
    password,
    mobile,
    house_no,
    street,
    city,
    state,
    pincode,
    active
) VALUES (
    'Test User',
    'test@example.com',
    '123456',               -- mock password
    '9876543210',
    '12A',
    'MG Road',
    'Bengaluru',
    'Karnataka',
    '560001',
    TRUE
);


/* ======================================================
   11. INSERT DUMMY SESSION
====================================================== */

INSERT INTO user_sessions (
    session_token,
    user_id,
    active
) VALUES (
    'dummy-session-token-123',
    1,
    TRUE
);


/* ======================================================
   12. INSERT DUMMY TRANSACTIONS
====================================================== */

INSERT INTO transactions (
    transaction_date,
    organization,
    transaction_type,
    amount,
    tax_amount,
    user_id
) VALUES
('2024-04-15', 'Infosys', 'SALARY', 50000.00, 5000.00, 1),
('2024-05-15', 'Infosys', 'SALARY', 50000.00, 5000.00, 1),
('2024-06-10', 'HDFC Bank', 'INTEREST', 2500.00, 250.00, 1);


/* ======================================================
   13. INSERT DUMMY FORM 90C
====================================================== */

INSERT INTO form_90c (
    financial_year,
    status,
    user_id
) VALUES (
    '2024-2025',
    'DRAFT',
    1
);


/* ======================================================
   14. MAP TRANSACTIONS TO FORM 90C
====================================================== */

INSERT INTO form_90c_transactions (
    form_90c_id,
    transaction_id
) VALUES
(1, 1),
(1, 2),
(1, 3);


/* ======================================================
   15. SUBMIT FORM
====================================================== */

INSERT INTO form_submissions (
    status,
    form_90c_id
) VALUES (
    'SUBMITTED',
    1
);


/* ======================================================
   16. FORM STATUS HISTORY
====================================================== */

INSERT INTO form_status_history (
    status,
    form_90c_id
) VALUES
('DRAFT', 1),
('SUBMITTED', 1);


/* ======================================================
   17. UPLOADED DOCUMENT
====================================================== */

INSERT INTO uploaded_documents (
    file_name,
    file_type,
    file_size,
    form_submission_id
) VALUES (
    'TaxTracker_SRS.pdf',
    'application/pdf',
    187777,
    1
);


/* ======================================================
   18. VERIFY EVERYTHING
====================================================== */

SELECT * FROM users;
SELECT * FROM user_sessions;
SELECT * FROM transactions;
SELECT * FROM form_90c;
SELECT * FROM form_90c_transactions;
SELECT * FROM form_submissions;
SELECT * FROM form_status_history;
SELECT * FROM uploaded_documents;
