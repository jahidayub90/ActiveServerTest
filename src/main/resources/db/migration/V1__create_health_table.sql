CREATE TABLE health (
    id SERIAL PRIMARY KEY,
    cpu_range VARCHAR(90),
    cpu_current_time TIMESTAMP,
    place VARCHAR(90)
);

CREATE TABLE card (
    id SERIAL PRIMARY KEY,
    card_number VARCHAR(90),
    card_issue_date TIMESTAMP,
    card_issue_place VARCHAR(90)
);

CREATE TABLE payment(
    id SERIAL PRIMARY KEY,
    payment_date TIMESTAMP,
    amount DOUBLE PRECISION
)

