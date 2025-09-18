CREATE TABLE level(
    id UUID NOT NULL PRIMARY KEY,
    number SMALLINT NOT NULL UNIQUE
);

CREATE TABLE radical(
    id UUID NOT NULL PRIMARY KEY,
    ideogram VARCHAR(2) NOT NULL UNIQUE,
    meaning VARCHAR(20) NOT NULL,
    level_id UUID NOT NULL REFERENCES level(id)
);

CREATE TABLE kanji(
    id UUID NOT NULL PRIMARY KEY,
    ideogram VARCHAR(2) NOT NULL UNIQUE,
    meaning VARCHAR(15) NOT NULL,
    reading VARCHAR(5) NOT NULL,
    onyomi VARCHAR(15),
    kunyomi VARCHAR(15),
    secondary_meanings VARCHAR(30),
    level_id UUID NOT NULL REFERENCES level(id)
);

CREATE TABLE vocabulary(
    id UUID NOT NULL PRIMARY KEY,
    meaning VARCHAR(15) NOT NULL,
    ideogram VARCHAR(10) NOT NULL UNIQUE,
    reading VARCHAR(10) NOT NULL,
    word_type VARCHAR(20) NOT NULL,
    secondary_meanings VARCHAR(30),
    secondary_readings VARCHAR(20),
    level_id UUID NOT NULL REFERENCES level(id)
);

CREATE TABLE sentence(
    id UUID NOT NULL PRIMARY KEY,
    sentence VARCHAR(30) NOT NULL UNIQUE,
    translation VARCHAR(60) NOT NULL UNIQUE,
    vocabulary_id UUID NOT NULL REFERENCES vocabulary(id)
);

CREATE TABLE kanji_radical(
    kanji_id UUID NOT NULL,
    radical_id UUID NOT NULL,
    CONSTRAINT pk_kanji_radical PRIMARY KEY(kanji_id, radical_id)
);

ALTER TABLE kanji_radical ADD CONSTRAINT fk_kanji_radical_on_kanji FOREIGN KEY (kanji_id) REFERENCES kanji(id);
ALTER TABLE kanji_radical ADD CONSTRAINT fk_kanji_radical_on_radical FOREIGN KEY (radical_id) REFERENCES radical(id);

CREATE TABLE kanji_vocabulary(
    kanji_id UUID NOT NULL,
    vocabulary_id UUID NOT NULL,
    CONSTRAINT pk_kanji_vocabulary PRIMARY KEY(kanji_id, vocabulary_id)
);

ALTER TABLE kanji_vocabulary ADD CONSTRAINT fk_kanji_vocabulary_on_kanji FOREIGN KEY (kanji_id) REFERENCES kanji(id);
ALTER TABLE kanji_vocabulary ADD CONSTRAINT fk_kanji_vocabulary_on_vocabulary FOREIGN KEY (vocabulary_id) REFERENCES vocabulary(id);