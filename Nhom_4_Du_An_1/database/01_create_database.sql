IF DB_ID(N'DAT_SNEAKER') IS NULL
    CREATE DATABASE DAT_SNEAKER;
GO
USE DAT_SNEAKER;
GO

IF OBJECT_ID('dbo.order_items', 'U') IS NOT NULL DROP TABLE dbo.order_items;
IF OBJECT_ID('dbo.customer_orders', 'U') IS NOT NULL DROP TABLE dbo.customer_orders;
IF OBJECT_ID('dbo.accounts', 'U') IS NOT NULL DROP TABLE dbo.accounts;
IF OBJECT_ID('dbo.products', 'U') IS NOT NULL DROP TABLE dbo.products;
GO

CREATE TABLE products (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    name NVARCHAR(200) NOT NULL,
    brand NVARCHAR(100) NOT NULL,
    category NVARCHAR(100) NOT NULL,
    price DECIMAL(18,2) NOT NULL,
    image_url NVARCHAR(1000),
    description NVARCHAR(MAX),
    sizes NVARCHAR(200) NOT NULL DEFAULT N'38,39,40,41,42,43',
    stock INT NOT NULL DEFAULT 0,
    featured BIT NOT NULL DEFAULT 0,
    created_at DATETIME2 NOT NULL DEFAULT SYSDATETIME()
);

CREATE TABLE accounts (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    full_name NVARCHAR(150) NOT NULL,
    username NVARCHAR(100) NOT NULL UNIQUE,
    email NVARCHAR(200) NOT NULL UNIQUE,
    password NVARCHAR(200) NOT NULL,
    role NVARCHAR(20) NOT NULL DEFAULT 'USER',
    created_at DATETIME2 NOT NULL DEFAULT SYSDATETIME()
);

CREATE TABLE customer_orders (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    account_id BIGINT NOT NULL,
    receiver_name NVARCHAR(150) NOT NULL,
    phone NVARCHAR(30) NOT NULL,
    address NVARCHAR(500) NOT NULL,
    note NVARCHAR(1000),
    total DECIMAL(18,2) NOT NULL,
    status NVARCHAR(40) NOT NULL DEFAULT N'Đang xử lý',
    created_at DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
    CONSTRAINT fk_orders_accounts FOREIGN KEY (account_id) REFERENCES accounts(id)
);

CREATE TABLE order_items (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    order_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    product_name NVARCHAR(200) NOT NULL,
    size INT NOT NULL,
    quantity INT NOT NULL,
    price DECIMAL(18,2) NOT NULL,
    CONSTRAINT fk_items_orders FOREIGN KEY (order_id) REFERENCES customer_orders(id),
    CONSTRAINT fk_items_products FOREIGN KEY (product_id) REFERENCES products(id)
);
GO
