---- USERS  
CREATE TABLE users ( 
    username VARCHAR2(50) PRIMARY KEY,
    password VARCHAR2(50) NOT NULL,
    role     VARCHAR2(10) CHECK (role ='ADMIN' or role = 'USER')
); 



---- TRAIN  
-- Stores train master data. 
CREATE TABLE train ( 
    train_id NUMBER PRIMARY KEY, 
    train_number VARCHAR2(10) UNIQUE NOT NULL, 
    train_name VARCHAR2(100), 
    source_station VARCHAR2(50) NOT NULL, 
    destination_station VARCHAR2(50) NOT NULL 
); 
INSERT INTO train (train_id, train_number, train_name, source_station, destination_station)
VALUES
    (1001, '12301', 'Rajdhani Express', 'New Delhi', 'Mumbai Central'),
    (1002, '12021', 'Shatabdi Express', 'New Delhi', 'Bangalore City'),
    (1003, '12951', 'Duronto Express', 'Chennai Central', 'Howrah'),
    (1004, '11077', 'Garib Rath Express', 'Jaipur', 'Delhi Sarai Rohilla'),
    (1005, '12627', 'Sampark Kranti', 'New Delhi', 'Amritsar'),
    (1006, '12237', 'Rajya Rani Express', 'Bangalore City', 'Mysuru Junction'),
    (1007, '12509', 'Mysore Express', 'Chennai Central', 'Mysuru Junction'),
    (1008, '12715', 'Kolkata Express', 'Sealdah', 'Patna Junction'),
    (1009, '12801', 'Howrah Mail', 'Howrah', 'New Delhi'),
    (1010, '12159', 'Duronto AC Express', 'Mumbai Central', 'Chennai Central');
    INSERT INTO train (train_id, train_number, train_name, source_station, destination_station)
VALUES
    (1011, '13101', 'Sunrise Express', 'New Delhi', 'Mumbai Central'),
    (1012, '13211', 'Golden Shatabdi', 'New Delhi', 'Bangalore City'),
    (1013, '13321', 'Ocean Duronto', 'Chennai Central', 'Howrah'),
    (1014, '13431', 'Desert Rath', 'Jaipur', 'Delhi Sarai Rohilla'),
    (1015, '13541', 'Northern Sampark', 'New Delhi', 'Amritsar'),
    (1016, '13651', 'Southern Rajya Rani', 'Bangalore City', 'Mysuru Junction'),
    (1017, '13761', 'Mysuru Expressway', 'Chennai Central', 'Mysuru Junction'),
    (1018, '13871', 'Patna Express', 'Sealdah', 'Patna Junction'),
    (1019, '13981', 'Eastern Mail', 'Howrah', 'New Delhi'),
    (1020, '14091', 'Southern AC Express', 'Mumbai Central', 'Chennai Central');
--     | Source          | Destination         | Original Train(s)         | New Train(s)               |
-- | --------------- | ------------------- | ------------------------- | -------------------------- |
-- | New Delhi       | Mumbai Central      | Rajdhani Express (1001)   | Sunrise Express (1011)     |
-- | New Delhi       | Bangalore City      | Shatabdi Express (1002)   | Golden Shatabdi (1012)     |
-- | Chennai Central | Howrah              | Duronto Express (1003)    | Ocean Duronto (1013)       |
-- | Jaipur          | Delhi Sarai Rohilla | Garib Rath Express (1004) | Desert Rath (1014)         |
-- | New Delhi       | Amritsar            | Sampark Kranti (1005)     | Northern Sampark (1015)    |
-- | Bangalore City  | Mysuru Junction     | Rajya Rani Express (1006) | Southern Rajya Rani (1016) |
-- | Chennai Central | Mysuru Junction     | Mysore Express (1007)     | Mysuru Expressway (1017)   |
-- | Sealdah         | Patna Junction      | Kolkata Express (1008)    | Patna Express (1018)       |
-- | Howrah          | New Delhi           | Howrah Mail (1009)        | Eastern Mail (1019)        |
-- | Mumbai Central  | Chennai Central     | Duronto AC Express (1010) | Southern AC Express (1020) |


select * from train;
---- TRAIN_SCHEDULE 
-- Connects TRAIN   <->  journey date & availability. 
CREATE TABLE train_schedule ( 
    schedule_id NUMBER PRIMARY KEY, 
    train_id NUMBER NOT NULL, 
    journey_date DATE NOT NULL, 
    departure_time VARCHAR2(10), 
    arrival_time VARCHAR2(10), 
    available_seats NUMBER,   -- total seats
    ac_coaches NUMBER DEFAULT 0,
    ac_seats   NUMBER DEFAULT 0,
    gn_coaches NUMBER DEFAULT 0,
    gn_seats   NUMBER DEFAULT 0,
    sl_coaches NUMBER DEFAULT 0,
    sl_seats   NUMBER DEFAULT 0,
    CONSTRAINT fk_schedule_train 
        FOREIGN KEY (train_id) REFERENCES train(train_id) 
);

INSERT INTO train_schedule
(schedule_id, train_id, journey_date, departure_time, arrival_time, available_seats, ac_coaches, ac_seats, gn_coaches, gn_seats, sl_coaches, sl_seats)
VALUES
(201, 1001, DATE '2026-02-01', '06:00', '18:00', 240, 5, 100, 3, 60, 4, 80),
(202, 1002, DATE '2026-02-02', '07:00', '20:00', 240, 5, 100, 3, 60, 4, 80),
(203, 1003, DATE '2026-02-03', '05:30', '17:45', 240, 5, 100, 3, 60, 4, 80),
(204, 1004, DATE '2026-02-04', '08:00', '21:00', 240, 5, 100, 3, 60, 4, 80),
(205, 1005, DATE '2026-02-05', '06:45', '19:30', 240, 5, 100, 3, 60, 4, 80),
(206, 1006, DATE '2026-02-06', '07:15', '20:10', 240, 5, 100, 3, 60, 4, 80);
select * from train_schedule;

INSERT INTO train_schedule
(schedule_id, train_id, journey_date, departure_time, arrival_time, available_seats, ac_coaches, ac_seats, gn_coaches, gn_seats, sl_coaches, sl_seats)
VALUES
(207, 1011, DATE '2026-02-01', '07:00', '19:00', 240, 5, 100, 3, 60, 4, 80);



 
---- COACH  
-- Connects TRAIN_SCHEDULE  <-> seat classes. 
CREATE TABLE coach ( 
    coach_id NUMBER PRIMARY KEY, 
    schedule_id NUMBER NOT NULL, 
    coach_type VARCHAR2(20), -- e.g., Sleeper, AC, etc. 
    total_seats NUMBER, 
    CONSTRAINT fk_coach_schedule 
        FOREIGN KEY (schedule_id) REFERENCES train_schedule(schedule_id) 
); 
---- SEAT 
-- Connects COACH  <-> individual seat availability. 
CREATE TABLE seat ( 
    seat_id NUMBER PRIMARY KEY, 
    coach_id NUMBER NOT NULL, 
    seat_number VARCHAR2(10) NOT NULL,  -- e.g., A1, B3 
    seat_status VARCHAR2(20) DEFAULT 'AVAILABLE', -- AVAILABLE / BOOKED 
    CONSTRAINT fk_seat_coach 
        FOREIGN KEY (coach_id) REFERENCES coach(coach_id) 
); 
ALTER TABLE seat ADD CONSTRAINT unique_seat_per_coach UNIQUE(coach_id, seat_number);


DECLARE
    v_schedule_id NUMBER := 207;  -- change this to the schedule you want
    v_coach_id NUMBER := 401;     -- starting coach_id
    v_seat_id NUMBER := 501;      -- starting seat_id
    v_class_count NUMBER;
    v_class_name VARCHAR2(10);
BEGIN
    -- Loop over classes: AC(5), SL(4), GN(3)
    FOR i IN 1..3 LOOP
        IF i = 1 THEN
            v_class_name := 'AC';
            v_class_count := 5;
        ELSIF i = 2 THEN
            v_class_name := 'SL';
            v_class_count := 4;
        ELSE
            v_class_name := 'GN';
            v_class_count := 3;
        END IF;

        -- Create coaches
        FOR j IN 1..v_class_count LOOP
            INSERT INTO coach(coach_id, schedule_id, coach_type, total_seats)
            VALUES(v_coach_id, v_schedule_id, v_class_name, 20);

            -- Create 20 seats for this coach
            FOR k IN 1..20 LOOP
                INSERT INTO seat(seat_id, coach_id, seat_number, seat_status)
                VALUES(v_seat_id, v_coach_id, TO_CHAR(k), 'AVAILABLE');
                v_seat_id := v_seat_id + 1;
            END LOOP;

            v_coach_id := v_coach_id + 1;
        END LOOP;
    END LOOP;

    COMMIT;
END;
/
select * from coach;
select * from seat;

---- BOOKING 
-- Connects USERS  <-> TRAIN_SCHEDULE. 
CREATE TABLE booking ( 
    booking_id NUMBER PRIMARY KEY, 
    user_name VARCHAR2(50) NOT NULL, 
    schedule_id NUMBER NOT NULL, 
    booking_date DATE DEFAULT SYSDATE, 
    booking_status VARCHAR2(20), -- e.g., CONFIRMED, CANCELLED 
    CONSTRAINT fk_booking_user 
        FOREIGN KEY (user_name) REFERENCES users(username), 
    CONSTRAINT fk_booking_schedule 
        FOREIGN KEY (schedule_id) REFERENCES train_schedule(schedule_id) 
); 
---- PASSENGER 
-- Connects BOOKING  <-> passenger details + seat selection. 
CREATE TABLE passenger ( 
    passenger_id NUMBER PRIMARY KEY, 
    booking_id NUMBER NOT NULL, 
    seat_id NUMBER NOT NULL, 
    passenger_name VARCHAR2(100), 
    age NUMBER, 
    gender VARCHAR2(10), 
    CONSTRAINT fk_passenger_booking 
        FOREIGN KEY (booking_id) REFERENCES booking(booking_id), 
    CONSTRAINT fk_passenger_seat 
        FOREIGN KEY (seat_id) REFERENCES seat(seat_id) 
);
drop table users;
commit;
select * from users;
select * from coach;

DECLARE
    v_schedule_id NUMBER := 207;  -- Sunrise Express schedule
    v_coach_id NUMBER;
    v_seat_id NUMBER;
    v_class_count NUMBER;
    v_class_name VARCHAR2(10);
    v_exists NUMBER;
BEGIN
    -- 1️⃣ Ensure schedule exists
    SELECT COUNT(*) INTO v_exists
    FROM train_schedule
    WHERE schedule_id = v_schedule_id;

    IF v_exists = 0 THEN
        RAISE_APPLICATION_ERROR(-20001, 'Schedule does not exist');
    END IF;

    -- 2️⃣ Get next available coach_id
    SELECT NVL(MAX(coach_id), 0) + 1 INTO v_coach_id FROM coach;

    -- 3️⃣ Get next available seat_id
    SELECT NVL(MAX(seat_id), 0) + 1 INTO v_seat_id FROM seat;

    -- 4️⃣ Loop over coach classes
    FOR i IN 1..3 LOOP
        IF i = 1 THEN
            v_class_name := 'AC';
            v_class_count := 5;
        ELSIF i = 2 THEN
            v_class_name := 'SL';
            v_class_count := 4;
        ELSE
            v_class_name := 'GN';
            v_class_count := 3;
        END IF;

        -- 5️⃣ Create coaches
        FOR j IN 1..v_class_count LOOP
            INSERT INTO coach(coach_id, schedule_id, coach_type, total_seats)
            VALUES (v_coach_id, v_schedule_id, v_class_name, 20);

            -- 6️⃣ Create 20 seats per coach
            FOR k IN 1..20 LOOP
                INSERT INTO seat(seat_id, coach_id, seat_number, seat_status)
                VALUES (v_seat_id, v_coach_id, TO_CHAR(k), 'AVAILABLE');

                v_seat_id := v_seat_id + 1;
            END LOOP;

            v_coach_id := v_coach_id + 1;
        END LOOP;
    END LOOP;

    COMMIT;
END;
/
select * from users;
insert into users (username, password, role) values ('raju', 'raju@123', 'ADMIN');
insert into users (username, password, role) values ('sita', 'sita@123', 'USER');
select * from users;
