package dto;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public record TransferResponse(
        @JsonPropertyDescription("Ma giao dich duy nhat")
        String transactionId,

        @JsonPropertyDescription("Trang thai giao dich: SUCCESS hoac FAILED")
        String status,

        @JsonPropertyDescription("Thong bao chi tiet ket qua giao dich")
        String message
) {
}