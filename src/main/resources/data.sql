CREATE DATABASE student_db;

CREATE TABLE students (
                          student_id SERIAL PRIMARY KEY,
                          student_name VARCHAR(255) NOT NULL,
                          email VARCHAR(255) UNIQUE NOT NULL,
                          phone_number varchar(255)
);

CREATE TABLE instructors (
                             instructor_id SERIAL PRIMARY KEY,
                             instructor_name VARCHAR(255) NOT NULL,
                             email VARCHAR(255) UNIQUE NOT NULL
);

CREATE TABLE courses (
                         course_id SERIAL PRIMARY KEY,
                         course_name VARCHAR(255),
                         description VARCHAR(255),
                         instructor_id INTEGER REFERENCES instructors(instructor_id)
                             ON DELETE CASCADE
                             ON UPDATE CASCADE
);

CREATE TABLE student_course (
                                student_id  INTEGER REFERENCES students(student_id)
                                    ON DELETE CASCADE
                                    ON UPDATE CASCADE,

                                course_id INTEGER REFERENCES courses(course_id)
                                    ON DELETE CASCADE
                                    ON UPDATE CASCADE

);
--insert students
INSERT INTO students(student_name, email, phone_number)
VALUES ('Rosie', 'rosie@gmail.com', '0967980780'),
       ('Jennie', 'jennie@gmail.com', '0123456789'),
       ('Jisoo', 'jisoo@gmail.com', '0967854032');

--insert instructors
INSERT INTO instructors(instructor_name, email)
VALUES ('Dalin', 'dalin@gmail.com'),
       ('Rosé', 'rosé@gmail.com'),
       ('Messi', 'messi@gmail.com');

INSERT INTO courses(course_name, description, instructor_id)
VALUES ('HTML', 'Hyper Text Markup Language',
        (SELECT instructor_id FROM instructors
         WHERE instructor_name = 'Dalin'));

INSERT INTO courses(course_name, description, instructor_id)
VALUES ('CSS', 'Cascading Style Sheets',
        (SELECT instructor_id FROM instructors
         WHERE instructor_name = 'Rosé'));
