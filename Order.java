public class Order {
    private MenuItem item;
    private int quantity;

    public Order(MenuItem item, int quantity){
        this.item = item;
        this.quantity = quantity;
    }

    public MenuItem getItem(){
        return item;
    }

    public void setItem(MenuItem newItem){
        item = newItem;
    }

    public int getQuantity(){
        return quantity;
    }

    public void setQuantity(int newQuantity){
        quantity = newQuantity;
    }

    public void printInfo() {
        System.out.println("Order:" + quantity + " x " + item.getName());
        System.out.println("Total:" + (item.getPrice() * quantity) + " KZT");
    }
}
