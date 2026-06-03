DROP TABLE IF EXISTS onboarding_schedules;
DROP TABLE IF EXISTS users;

CREATE TABLE users (
                       id          BIGSERIAL PRIMARY KEY,
                       full_name   VARCHAR(100) NOT NULL,
                       email       VARCHAR(150) NOT NULL UNIQUE,
                       department  VARCHAR(100) NOT NULL,
                       role        VARCHAR(100) NOT NULL,
                       created_at  TIMESTAMP    NOT NULL DEFAULT NOW()
);

CREATE TABLE onboarding_schedules (
                                      id          BIGSERIAL PRIMARY KEY,
                                      user_id     BIGINT       NOT NULL REFERENCES users(id),
                                      plan_name   VARCHAR(150) NOT NULL,
                                      start_date  DATE         NOT NULL,
                                      end_date    DATE         NOT NULL,
                                      mentor_name VARCHAR(100) NOT NULL,
                                      status      VARCHAR(50)  NOT NULL DEFAULT 'PENDING',
                                      created_at  TIMESTAMP    NOT NULL DEFAULT NOW()
);

INSERT INTO users (full_name, email, department, role)
VALUES
    ('Mohamed Salah',  'mohamed.salah@company.com',  'Engineering', 'Senior Java Developer'),
    ('Sofia Martinez', 'sofia.martinez@company.com', 'Product',     'Product Manager'),
    ('Lucas Dupont',   'lucas.dupont@company.com',   'Engineering', 'DevOps Engineer');

INSERT INTO onboarding_schedules (user_id, plan_name, start_date, end_date, mentor_name, status)
VALUES
    (1, 'Backend Engineering Track', '2025-06-01', '2025-06-30', 'Karim Benali',   'IN_PROGRESS'),
    (2, 'Product Onboarding Track',  '2025-06-05', '2025-06-25', 'Emma Leclerc',   'PENDING'),
    (3, 'DevOps Foundation Track',   '2025-06-10', '2025-07-10', 'Youssef Amrani', 'PENDING');