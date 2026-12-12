using VGMSConsole.Data;
using VGMSConsole.Models;

namespace VGMSConsole.Services;

public class ProductService
{
    private readonly ProductRepository _repository;

    public ProductService(ProductRepository repository)
    {
        _repository = repository;
    }

    public void AddProduct(string name, decimal sellingPrice, decimal purchasePrice, int stock)
    {
        if (string.IsNullOrWhiteSpace(name))
            throw new ArgumentException("Product name cannot be empty.");
        if (sellingPrice <= 0 || purchasePrice <= 0)
            throw new ArgumentException("Price must be greater than zero.");

        _repository.Add(new Product
        {
            Name = name,
            SellingPrice = sellingPrice,
            PurchasePrice = purchasePrice,
            Stock = stock
        });
    }

    public List<Product> GetAllProducts() => _repository.GetAll();
}
