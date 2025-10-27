-- Bảng users
CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL CHECK (role IN ('STUDENT', 'TEACHER', 'ADMIN')),
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);
CREATE SEQUENCE IF NOT EXISTS users_seq START WITH 1 INCREMENT BY 50;

-- Bảng classes
CREATE TABLE IF NOT EXISTS classes (
    id BIGSERIAL PRIMARY KEY,
    teacher_id BIGINT NOT NULL,
    name VARCHAR(50) NOT NULL,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    FOREIGN KEY (teacher_id) REFERENCES users(id)
);
CREATE SEQUENCE IF NOT EXISTS classes_seq START WITH 1 INCREMENT BY 50;

-- Bảng modules
CREATE TABLE IF NOT EXISTS modules (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    teacher_id BIGINT NOT NULL,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    FOREIGN KEY (teacher_id) REFERENCES users(id)
);
CREATE SEQUENCE IF NOT EXISTS modules_seq START WITH 1 INCREMENT BY 50;

-- Bảng class_module (bảng trung gian)
CREATE TABLE IF NOT EXISTS class_module (
    id BIGSERIAL PRIMARY KEY,
    class_id BIGINT NOT NULL,
    module_id BIGINT NOT NULL,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    FOREIGN KEY (class_id) REFERENCES classes(id) ON DELETE CASCADE,
    FOREIGN KEY (module_id) REFERENCES modules(id) ON DELETE CASCADE,
    UNIQUE(class_id, module_id) -- Đảm bảo cặp giá trị là duy nhất
);
CREATE SEQUENCE IF NOT EXISTS class_module_seq START WITH 1 INCREMENT BY 50;

-- Bảng user_class (bảng trung gian)
CREATE TABLE IF NOT EXISTS user_class (
    id BIGSERIAL PRIMARY KEY,
    class_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    FOREIGN KEY (class_id) REFERENCES classes(id) ON DELETE CASCADE,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    UNIQUE(class_id, user_id) -- Đảm bảo cặp giá trị là duy nhất
);
CREATE SEQUENCE IF NOT EXISTS user_class_seq START WITH 1 INCREMENT BY 50;

-- Bảng weekly_goals
CREATE TABLE IF NOT EXISTS weekly_goals (
    id BIGSERIAL PRIMARY KEY,
    "start_date" DATE NOT NULL,
    end_date DATE NOT NULL,
    goal_content TEXT NOT NULL,
    is_completed BOOLEAN,
    student_id BIGINT,
    semester SMALLINT NOT NULL CHECK (semester IN (1, 2, 3, 4, 5, 6)),
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES users(id)
);
CREATE SEQUENCE IF NOT EXISTS weekly_goals_seq START WITH 1 INCREMENT BY 50;

-- Bảng self_study_plans
CREATE TABLE IF NOT EXISTS self_study_plans (
    id BIGSERIAL PRIMARY KEY,
    "date" DATE,
    lesson_learned TEXT,
    time_allocation INTEGER,
    learning_resources TEXT,
    learning_activities TEXT,
    concentration INTEGER,
    follow_plan_reflection TEXT,
    evaluation TEXT,
    reinforcing_techniques TEXT,
    note TEXT,
    module_id BIGINT,
    student_id BIGINT,
    semester SMALLINT NOT NULL CHECK (semester IN (1, 2, 3, 4, 5, 6)),
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    FOREIGN KEY (module_id) REFERENCES modules(id),
    FOREIGN KEY (student_id) REFERENCES users(id)
);
CREATE SEQUENCE IF NOT EXISTS self_study_plans_seq START WITH 1 INCREMENT BY 50;

-- Bảng in_class_plans
CREATE TABLE IF NOT EXISTS in_class_plans (
    id BIGSERIAL PRIMARY KEY,
    "date" DATE,
    lesson_learned TEXT,
    self_assessment INTEGER,
    difficulties TEXT,
    plan_to_improve TEXT,
    problem_solved BOOLEAN,
    module_id BIGINT,
    student_id BIGINT,
    semester SMALLINT NOT NULL CHECK (semester IN (1, 2, 3, 4, 5, 6)),
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    FOREIGN KEY (module_id) REFERENCES modules(id),
    FOREIGN KEY (student_id) REFERENCES users(id)
);
CREATE SEQUENCE IF NOT EXISTS in_class_plans_seq START WITH 1 INCREMENT BY 50;

-- Bảng semester_goals
CREATE TABLE IF NOT EXISTS semester_goals (
    id BIGSERIAL PRIMARY KEY,
    modules_id BIGINT NOT NULL,
    student_id BIGINT NOT NULL,
    student_expected_course TEXT NOT NULL,
    student_expected_teacher TEXT NOT NULL,
    student_expected_themselves TEXT NOT NULL,
    student_evaluation TEXT,
    teacher_evaluation TEXT,
    semester SMALLINT NOT NULL CHECK (semester IN (1, 2, 3, 4, 5, 6)),
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    FOREIGN KEY (modules_id) REFERENCES modules(id),
    FOREIGN KEY (student_id) REFERENCES users(id)
);
CREATE SEQUENCE IF NOT EXISTS semester_goals_seq START WITH 1 INCREMENT BY 50;

-- Bảng timetables
CREATE TABLE IF NOT EXISTS timetables (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    "description" TEXT,
    "start" TIMESTAMP NOT NULL,
    "end" TIMESTAMP NOT NULL,
    all_day BOOLEAN NOT NULL DEFAULT false,
    color VARCHAR(255),
    module_id BIGINT,
    plan_id BIGINT,
    "type" VARCHAR(10) CHECK ("type" IN ('in_class', 'self_study')),
    semester SMALLINT CHECK (semester IN (1, 2, 3, 4, 5, 6)),
    user_id BIGINT NOT NULL,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (module_id) REFERENCES modules(id) ON DELETE SET NULL
);
CREATE SEQUENCE IF NOT EXISTS timetables_seq START WITH 1 INCREMENT BY 50;

-- Bảng certificates
CREATE TABLE IF NOT EXISTS certificates (
    id BIGSERIAL PRIMARY KEY,
    image_key VARCHAR(255),
    module VARCHAR(50) NOT NULL,
    date DATE NOT NULL,
    "description" TEXT NOT NULL,
    student_id BIGINT NOT NULL,
    semester SMALLINT NOT NULL CHECK (semester IN (1, 2, 3, 4, 5, 6)),
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES users(id)
);
CREATE SEQUENCE IF NOT EXISTS certificates_seq START WITH 1 INCREMENT BY 50;

