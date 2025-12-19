public class Main {
    public static void main(String[] args){

        Restaurant myRestaurant = new Restaurant("Assem.nyam.nyam", "Astana");
        MenuItem pizza = new MenuItem("Pizza", 5000);
        MenuItem sushi = new MenuItem("Sushi", 4000);
        Order order1 = new Order(pizza, 2);
        Order order2 = new Order(sushi, 3);

        myRestaurant.printInfo();
        System.out.println();

        pizza.printInfo();
        sushi.printInfo();
        System.out.println();

        order1.printInfo();
        order2.printInfo();
        System.out.println();

        System.out.println("Restaurant name:" + myRestaurant.getName());
        System.out.println("Pizza price:" + pizza.getPrice());
        System.out.println("Order 1 quantity:" + order1.getQuantity());
        System.out.println();

        System.out.println("Old restaurant name:" + myRestaurant.getName());
        myRestaurant.setName("Assem.love.nyam.nyam");
        System.out.println("new Restaurant name:" + myRestaurant.getName());
        System.out.println();

        if (pizza.getPrice() > sushi.getPrice()){
            System.out.println("Pizza price is greater than Sushi price");
        } else {
            System.out.println("Sushi price is greater then Pizza price");
        }

        if (order1.getQuantity() > order2.getQuantity()) {
            System.out.println("Order 1 has more items than Order 2");
        } else if (order1.getQuantity() < order2.getQuantity()){
            System.out.println("Order 2 has more items than Order 1");
        } else {
            System.out.println("Both orders have the same quantity");

        }

    }
}