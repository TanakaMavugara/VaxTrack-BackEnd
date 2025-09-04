CREATE TABLE doctors (
                         id SERIAL PRIMARY KEY,
                         first_name VARCHAR(100) NOT NULL,
                         last_name VARCHAR(100) NOT NULL,
                         specialization VARCHAR(100),
                         email VARCHAR(150),
                         phone_number VARCHAR(20),
                         hospital_id BIGINT,
                         CONSTRAINT fk_clinic FOREIGN KEY(hospital_id) REFERENCES clinics(id) ON DELETE SET NULL
);
