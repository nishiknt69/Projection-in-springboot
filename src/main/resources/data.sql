INSERT INTO patient
(name, gender, birth_date, email, blood_group, created_at)
VALUES
('Aarav Sharma', 'MALE', '1990-05-10', 'aarav.sharma@example.com', 'O_POSITIVE', NOW()),
('Vivaan Gupta', 'MALE', '1992-08-15', 'vivaan.gupta@example.com', 'A_POSITIVE', NOW()),
('Aditya Verma', 'MALE', '1988-12-20', 'aditya.verma@example.com', 'B_POSITIVE', NOW()),
('Ananya Singh', 'FEMALE', '1995-03-25', 'ananya.singh@example.com', 'AB_POSITIVE', NOW()),
('Diya Kapoor', 'FEMALE', '1998-07-12', 'diya.kapoor@example.com', 'O_NEGATIVE', NOW()),
('Ishaan Mehta', 'MALE', '1991-11-05', 'ishaan.mehta@example.com', 'A_NEGATIVE', NOW()),
('Kavya Nair', 'FEMALE', '1996-04-18', 'kavya.nair@example.com', 'B_NEGATIVE', NOW()),
('Rohan Patel', 'MALE', '1989-09-30', 'rohan.patel@example.com', 'AB_NEGATIVE', NOW()),
('Sneha Reddy', 'FEMALE', '1993-06-22', 'sneha.reddy@example.com', 'O_POSITIVE', NOW()),
('Arjun Malhotra', 'MALE', '1997-01-14', 'arjun.malhotra@example.com', 'A_POSITIVE', NOW()),
('Priya Joshi', 'FEMALE', '1994-10-08', 'priya.joshi@example.com', 'B_POSITIVE', NOW());

INSERT INTO doctor
(name, specialization, email)
VALUES
('Dr. Rakesh Mehta', 'Cardiology', 'rakesh.mehta@example.com'),
('Dr. Priya Sharma', 'Neurology', 'priya.sharma@example.com'),
('Dr. Amit Verma', 'Orthopedics', 'amit.verma@example.com'),
('Dr. Neha Kapoor', 'Pediatrics', 'neha.kapoor@example.com'),
('Dr. Sandeep Gupta', 'Dermatology', 'sandeep.gupta@example.com'),
('Dr. Kavita Joshi', 'Gynecology', 'kavita.joshi@example.com'),
('Dr. Rohit Singh', 'General Medicine', 'rohit.singh@example.com'),
('Dr. Anjali Nair', 'Ophthalmology', 'anjali.nair@example.com'),
('Dr. Vivek Kumar', 'ENT', 'vivek.kumar@example.com'),
('Dr. Meera Iyer', 'Psychiatry', 'meera.iyer@example.com');