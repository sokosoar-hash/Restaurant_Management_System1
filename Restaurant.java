public class Restaurant {
    private String name;
    private String address;

    public Restaurant(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName(){
        return name;
    }

    public void setName(String newName) {
        name = newName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String newAddress){
        address = newAddress;
    }

    public void printInfo() {
        System.out.println("Restaurant: " + name + ", address: " + address);
    }
}
