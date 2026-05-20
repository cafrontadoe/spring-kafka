package com.manoa.initiatepayout.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Payout request payload")
public class PayoutInitialRequestDTO {

    @Valid
    @Schema(description = "Beneficiary details")
    private BeneficiaryDetails beneficiaryDetails;

    @Schema(description = "Purpose of payout", example = "SALARY")
    @NotBlank
    private String purpose;

    @Schema(description = "Amount to be paid", example = "150.75")
    @NotNull
    @Positive
    private Number amount;

    @Schema(description = "Currency code (ISO 4217)", example = "EUR")
    @NotBlank
    private String currency;

    @Schema(description = "Transaction description", example = "Invoice payment")
    @Size(max = 255)
    private String transaction_description;

    // ---------------- NESTED CLASSES ----------------

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @Schema(description = "Beneficiary information")
    public static class BeneficiaryDetails {

        @Valid
        private Address address;

        @Valid
        @Schema(description = "Destination details")
        private DestinationDetails destinationDetails;

        @Schema(example = "John Doe")
        @NotBlank
        private String name;

        @Schema(example = "INDIVIDUAL")
        @NotBlank
        private String type;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @Schema(description = "Destination information")
    public static class DestinationDetails {

        @Schema(example = "bank")
        @NotBlank
        private String type;

        @Schema(description = "bank")
        private Bank bank;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @Schema(description = "Bank codes")
    public static class Bank {

        @Schema(description = "Bank codes")
        private BankCodes bankCodes;

        @Valid
        @Schema(example = "1140668456987")
        private String accountNumber;

        @Valid
        @Schema(example = "Bank of India")
        private String bankName;

        @Schema(example = "ES")
        private String country;

        @Schema(description = "Currency code (ISO 4217)", example = "EUR")
        @NotBlank
        private String currency;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @Schema(description = "Address information")
    public static class Address {

        @Schema(example = "123 Main Street")
        private String line1;

        @Schema(example = "Madrid")
        private String state;

        @Schema(example = "ES")
        private String country;

        @Schema(example = "28001")
        private String postal_code;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @Schema(description = "Bank codes")
    public static class BankCodes {

        @Schema(example = "ABCD1234")
        private String ifsc_code;
    }
}