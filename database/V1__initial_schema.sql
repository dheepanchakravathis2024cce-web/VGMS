-- VGMS Database Schema
-- Version 1 - Initial Schema

CREATE TABLE IF NOT EXISTS Categories (
    Id        INTEGER PRIMARY KEY AUTOINCREMENT,
    Name      TEXT NOT NULL,
    IsActive  INTEGER DEFAULT 1
);

CREATE TABLE IF NOT EXISTS Brands (
    Id        INTEGER PRIMARY KEY AUTOINCREMENT,
    Name      TEXT NOT NULL,
    IsActive  INTEGER DEFAULT 1
);

CREATE TABLE IF NOT EXISTS Units (
    Id        INTEGER PRIMARY KEY AUTOINCREMENT,
    Name      TEXT NOT NULL,
    IsActive  INTEGER DEFAULT 1
);

CREATE TABLE IF NOT EXISTS Suppliers (
    Id        INTEGER PRIMARY KEY AUTOINCREMENT,
    Name      TEXT NOT NULL,
    Phone     TEXT,
    Address   TEXT,
    IsActive  INTEGER DEFAULT 1
);

CREATE TABLE IF NOT EXISTS Products (
    Id            INTEGER PRIMARY KEY AUTOINCREMENT,
    Name          TEXT NOT NULL,
    CategoryId    INTEGER REFERENCES Categories(Id),
    BrandId       INTEGER REFERENCES Brands(Id),
    UnitId        INTEGER REFERENCES Units(Id),
    PurchasePrice REAL NOT NULL,
    SellingPrice  REAL NOT NULL,
    GstRate       REAL DEFAULT 0,
    Stock         INTEGER DEFAULT 0,
    ReorderLevel  INTEGER DEFAULT 10,
    IsActive      INTEGER DEFAULT 1
);

CREATE TABLE IF NOT EXISTS Purchases (
    Id          INTEGER PRIMARY KEY AUTOINCREMENT,
    SupplierId  INTEGER REFERENCES Suppliers(Id),
    Date        TEXT NOT NULL,
    TotalAmount REAL NOT NULL
);

CREATE TABLE IF NOT EXISTS PurchaseItems (
    Id         INTEGER PRIMARY KEY AUTOINCREMENT,
    PurchaseId INTEGER REFERENCES Purchases(Id),
    ProductId  INTEGER REFERENCES Products(Id),
    Quantity   INTEGER NOT NULL,
    Rate       REAL NOT NULL,
    GstAmount  REAL DEFAULT 0,
    Total      REAL NOT NULL
);

CREATE TABLE IF NOT EXISTS Sales (
    Id          INTEGER PRIMARY KEY AUTOINCREMENT,
    Date        TEXT NOT NULL,
    TotalAmount REAL NOT NULL,
    Discount    REAL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS SaleItems (
    Id        INTEGER PRIMARY KEY AUTOINCREMENT,
    SaleId    INTEGER REFERENCES Sales(Id),
    ProductId INTEGER REFERENCES Products(Id),
    Quantity  INTEGER NOT NULL,
    Rate      REAL NOT NULL,
    GstAmount REAL DEFAULT 0,
    Total     REAL NOT NULL
);

CREATE TABLE IF NOT EXISTS Users (
    Id       INTEGER PRIMARY KEY AUTOINCREMENT,
    Username TEXT NOT NULL,
    Password TEXT NOT NULL,
    Role     TEXT NOT NULL,
    IsActive INTEGER DEFAULT 1
);

CREATE TABLE IF NOT EXISTS StockAdjustments (
    Id        INTEGER PRIMARY KEY AUTOINCREMENT,
    ProductId INTEGER REFERENCES Products(Id),
    Date      TEXT NOT NULL,
    Quantity  INTEGER NOT NULL,
    Reason    TEXT
);
