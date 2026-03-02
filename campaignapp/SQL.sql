USE SMS_SYS;

CREATE TABLE IF NOT EXISTS campaign (
  campaign_id     BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  name            VARCHAR(150)    NOT NULL,
  channel         VARCHAR(150) NOT NULL,
  template        TEXT            NOT NULL,     -- store raw template, can move to separate table later
  schedule_time   DATETIME        NOT NULL,     -- in UTC ideally; convert at UI level
  status          VARCHAR(150) NOT NULL DEFAULT 'DRAFT',

  created_at      TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at      TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

  PRIMARY KEY (campaign_id),

  -- Useful indexes for scheduler & listings
  INDEX idx_campaign_status_time (status, schedule_time),
  INDEX idx_campaign_schedule_time (schedule_time),
  INDEX idx_campaign_channel (channel)
) ENGINE=InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci;
  
  CREATE TABLE IF NOT EXISTS user (
  user_id     BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  name        VARCHAR(150)    NOT NULL,
  phone       VARCHAR(15)     NOT NULL,         -- store E.164 like +9198..., or digits only as per your policy
  email       VARCHAR(254)    NULL,             -- 254 is the max practical email length

  created_at  TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at  TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

  PRIMARY KEY (user_id),

  -- Business rules (adjust if needed)
  UNIQUE KEY uq_user_phone (phone),
  UNIQUE KEY uq_user_email (email),

  -- Helpful indexes for lookups
  INDEX idx_user_name (name)
) ENGINE=InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci;
  
  CREATE TABLE IF NOT EXISTS delivery_log (
  log_id          BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  campaign_id     BIGINT UNSIGNED NOT NULL,
  user_id         BIGINT UNSIGNED NOT NULL,
  status          ENUM('SENT', 'FAILED') NOT NULL,  -- keep minimal per your spec; can add 'DELIVERED' later
  event_time      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

  -- Optional: store provider response for debugging (uncomment when you integrate providers)
  -- provider_message_id VARCHAR(100) NULL,
  -- provider_status     VARCHAR(50)  NULL,
  -- raw_response        JSON         NULL,

  PRIMARY KEY (log_id),

  -- Fast lookups in analytics
  INDEX idx_dl_campaign (campaign_id),
  INDEX idx_dl_user (user_id),
  INDEX idx_dl_campaign_user (campaign_id, user_id),
  INDEX idx_dl_time (event_time),

  CONSTRAINT fk_dl_campaign
    FOREIGN KEY (campaign_id)
    REFERENCES campaign (campaign_id)
    ON DELETE CASCADE
    ON UPDATE RESTRICT,

  CONSTRAINT fk_dl_user
    FOREIGN KEY (user_id)
    REFERENCES user (user_id)
    ON DELETE CASCADE
    ON UPDATE RESTRICT
) ENGINE=InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci;

ALTER TABLE campaign
MODIFY COLUMN channel VARCHAR(150);