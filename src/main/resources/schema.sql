-- ============================
-- USERS TABLE
-- ============================
CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ============================
-- CATEGORIES TABLE
-- ============================
CREATE TABLE categories (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) UNIQUE NOT NULL,
    description TEXT
);

-- ============================
-- TAGS TABLE
-- ============================
CREATE TABLE tags (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) UNIQUE NOT NULL
);

-- ============================
-- FAQ TABLE
-- ============================
CREATE TABLE faqs (
    id SERIAL PRIMARY KEY,
    question TEXT NOT NULL,
    answer TEXT,
    category_id INT NOT NULL,
    created_by INT NOT NULL,
    updated_by INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_faq_category FOREIGN KEY (category_id)
        REFERENCES categories (id) ON DELETE CASCADE,

    CONSTRAINT fk_faq_created_by FOREIGN KEY (created_by)
        REFERENCES users (id) ON DELETE SET NULL,

    CONSTRAINT fk_faq_updated_by FOREIGN KEY (updated_by)
        REFERENCES users (id) ON DELETE SET NULL
);

-- ============================
-- FAQ_TAGS (Many-to-Many)
-- ============================
CREATE TABLE faq_tags (
    faq_id INT NOT NULL,
    tag_id INT NOT NULL,

    PRIMARY KEY (faq_id, tag_id),

    CONSTRAINT fk_faq_tags_faq FOREIGN KEY (faq_id)
        REFERENCES faqs (id) ON DELETE CASCADE,

    CONSTRAINT fk_faq_tags_tag FOREIGN KEY (tag_id)
        REFERENCES tags (id) ON DELETE CASCADE
);

-- ============================
-- INDEXES (performance)
-- ============================
CREATE INDEX idx_faq_category ON faqs (category_id);
CREATE INDEX idx_faq_created_by ON faqs (created_by);
CREATE INDEX idx_faq_question_search ON faqs USING GIN (to_tsvector('english', question));
CREATE INDEX idx_faq_answer_search ON faqs USING GIN (to_tsvector('english', answer));
