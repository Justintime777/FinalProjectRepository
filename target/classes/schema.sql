--The Drop table if exists statement ensures that if the table already exists, it is deleted. That way, your starting with a clean slate and no conflicting data
DROP TABLE IF EXISTS vehicle_features;
DROP TABLE IF EXISTS vehicle;
DROP TABLE IF EXISTS feature;
DROP TABLE IF EXISTS brand;
DROP TABLE IF EXISTS `location`;



-- The create table statement will make new tables in your database with the following lines. AutoIncrement will make an Id automatically for user convenience
-- On delete cascade ensures that all child rows are deleted with the parent rows so that there's no left over data
CREATE TABLE location (
	location_id INT NOT NULL AUTO_INCREMENT,
	dealer_name VARCHAR(128) NOT NULL,
	`address` VARCHAR(256) NOT NULL,
	city VARCHAR(128) NOT NULL,
	state_name VARCHAR(128) NOT NULL,
	PRIMARY KEY (location_id)
);


CREATE TABLE brand (
    brand_id INT NOT NULL AUTO_INCREMENT,
    name VARCHAR(256) NOT NULL,
    PRIMARY KEY (brand_id)
);


CREATE TABLE feature (
    feature_id INT NOT NULL AUTO_INCREMENT,
    name VARCHAR(256) NOT NULL,
    description VARCHAR(512),
    PRIMARY KEY (feature_id)
);

CREATE TABLE vehicle (
    vehicle_id INT NOT NULL AUTO_INCREMENT,
    model VARCHAR(256) NOT NULL,
    vehicle_year INT NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    vehicle_condition ENUM('NEW','USED','CERTIFIED') NOT NULL,
    location_id INT NOT NULL,
    brand_id INT NOT NULL,
    PRIMARY KEY (vehicle_id),
    CONSTRAINT fk_vehicle_location FOREIGN KEY (location_id) REFERENCES location(location_id),
    CONSTRAINT fk_vehicle_brand FOREIGN KEY (brand_id) REFERENCES brand(brand_id)
        
);

CREATE TABLE vehicle_features (
    vehicle_id INT NOT NULL,
    feature_id INT NOT NULL,
    PRIMARY KEY (vehicle_id, feature_id),
    CONSTRAINT fk_vf_vehicle FOREIGN KEY (vehicle_id) REFERENCES vehicle(vehicle_id) ON DELETE CASCADE,
    CONSTRAINT fk_vf_feature FOREIGN KEY (feature_id) REFERENCES feature(feature_id) ON DELETE CASCADE
);