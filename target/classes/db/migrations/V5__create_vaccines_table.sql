CREATE TABLE vaccines (
                          id SERIAL PRIMARY KEY,
                          name VARCHAR(150) NOT NULL,
                          description TEXT,
                          clinic_id BIGINT,
                          doctor_id BIGINT,
                          CONSTRAINT fk_vaccine_clinic FOREIGN KEY(clinic_id) REFERENCES clinics(id) ON DELETE SET NULL,
                          CONSTRAINT fk_vaccine_doctor FOREIGN KEY(doctor_id) REFERENCES doctors(id) ON DELETE SET NULL
);
