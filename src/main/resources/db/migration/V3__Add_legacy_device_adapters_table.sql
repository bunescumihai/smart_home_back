CREATE TABLE legacy_device_adapters (
    id BIGINT PRIMARY KEY REFERENCES smart_devices(id) ON DELETE CASCADE,
    legacy_device_id VARCHAR(255) NOT NULL,
    legacy_device_name VARCHAR(255) NOT NULL
);

