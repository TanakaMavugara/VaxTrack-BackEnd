CREATE TABLE children (
                          id SERIAL PRIMARY KEY,
                          first_name VARCHAR(100) NOT NULL,
                          last_name VARCHAR(100) NOT NULL,
                          date_of_birth DATE NOT NULL,
                          gender VARCHAR(10) NOT NULL,
                          parent_id BIGINT,
                          CONSTRAINT fk_parent FOREIGN KEY(parent_id) REFERENCES parents(id) ON DELETE SET NULL
);
