CREATE TYPE task_status AS ENUM (
    'TODO',
    'IN_PROGRESS',
    'DONE',
    'NO_STATUS'
);

CREATE TABLE task (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    status task_status  NOT NULL DEFAULT 'TODO',
    expiry_date DATE
);
