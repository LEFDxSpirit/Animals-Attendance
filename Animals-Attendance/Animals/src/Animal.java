public class Animal {
    private String name;
    public Animal(String name) {
        this.name = name;
    }
    public String toString() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int compareTo(Animal other){
        return name.compareTo(other.name);
    }
}
