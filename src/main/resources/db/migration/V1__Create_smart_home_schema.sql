CREATE TABLE smart_devices (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    device_type VARCHAR(50) NOT NULL,
    brand VARCHAR(50) NOT NULL,
    power_on BOOLEAN NOT NULL DEFAULT false,
    location VARCHAR(255),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE lights (
    id BIGINT PRIMARY KEY REFERENCES smart_devices(id) ON DELETE CASCADE,
    brightness INT DEFAULT 100,
    color VARCHAR(50) DEFAULT 'white'
);

CREATE TABLE thermostats (
    id BIGINT PRIMARY KEY REFERENCES smart_devices(id) ON DELETE CASCADE,
    target_temperature DOUBLE PRECISION DEFAULT 22.0,
    current_temperature DOUBLE PRECISION DEFAULT 20.0,
    mode VARCHAR(20) DEFAULT 'OFF'
);

CREATE TABLE security_cameras (
    id BIGINT PRIMARY KEY REFERENCES smart_devices(id) ON DELETE CASCADE,
    recording BOOLEAN DEFAULT false,
    motion_detection_enabled BOOLEAN DEFAULT true,
    resolution INT DEFAULT 1080,
    night_vision_enabled BOOLEAN DEFAULT true
);

CREATE TABLE smart_plugs (
    id BIGINT PRIMARY KEY REFERENCES smart_devices(id) ON DELETE CASCADE,
    power_consumption DOUBLE PRECISION DEFAULT 0.0,
    schedule_enabled BOOLEAN DEFAULT false,
    scheduled_on_time VARCHAR(10),
    scheduled_off_time VARCHAR(10)
);

CREATE TABLE automation_routines (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    description TEXT,
    enabled BOOLEAN NOT NULL DEFAULT true,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE device_actions (
    id BIGSERIAL PRIMARY KEY,
    routine_id BIGINT NOT NULL REFERENCES automation_routines(id) ON DELETE CASCADE,
    device_id BIGINT NOT NULL REFERENCES smart_devices(id) ON DELETE CASCADE,
    action VARCHAR(50) NOT NULL,
    action_value VARCHAR(255),
    execution_order INT NOT NULL,
    delay_seconds INT DEFAULT 0
);

CREATE INDEX idx_devices_type ON smart_devices(device_type);
CREATE INDEX idx_devices_brand ON smart_devices(brand);
CREATE INDEX idx_devices_location ON smart_devices(location);
CREATE INDEX idx_devices_power ON smart_devices(power_on);
CREATE INDEX idx_routines_enabled ON automation_routines(enabled);
CREATE INDEX idx_actions_routine ON device_actions(routine_id);
CREATE INDEX idx_actions_device ON device_actions(device_id);

