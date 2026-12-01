package beasiswa;

/** Pengelola beasiswa yang memverifikasi dan menjalankan seleksi. */
public class Admin extends Person {
    public Admin(String id, String name, String email) { super(id, name, email); }
    @Override public String getRole() { return "ADMIN"; }
}
