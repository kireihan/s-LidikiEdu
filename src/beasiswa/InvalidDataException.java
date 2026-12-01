package beasiswa;

/** Dilempar saat data masukan tidak valid. */
public class InvalidDataException extends RuntimeException {
    public InvalidDataException(String message) { super(message); }
}
