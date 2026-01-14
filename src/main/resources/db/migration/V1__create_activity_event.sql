CREATE TABLE activity_event (
    id          uuid PRIMARY KEY,
    user_id     uuid NOT NULL,
    type        varchar(32) NOT NULL,
    occurred_on date NOT NULL,
    details     jsonb NOT NULL DEFAULT '{}'::jsonb,
    created_at  timestamptz NOT NULL DEFAULT now()
);

-- Optional: for v1 "one daily event per user"
CREATE UNIQUE INDEX ux_activity_event_user_day
ON activity_event(user_id, occurred_on);

CREATE INDEX ix_activity_event_user_occurred_on
ON activity_event(user_id, occurred_on);
