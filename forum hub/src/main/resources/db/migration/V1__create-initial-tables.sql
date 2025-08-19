-- Users Table: Main entity for authentication and authorship.
CREATE TABLE users (
                       id BIGINT NOT NULL AUTO_INCREMENT,
                       name VARCHAR(100) NOT NULL,
                       email VARCHAR(100) NOT NULL UNIQUE,
                       password VARCHAR(255) NOT NULL,
                       PRIMARY KEY (id)
);

-- Courses Table: Organizes topics by study area.
CREATE TABLE courses (
                         id BIGINT NOT NULL AUTO_INCREMENT,
                         name VARCHAR(100) NOT NULL UNIQUE,
                         category VARCHAR(100) NOT NULL,
                         PRIMARY KEY (id)
);

-- Topics Table: Central entity of the forum.
CREATE TABLE topics (
                        id BIGINT NOT NULL AUTO_INCREMENT,
                        title VARCHAR(255) NOT NULL UNIQUE,
                        message TEXT NOT NULL,
                        creation_date DATETIME NOT NULL,
                        status VARCHAR(50) NOT NULL,
                        author_id BIGINT NOT NULL,
                        course_id BIGINT NOT NULL,
                        active TINYINT DEFAULT 1,
                        PRIMARY KEY (id),
                        FOREIGN KEY (author_id) REFERENCES users(id),
                        FOREIGN KEY (course_id) REFERENCES courses(id)
);

-- Replies Table: Replies associated with a topic.
CREATE TABLE replies (
                         id BIGINT NOT NULL AUTO_INCREMENT,
                         message TEXT NOT NULL,
                         creation_date DATETIME NOT NULL,
                         solution BOOLEAN DEFAULT FALSE,
                         author_id BIGINT NOT NULL,
                         topic_id BIGINT NOT NULL,
                         PRIMARY KEY (id),
                         FOREIGN KEY (author_id) REFERENCES users(id),
                         FOREIGN KEY (topic_id) REFERENCES topics(id)
);