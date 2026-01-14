CREATE TABLE IF NOT EXISTS activity_event (
    event_id UUID PRIMARY KEY,
    user_id UUID NOT NULL,

    occurred_at TIMESTAMPTZ NOT NULL,
    day DATE NOT NULL,

    type VARCHAR(32) NOT NULL,
    training_type VARCHAR(32),

    duration_minutes INTEGER,
    intensity INTEGER,

    notes TEXT,
    source VARCHAR(32) NOT NULL DEFAULT 'MANUAL',

    created_at TIMESTAMPTZ NOT NULL,
    version INTEGER NOT NULL DEFAULT 0
);

CREATE INDEX IF NOT EXISTS idx_activity_event_user_day
    ON activity_event (user_id, day);

CREATE INDEX IF NOT EXISTS idx_activity_event_user_occurred_at
    ON activity_event (user_id, occurred_at);
