using Microsoft.Data.Sqlite;
using VGMSConsole.Models;

namespace VGMSConsole.Data;

public class ProductRepository
{
    private readonly string _connectionString;

    public ProductRepository(string connectionString)
    {
        _connectionString = connectionString;
    }

    public void Add(Product product)
    {
        using var connection = new SqliteConnection(_connectionString);
        connection.Open();
        using var cmd = connection.CreateCommand();
        cmd.CommandText = """
            INSERT INTO Products (Name, SellingPrice, PurchasePrice, Stock)
            VALUES (@name, @sellingPrice, @purchasePrice, @stock);
            """;
        cmd.Parameters.AddWithValue("@name", product.Name);
        cmd.Parameters.AddWithValue("@sellingPrice", product.SellingPrice);
        cmd.Parameters.AddWithValue("@purchasePrice", product.PurchasePrice);
        cmd.Parameters.AddWithValue("@stock", product.Stock);
        cmd.ExecuteNonQuery();
    }

    public List<Product> GetAll()
    {
        var products = new List<Product>();
        using var connection = new SqliteConnection(_connectionString);
        connection.Open();
        using var cmd = connection.CreateCommand();
        cmd.CommandText = "SELECT Id, Name, SellingPrice, PurchasePrice, Stock FROM Products;";
        using var reader = cmd.ExecuteReader();
        while (reader.Read())
        {
            products.Add(new Product
            {
                Id = reader.GetInt32(0),
                Name = reader.GetString(1),
                SellingPrice = reader.GetDecimal(2),
                PurchasePrice = reader.GetDecimal(3),
                Stock = reader.GetInt32(4)
            });
        }
        return products;
    }
}
