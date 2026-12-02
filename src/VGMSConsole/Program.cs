Console.WriteLine("=== VGMS Product Price Calculator ===");

Console.Write("Enter product name: ");
string name = Console.ReadLine() ?? "";

Console.Write("Enter price: ");
decimal price = decimal.Parse(Console.ReadLine() ?? "0");

Console.Write("Enter GST rate (e.g. 18): ");
decimal gstRate = decimal.Parse(Console.ReadLine() ?? "0");

decimal gstAmount = (price * gstRate) / 100;
decimal totalPrice = price + gstAmount;

Console.WriteLine("------------------------------");
Console.WriteLine("Product  : " + name);
Console.WriteLine("Price    : " + price);
Console.WriteLine("GST      : " + gstAmount);
Console.WriteLine("Total    : " + totalPrice);

if (totalPrice > 500m)
    Console.WriteLine("High value item!");
else
    Console.WriteLine("Regular item.");
