package beasiswa;

/** Kelas abstrak untuk semua pengguna sistem (Abstraction). */
public abstract class Person {
    private final String id;
    private String name;
    private String email;

    protected Person(String id, String name, String email) {
        if (id == null || id.isBlank()) throw new InvalidDataException("ID tidak boleh kosong");
        setName(name);
        setEmail(email);
        this.id = id;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    public void setName(String name) {
        if (name == null || name.isBlank()) throw new InvalidDataException("Nama tidak boleh kosong");
        this.name = name.trim();
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) throw new InvalidDataException("Format email tidak valid: " + email);
        this.email = email.trim();
    }

    /** Method abstrak, diimplementasikan berbeda oleh subclass (Polymorphism). */
    public abstract String getRole();

    @Override
    public String toString() { return getRole() + "[" + id + "] " + name; }
}
