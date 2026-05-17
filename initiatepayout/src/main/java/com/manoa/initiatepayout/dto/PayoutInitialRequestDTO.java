package com.manoa.initiatepayout.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

@Schema(description = "Payout request payload")
public record PayoutInitialRequestDTO(

        @Valid
        @Schema(description = "Beneficiary details")
        BeneficiaryDetails beneficiaryDetails,

        @Schema(description = "Purpose of payout", example = "SALARY")
        @NotBlank
        String purpose,

        @Schema(description = "Amount to be paid", example = "150.75")
        @NotNull
        @Positive
        Number amount,

        @Schema(description = "Currency code (ISO 4217)", example = "EUR")
        @NotBlank
        String currency,

        @Schema(description = "Transaction description", example = "Invoice payment")
        @Size(max = 255)
        String transaction_description
        ) {

    // ---------------- NESTED RECORDS ----------------

    @Schema(description = "Beneficiary information")
    public record BeneficiaryDetails(
            @Valid
            Address address,

            @Valid
            @Schema(description = "Destination details")
            DestinationDetails DestinationDetails,

            @Schema(example = "John Doe")
            @NotBlank
            String name,

            @Schema(example = "INDIVIDUAL")
            @NotBlank
            String type
    ) {}

    @Schema(description = "Destination information")
    public record DestinationDetails(

            @Schema(example = "bank")
            @NotBlank
            String type,

            @Schema(description = "bank")
            Bank bank
    ) {}

    @Schema(description = "Bank codes")
    public record Bank(
            @Schema(description = "Bank codes")
            BankCodes BankCodes,

            @Valid
            @Schema(example = "1140668456987")
            String AccountNumber,

            @Valid
            @Schema(example = "Bank of India")
            String bankName,

            @Schema(example = "ES")
            String country,

            @Schema(description = "Currency code (ISO 4217)", example = "EUR")
            @NotBlank
            String currency
    ) {}

    @Schema(description = "Address information")
    public record Address(

            @Schema(example = "123 Main Street")
            String line1,

            @Schema(example = "Madrid")
            String state,

            @Schema(example = "ES")
            String country,

            @Schema(example = "28001")
            String postal_code
    ) {}

    @Schema(description = "Bank codes")
    public record BankCodes(

            @Schema(example = "ABCD1234")
            String ifsc_code
    ) {}
}