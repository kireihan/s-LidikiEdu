package beasiswa;

/** Dilempar saat NIM yang sama didaftarkan dua kali. */
public class DuplicateApplicantException extends RuntimeException {
    public DuplicateApplicantException(String id) { super("Pelamar dengan ID " + id + " sudah terdaftar"); }
}
