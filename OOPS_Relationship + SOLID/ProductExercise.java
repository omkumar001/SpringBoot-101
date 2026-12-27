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
    public void searchProductById(Productt product) {
        System.out.println("Searching for product with id : " + product.getId());
    }
    public void searchProductByName(Productt product) {
        System.out.println("Searching for product with name : " + product.getName());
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
    public void sendNotification(String message) {
        notification.notify(message);
    }
}

class ProductServicee {
    private final ProductRepositoryy productRepository;
    private final ProductImageServicee productImageService;
    private final InventoryServicee inventoryService;
    private final PriceCalculationServicee priceCalculationService;
    private final ProductSearchServicee productSearchService;
    private final NotificationServicee notificationService;

    ProductServicee(ProductRepositoryy productRepository, ProductImageServicee productImageService,
                    InventoryServicee inventoryService, PriceCalculationServicee priceCalculationService,
                    ProductSearchServicee productSearchService, NotificationServicee notificationService) {
        this.productRepository = productRepository;
        this.productImageService = productImageService;
        this.inventoryService = inventoryService;
        this.priceCalculationService = priceCalculationService;
        this.productSearchService = productSearchService;
        this.notificationService = notificationService;
    }

    public void createProduct(Productt product) {
        productRepository.createProduct(product);
        productImageService.uploadImage(product);
        inventoryService.updateInventory(product);
        double discountedPrice = priceCalculationService.calculateDiscountedPrice(product);
        notificationService.sendNotification("Product created (" + product.getName() + ") with discounted price: " + discountedPrice);
    }

    public void updateProduct(Productt product) {
        productRepository.updateProduct(product);
        notificationService.sendNotification("Product updated: " + product.getName());
    }

    public void searchProductById(Productt product) {
        productSearchService.searchProductById(product);
    }

    public void searchProductByName(Productt product) {
        productSearchService.searchProductByName(product);
    }
}

public class ProductExercise {
    public static void main(String[] args) {
        ProductServicee productService = new ProductServicee(
                new ProductRepositoryy(),
                new ProductImageServicee(),
                new InventoryServicee(),
                new PriceCalculationServicee(),
                new ProductSearchServicee(),
                new NotificationServicee(new EmailServicee())
        );
        Productt product = new Productt("1", "Laptop", 1000.0, 10.0, "laptop.jpg");
        productService.createProduct(product);
        productService.updateProduct(product);
        productService.searchProductById(product);
        productService.searchProductByName(product);
    }
}
