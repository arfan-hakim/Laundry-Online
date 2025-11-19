package laundry.model;

public enum OrderStatus {
    PENDING,        // Pesanan baru dibuat, menunggu diproses
    IN_PROGRESS,    // Sedang dikerjakan (dicuci / disetrika)
    COMPLETED,      // Sudah selesai
    PAID,           // Sudah dibayar
    CANCELED,        // Pesanan dibatalkan
}
