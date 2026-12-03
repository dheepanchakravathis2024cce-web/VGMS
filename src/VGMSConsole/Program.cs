using Microsoft.Data.Sqlite;

string dbPath = "vgms.db";
string connectionString = $"Data Source={dbPath}";

using var connection = new SqliteConnection(connectionString);
connection.Open();

// Create Products table if it doesn't exist
string createTable = """
    CREATE TABLE IF NOT EXISTS Products (
        Id           INTEGER PRIMARY KEY AUTOINCREMENT,
        Name         TEXT NOT NULL,
        SellingPrice REAL NOT NULL,
        Stock        INTEGER DEFAULT 0
    );
    """;

using var createCmd = connection.CreateCommand();
createCmd.CommandText = createTable;
createCmd.ExecuteNonQuery();

// Insert a test product
using var insertCmd = connection.CreateCommand();
insertCmd.CommandText = """
    INSERT INTO Products (Name, SellingPrice, Stock)
    VALUES (@name, @price, @stock);
    """;
insertCmd.Parameters.AddWithValue("@name", "Rice");
insertCmd.Parameters.AddWithValue("@price", 99.50);
insertCmd.Parameters.AddWithValue("@stock", 100);
insertCmd.ExecuteNonQuery();

// Read products back
using var selectCmd = connection.CreateCommand();
selectCmd.CommandText = "SELECT Id, Name, SellingPrice, Stock FROM Products;";
using var reader = selectCmd.ExecuteReader();

Console.WriteLine("=== Products in Database ===");
while (reader.Read())
{
    Console.WriteLine($"Id: {reader["Id"]} | Name: {reader["Name"]} | Price: {reader["SellingPrice"]} | Stock: {reader["Stock"]}");
}
