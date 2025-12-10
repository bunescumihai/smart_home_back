INSERT INTO smart_devices (name, device_type, brand, power_on, location) VALUES
('Living Room Main Light', 'LIGHT', 'GOOGLE_HOME', false, 'Living Room'),
('Bedroom Light', 'LIGHT', 'GOOGLE_HOME', false, 'Bedroom'),
('Kitchen Light', 'LIGHT', 'GOOGLE_HOME', false, 'Kitchen');

INSERT INTO lights (id, brightness, color)
SELECT id, 100, 'warm white' FROM smart_devices WHERE device_type = 'LIGHT' AND brand = 'GOOGLE_HOME';

INSERT INTO smart_devices (name, device_type, brand, power_on, location) VALUES
('Main Thermostat', 'THERMOSTAT', 'AMAZON_ALEXA', false, 'Hallway'),
('Front Door Camera', 'SECURITY_CAMERA', 'AMAZON_ALEXA', false, 'Front Door'),
('Coffee Maker Plug', 'SMART_PLUG', 'AMAZON_ALEXA', false, 'Kitchen');

INSERT INTO thermostats (id, target_temperature, current_temperature, mode)
SELECT id, 22.0, 20.0, 'AUTO' FROM smart_devices WHERE device_type = 'THERMOSTAT';

INSERT INTO security_cameras (id, recording, motion_detection_enabled, resolution, night_vision_enabled)
SELECT id, false, true, 2160, true FROM smart_devices WHERE device_type = 'SECURITY_CAMERA';

INSERT INTO smart_plugs (id, power_consumption, schedule_enabled)
SELECT id, 0.0, true FROM smart_devices WHERE device_type = 'SMART_PLUG';

INSERT INTO smart_devices (name, device_type, brand, power_on, location) VALUES
('Garage Light', 'LIGHT', 'APPLE_HOMEKIT', false, 'Garage'),
('Backyard Camera', 'SECURITY_CAMERA', 'APPLE_HOMEKIT', false, 'Backyard');

INSERT INTO lights (id, brightness, color)
SELECT id, 90, 'daylight' FROM smart_devices WHERE device_type = 'LIGHT' AND brand = 'APPLE_HOMEKIT';

INSERT INTO security_cameras (id, recording, motion_detection_enabled, resolution, night_vision_enabled)
SELECT id, false, true, 1080, true FROM smart_devices WHERE device_type = 'SECURITY_CAMERA' AND brand = 'APPLE_HOMEKIT';

INSERT INTO automation_routines (name, description, enabled) VALUES
('Good Morning', 'Wake up routine with gradual lighting and comfortable temperature', true),
('Good Night', 'Sleep routine with all lights off and security enabled', true),
('Leaving Home', 'Energy saving mode and security activation', true);

-- Add device actions for "Good Morning" routine
INSERT INTO device_actions (routine_id, device_id, action, action_value, execution_order, delay_seconds)
SELECT
    (SELECT id FROM automation_routines WHERE name = 'Good Morning'),
    (SELECT id FROM smart_devices WHERE name = 'Living Room Main Light'),
    'SET_BRIGHTNESS', '30', 0, 0;

INSERT INTO device_actions (routine_id, device_id, action, action_value, execution_order, delay_seconds)
SELECT
    (SELECT id FROM automation_routines WHERE name = 'Good Morning'),
    (SELECT id FROM smart_devices WHERE name = 'Living Room Main Light'),
    'SET_BRIGHTNESS', '100', 1, 5;

INSERT INTO device_actions (routine_id, device_id, action, action_value, execution_order, delay_seconds)
SELECT
    (SELECT id FROM automation_routines WHERE name = 'Good Morning'),
    (SELECT id FROM smart_devices WHERE name = 'Main Thermostat'),
    'TURN_ON', NULL, 2, 0;

INSERT INTO device_actions (routine_id, device_id, action, action_value, execution_order, delay_seconds)
SELECT
    (SELECT id FROM automation_routines WHERE name = 'Good Morning'),
    (SELECT id FROM smart_devices WHERE name = 'Main Thermostat'),
    'SET_TEMPERATURE', '22.0', 3, 0;

INSERT INTO device_actions (routine_id, device_id, action, action_value, execution_order, delay_seconds)
SELECT
    (SELECT id FROM automation_routines WHERE name = 'Good Morning'),
    (SELECT id FROM smart_devices WHERE name = 'Coffee Maker Plug'),
    'TURN_ON', NULL, 4, 0;

