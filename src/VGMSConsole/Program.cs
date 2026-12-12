using Microsoft.Data.Sqlite;
using VGMSConsole.Data;
using VGMSConsole.Services;

string connectionString = "Data Source=vgms.db";

// Setup database
using (var connection = new SqliteConnection(connectionString))
{
    connection.Open();
    using var cmd = connection.CreateCommand();
    cmd.CommandText = """
        CREATE TABLE IF NOT EXISTS Products (
            Id            INTEGER PRIMARY KEY AUTOINCREMENT,
            Name          TEXT NOT NULL,
            SellingPrice  REAL NOT NULL,
            PurchasePrice REAL NOT NULL,
            Stock         INTEGER DEFAULT 0,
            IsActive      INTEGER DEFAULT 1
        );
        """;
    cmd.ExecuteNonQuery();
}

// Wire layers together
var repository = new ProductRepository(connectionString);
var service = new ProductService(repository);

// Add a product
service.AddProduct("Rice", sellingPrice: 110m, purchasePrice: 99.50m, stock: 100);
service.AddProduct("Sugar", sellingPrice: 50m, purchasePrice: 45m, stock: 200);

// Display all products
var products = service.GetAllProducts();
Console.WriteLine("=== VGMS Products ===");
foreach (var p in products)
    Console.WriteLine($"[{p.Id}] {p.Name} | Sell: {p.SellingPrice} | Buy: {p.PurchasePrice} | Stock: {p.Stock}");
