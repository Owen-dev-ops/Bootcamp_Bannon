-- Uncomment if need to rerun script
-- DROP DATABASE IF EXISTS car_dealership;

/*
CREATE DATABASE car_dealership;
USE car_dealership;

-- Create tables
CREATE TABLE Dealerships(
    DealershipID INT AUTO_INCREMENT PRIMARY KEY,
    NAME VARCHAR(50) NOT NULL,
    Address VARCHAR(50) NOT NULL,
    Phone VARCHAR(12) NOT NULL
);

CREATE TABLE Vehicles(
    Vin VARCHAR(17) PRIMARY KEY,
    DealershipID INT NOT NULL,
    Year INT,
    Make VARCHAR(50),
    Model VARCHAR(50),
    VehicleType VARCHAR(50),
    Color VARCHAR(50),
    Odometer INT,
    SalePrice DECIMAL(50, 2),
    Sold BOOLEAN,
    FOREIGN KEY(DealershipID) REFERENCES Dealerships(DealershipID)
);

CREATE TABLE Inventories(
    DealershipID INT NOT NULL,
    Vin VARCHAR(17) NOT NULL,
    FOREIGN KEY(DealershipID) REFERENCES Dealerships(DealershipID),
    FOREIGN KEY(Vin) REFERENCES Vehicles(Vin)
);

CREATE TABLE Sales_Contracts(
    SalesContractID INT AUTO_INCREMENT PRIMARY KEY,
    DealershipID INT NOT NULL,
    Vin VARCHAR(17) NOT NULL,
    ContractDate DATE,
    CustomerName VARCHAR(50),
    TotalPrice DECIMAL(50, 2),
    SalesTax DECIMAL(50, 2),
    RecordingFee DECIMAL(50, 2),
    ProcessingFee DECIMAL(50, 2),
    MonthlyPayment DECIMAL(50, 2),
    AnnualRate DECIMAL(50, 2),
    NumMonths DECIMAL(50, 2),
    isFinancing BOOLEAN,
    FOREIGN KEY(DealershipID) REFERENCES Dealerships(DealershipID),
    FOREIGN KEY(Vin) REFERENCES Vehicles(Vin)
);

CREATE TABLE Lease_Contracts(
    LeaseContractID INT AUTO_INCREMENT PRIMARY KEY,
    DealershipID INT NOT NULL,
    Vin VARCHAR(17) NOT NULL,
    ContractDate Date,
    CustomerName VARCHAR(50),
    TotalPrice DECIMAL(50, 2),
    EndValue DECIMAL(50, 2),
    LeaseFee DECIMAL(50, 2),
    MonthlyPayment DECIMAL(50, 2),
    AnnualRate DECIMAL(50, 2),
    NumMonths DECIMAL(50, 2),
    FOREIGN KEY(DealershipID) REFERENCES Dealerships(DealershipID),
    FOREIGN KEY(Vin) REFERENCES Vehicles(Vin)
);

-- Insert data
INSERT INTO dealerships(Name, Address, Phone)
VALUES('D & B Used Cars', '111 Old Benbrook Rd', '817-555-5555'),
      ('Lone Star Motors',  '2415 W 7th St', '214-555-2311'),
      ('Coastal Auto Group', '605 Harbor Blvd', '361-555-8472');

INSERT INTO Vehicles(Vin, DealershipID, Year, Make, Model, VehicleType, Color, Odometer, SalePrice, Sold)
      -- Dealership 1
VALUES('10112', 1, 1993, 'Ford', 'Explorer', 'SUV', 'Red', 525123, 995.00, true),
      ('37846', 1, 2001, 'Ford', 'Ranger', 'truck', 'Yellow', 172544, 1005.00, true),
      ('44901', 1, 2012, 'Honda', 'Civic', 'car', 'Gray', 103221, 6995.00, false),
      ('44506', 1, 2000, 'Honda', 'Civic', 'car', 'Blue', 25025, 10000.00, false),
      ('44507', 1, 2002, 'Tesla', 'Model 3', 'car', 'White', 100520, 36049.00, false),
      -- Dealership 2
      ('52341', 2, 2015, 'Toyota',  'Camry', 'car', 'Silver', 68450, 15995.00, true),
      ('61288', 2, 2019, 'Toyota', 'RAV4', 'SUV', 'White', 31027, 24995.00, true),
      ('70455', 2, 2010, 'Chevrolet', 'Silverado', 'truck', 'Black',  158900, 12995.00,  false),
      ('81119', 2, 2017, 'Jeep', 'Wrangler', 'SUV', 'Green', 52390, 28750.00, false),
      ('93072', 2, 2008, 'Nissan', 'Altima', 'car', 'Blue', 174300, 6450.00, false),
      -- DealershipID = 3
      ('14263', 3, 2021, 'Tesla', 'Model 3', 'car', 'White', 12850, 38990.00, true),
      ('25894', 3, 2014, 'Mazda', 'CX-5', 'SUV', 'Gray', 87462, 14495.00, true),
      ('36407', 3, 2018, 'GMC', 'Sierra', 'truck', 'Red', 96118, 31450.00, false),
      ('47730', 3, 2011, 'Hyundai', 'Elantra', 'car', 'Silver', 191254, 5895.00, false),
      ('58913', 3, 2020, 'Subaru', 'Outback', 'SUV', 'Blue', 42177, 27995.00, false);

INSERT INTO Inventories(DealershipID, Vin)
VALUES(1, '10112'),
      (1, '37846'),
      (1, '44901'),
      (1, '44506'),
      (1, '44507'),
      (2, '52341'),
      (2, '61288'),
      (2, '70455'),
      (2, '81119'),
      (2, '93072'),
      (3, '14263'),
      (3, '25894'),
      (3, '36407'),
      (3, '47730'),
      (3, '58913');

INSERT INTO Sales_Contracts(DealershipID, Vin, ContractDate, CustomerName, TotalPrice, SalesTax, RecordingFee, ProcessingFee, MonthlyPayment, AnnualRate, NumMonths, isFinancing)
VALUES('1', '10112', '2026-11-04', 'Fred Wyatt', 1439.75, 49.75, 100.00, 295.00, NULL, NULL, NULL, false),
      ('1', '37846', '2026-11-09', 'Charles Westly', 1450.25, 50.25, 100.00, 295.00, 63.79, 5.25, 24, true),
      ('2', '52341', '2026-11-18', 'Ana Patel', 17389.75, 799.75, 100.00, 495.00, 394.59, 4.25, 48, true),
      ('2', '61288', '2024-05-02', 'Meghan Roy', 26839.75, 1249.75, 100, 495.00, NULL, NULL, NULL, false),
      ('3', '14263', '2020-01-01', 'Marcus Bell', 41534.50, 1949.50, 100.00, 495.00, 942.46, 4.25, 48, true),
      ('3', '25894', '2018-04-15', 'Anika Sharma', 15814.75, 724.75, 100.00, 495.00, NULL, NULL, NULL, false);

INSERT INTO Lease_Contracts(DealershipID, VIN, ContractDate, CustomerName, TotalPrice, EndValue, LeaseFee, MonthlyPayment, AnnualRate, NumMonths)
VALUES('1', '44901', '2026-12-02', 'Kevin Malinowski', 3987.15, 3497.50, 489.65, 117.72, 4.00, 36),
      ('2', '70455', '2026-08-07', 'Nikolai Petrov', 7407.15, 6497.50, 909.65, 218.69, 4.00, 36),
      ('3', '36407', '2015-03-24', 'Quinn Ashford', 17926.50, 15725.00, 2201.50, 529.26, 4.00, 36);


-- Get all dealerships
SELECT * FROM dealerships;

-- Find all vehicles for a specific dealership
SELECT d.DealershipID, v.Vin, v.Year, v.Make, v.Model, v.VehicleType, v.Color, v.Odometer, v.SalePrice, v.Sold
FROM dealerships d   
JOIN vehicles v ON d.DealershipID = v.DealershipID
WHERE d.DealershipID = 1;

-- Find a car by VIN
SELECT *
FROM vehicles
WHERE Vin = 36407;

-- Find the dealership where a certain car is located, by VIN
SELECT * 
FROM dealerships 
WHERE DealershipID = (SELECT DealershipID 
                      FROM vehicles
                      WHERE Vin = 36407);

-- Find all Dealerships that have a certain car type (i.e. Red Ford Mustang)
SELECT d.DealershipID, d.Name, d.Address, d.Phone, v.Vin, v.Year, v.Make, v.Model, v.VehicleType, v.Color, v.Odometer, v.SalePrice, v.Sold
FROM dealerships d
JOIN vehicles v on d.DealershipID = v.DealershipID
WHERE v.color = 'Green' && v.Make = 'Jeep' && v.Model = 'Wrangler';

-- Get all sales information for a specific dealer for a specific date range
SELECT d.DealershipID, d.Name, d.Address, d.Phone, 'Sale' AS ContractType, sc.SalesContractID AS ContractID, sc.ContractDate, sc.Vin, sc.CustomerName, sc.TotalPrice, sc.SalesTax, sc.RecordingFee, sc.ProcessingFee, sc.MonthlyPayment, sc.AnnualRate, sc.NumMonths, sc.isFinancing, NULL AS EndValue, NULL AS LeaseFee
FROM dealerships d
JOIN sales_contracts sc on d.DealershipID = sc.DealershipID
WHERE d.DealershipID = 1 && sc.ContractDate BETWEEN '2025-01-01' AND '2026-12-31'
UNION ALL
SELECT d.DealershipID, d.Name, d.Address, d.Phone, 'Lease' AS ContractType, lc.LeaseContractID, lc.ContractDate, lc.Vin, lc.CustomerName, lc.TotalPrice, NULL, NULL, NULL, lc.MonthlyPayment, lc.AnnualRate, lc.NumMonths, NULL, lc.EndValue, lc.LeaseFee
FROM dealerships d
JOIN lease_contracts lc on d.DealershipID = lc.DealershipID
WHERE d.DealershipID = 1 && lc.ContractDate BETWEEN '2025-01-01' AND '2026-12-31';
*/
