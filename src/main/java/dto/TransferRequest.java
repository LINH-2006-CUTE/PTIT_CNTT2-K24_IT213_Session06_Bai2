package dto;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record TransferRequest(
        @NotNull(message = "ID tai khoan nguon khong duoc de trong")
        @Positive(message = "ID tai khoan nguon phai la so duong")
        @JsonPropertyDescription("ID tai khoan nguon cua nguoi dung dang dang nhap")
        Long senderAccountId,

        @NotBlank(message = "So tai khoan nhan khong duoc de trong")
        @Size(min = 6, max = 20, message = "So tai khoan nhan phai tu 6 den 20 ky tu")
        @JsonPropertyDescription("So tai khoan nguoi nhan")
        String receiverAccountNumber,

        @NotBlank(message = "Ma ngan hang khong duoc de trong")
        @Pattern(regexp = "^(VCB|TCB|MB|BIDV|CTG|ACB|VPB)$", message = "Ma ngan hang nhan khong hop le")
        @JsonPropertyDescription("Ma ngan hang nhan: VCB, TCB, MB, BIDV, CTG, ACB, VPB")
        String bankCode,

        @NotNull(message = "So tien chuyen khoan khong duoc de trong")
        @DecimalMin(value = "10000.00", inclusive = false, message = "So tien phai lon hon 10000 VND")
        @JsonPropertyDescription("So tien chuyen khoan lon hon 10000 VND")
        BigDecimal amount,

        @Size(max = 255, message = "Noi dung chuyen khoan toi da 255 ky tu")
        @JsonPropertyDescription("Noi dung chuyen khoan")
        String description
) {
}