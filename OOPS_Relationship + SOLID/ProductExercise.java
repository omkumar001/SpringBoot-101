class Productt  {
    private final String id;
    private final String name;
    private final double price;
    private final double discountPercentage;
    private final String imageUrl;

    Productt(String id, String name, double price, double discountPercentage, String imageUrl) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.discountPercentage = discountPercentage;
        this.imageUrl = imageUrl;
    }
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
    public double getDiscountPercentage() {
        return discountPercentage;
    }
    public String getImageUrl() {
        return imageUrl;
    }
}

class ProductRepositoryy {
    public void createProduct(Productt product) {
        System.out.println("Creating product in database : " + product.getName());
    }
    public void updateProduct(Productt product) {
        System.out.println("Updating product in database : " + product.getName());
    }

    public Productt getProductById(String id) {
        // Simulating fetching product from database
        return new Productt(id, "Sample Product", 100.0, 10.0, "sample.jpg");
    }

    public Productt getProductByName(String name) {
        // Simulating fetching product from database
        return new Productt("1", name, 100.0, 10.0, "sample.jpg");
    }
}

class ProductImageServicee {
    public void uploadImage(Productt product) {
        System.out.println("Uploading image for product  (" + product.getName() + ") with image URL : " + product.getImageUrl());
    }
}

class InventoryServicee {
    public void updateInventory(Productt product) {
        System.out.println("Updating inventory for product : " + product.getName());
    }
}

class PriceCalculationServicee {
    public double calculateDiscountedPrice(Productt product) {
        double discountedPrice = product.getPrice() - (product.getPrice() * product.getDiscountPercentage() / 100);
        System.out.println("Calculating final price for product (" + product.getName() + ") with discounted price : " + discountedPrice);
        return discountedPrice;
    }
}

class ProductSearchServicee {
    private final ProductRepositoryy productRepository;
    ProductSearchServicee(ProductRepositoryy productRepository) {
        this.productRepository = productRepository;
    }

    public Productt searchProductById(String id) {
        return productRepository.getProductById(id);
    }
    public Productt searchProductByName(String name) {
        return productRepository.getProductByName(name);
    }
}

interface Notificationn {
    public void notify(String message);
}

class EmailServicee implements Notificationn {
    @Override
    public void notify(String message) {
        System.out.println("Sending email : " + message);
    }
}

class SMSServicee implements Notificationn {
    @Override
    public void notify(String message) {
        System.out.println("Sending SMS : " + message);
    }
}

class PushNotificationServicee implements Notificationn {
    @Override
    public void notify(String message) {
        System.out.println("Sending push notification : " + message);
    }
}

class NotificationServicee {
   private final Notificationn notification;
    NotificationServicee(Notificationn notification) {
        this.notification = notification;
    }
    //Currently supporting notfication through only email, but can be extended to support SMS and push notification in future.
    public void sendNotification(String message) {
        notification.notify(message);
    }
}

class ProductServicee {
    private final ProductRepositoryy productRepository;
    private final ProductImageServicee productImageService;
    private final InventoryServicee inventoryService;
    private final PriceCalculationServicee priceCalculationService;

    ProductServicee(ProductRepositoryy productRepository, ProductImageServicee productImageService,
                    InventoryServicee inventoryService, PriceCalculationServicee priceCalculationService) {
        this.productRepository = productRepository;
        this.productImageService = productImageService;
        this.inventoryService = inventoryService;
        this.priceCalculationService = priceCalculationService;
    }

    public void createProduct(Productt product) {
        productRepository.createProduct(product);
        productImageService.uploadImage(product);
        inventoryService.updateInventory(product);
        double discountedPrice = priceCalculationService.calculateDiscountedPrice(product);
        System.out.println("Product created (" + product.getName() + ") with discounted price: " + discountedPrice);
    }

    public void updateProduct(Productt product) {
        productRepository.updateProduct(product);
        System.out.println("Product updated: " + product.getName());
    }
}

public class ProductExercise {
    public static void main(String[] args) {
        ProductServicee productService = new ProductServicee(
                new ProductRepositoryy(),
                new ProductImageServicee(),
                new InventoryServicee(),
                new PriceCalculationServicee()
            );
        Productt product = new Productt("1", "Laptop", 1000.0, 10.0, "laptop.jpg");
        productService.createProduct(product);
        productService.updateProduct(product);
    }
}


/*
Here’s the improved architecture represented as a table :

## Improved Architecture

| **Layer**                     | **Component**                | **Responsibility**                          |
|-------------------------------|------------------------------|---------------------------------------------|
| **Product Application Layer** | **ProductService**           | Coordinates product creation and updates.   |
|                               | **ProductRepository**        | Handles persistence (database operations).  |
|                               | **ProductImageService**      | Manages image uploads.                      |
|                               | **InventoryService**         | Handles stock management.                   |
|                               | **PriceCalculationService**  | Manages pricing logic.                      |
| **Indep. App. Capabilities**  | **ProductSearchService**     | Provides search and filtering functionality.|
|                               | **PromotionService**         | Manages promotional workflows.              |
| **Notification Infrastruct.** | **NotificationService**      | Provides a notification abstraction layer.  |
|                               | **Email / SMS / Push**       | Implements specific notification channels.  |
 */