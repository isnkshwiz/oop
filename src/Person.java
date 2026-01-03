public abstract class Person {
    private String name;

    public Person(String name) {
        setName(name);
    }

    public String getName() { return name; }

    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name cannot be empty");
        this.name = name.trim();
    }

    public abstract String role();
}

