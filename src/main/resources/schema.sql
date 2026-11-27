CREATE TABLE IF NOT EXISTS products (
                                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                                        name TEXT NOT NULL,
                                        qty INTEGER NOT NULL,
                                        in_stock BOOLEAN NOT NULL,
                                        unit_price REAL NOT NULL,
                                        discounted_price REAL DEFAULT 0,

                                        type TEXT NOT NULL,

    -- DigitalProduct
                                        download_url TEXT,
                                        file_size_mb REAL,

    -- PhysicalProduct
                                        weight_kg REAL,
                                        dimensions TEXT
);