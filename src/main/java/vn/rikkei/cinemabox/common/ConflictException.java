package vn.rikkei.cinemabox.common;

/** Ném ra khi dữ liệu bị trùng hoặc xung đột trạng thái. GlobalExceptionHandler chuyển thành 409 CONFLICT. */
public class ConflictException extends RuntimeException {

    public ConflictException(String message) {
        super(message);
    }
}
