CREATE TABLE IF NOT EXISTS Exercise (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name VARCHAR(128) UNIQUE NOT NULL,
    description TEXT,
    image VARCHAR(255),
    difficulty INTEGER NOT NULL DEFAULT 1,
    canUseReps BOOLEAN NOT NULL DEFAULT 1
);

CREATE TABLE IF NOT EXISTS Muscle (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name VARCHAR(128) UNIQUE NOT NULL
);

INSERT OR IGNORE INTO Muscle(name) VALUES
    ('Pectorals'), ('Biceps'), ('Triceps'), ('Quadriceps'), ('Hamstrings'),
    ('Glutes'), ('Back muscles'), ('Abdominal'), ('Trapezius'),
    ('Deltoids'),  ('Forearms'), ('Calves');

CREATE TABLE IF NOT EXISTS ExerciseMuscle (
    exerciseId INTEGER,
    muscleId INTEGER,
    PRIMARY KEY (exerciseId, muscleId),
    FOREIGN KEY (exerciseId) REFERENCES Exercise(id) ON DELETE CASCADE,
    FOREIGN KEY (muscleId) REFERENCES Muscle(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS Program (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name VARCHAR(128) UNIQUE NOT NULL,
    description TEXT,
    difficulty INTEGER NOT NULL DEFAULT 1,
    image VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS ProfileProgram (
    profileId INTEGER,
    programId INTEGER,
    PRIMARY KEY (profileId, programId),
    FOREIGN KEY (profileId) REFERENCES Profile(id) ON DELETE CASCADE,
    FOREIGN KEY (programId) REFERENCES Program(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS ProgramExercise (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    programId INTEGER,
    exerciseId INTEGER,
    numberOfReps INTEGER,
    pauseBetweenReps INTEGER,
    unity VARCHAR(128),
    UNIQUE (id, programId, exerciseId),
    FOREIGN KEY (programId) REFERENCES Program(id) ON DELETE CASCADE,
    FOREIGN KEY (exerciseId) REFERENCES Exercise(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS Profile (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nickname VARCHAR(128) UNIQUE NOT NULL,
    password VARCHAR(128) NOT NULL,
    age INTEGER,
    weight INTEGER,
    height INTEGER,
    maxPushUps INTEGER DEFAULT 0,
    maxPullUps INTEGER DEFAULT 0,
    maxCrunches INTEGER DEFAULT 0
);

PRAGMA foreign_keys=on;
