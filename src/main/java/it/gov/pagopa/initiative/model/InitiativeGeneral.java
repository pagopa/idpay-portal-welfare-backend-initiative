package it.gov.pagopa.initiative.model;


import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.*;

import java.time.LocalDate;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@Builder
public class InitiativeGeneral {

    private Long budgetCents;
    private BeneficiaryTypeEnum beneficiaryType;
    private String familyUnitComposition;
    private Boolean beneficiaryKnown;
    private Long beneficiaryBudgetFixedCents;
    /**
     * Start of period of spending funds in an initiative
     */
    private LocalDate startDate;
    /**
     * End of period of spending funds in an initiative
     */
    private LocalDate endDate;
    /**
     * Start of period of participation/adhesion in an initiative
     */
    private LocalDate rankingStartDate;
    /**
     * End of period of participation/adhesion in an initiative
     */
    private LocalDate rankingEndDate;
    private Boolean rankingEnabled;
    private Map<String, String> descriptionMap;
    private Map<String, Long> productTypeBudgetCents;
    /**
     * Validity in days of the extended-authorization voucher (nullable)
     */
    private Integer voucherDurationDays;
    private Boolean dynamicVoucherEnabled;
    private Integer authorizationExpirationMinutes;
    /**
     * Maximum number of purchases on the same budget: null or greater than 1 means multi-purchase,
     * 1 single-use. Published to idpay-reward-calculator, which stores it in reward_rule.
     */
    private Long maxTrx;
    /**
     * Label identifying the program/series the initiative belongs to
     */
    private String initiativeSeries;
    /**
     * Whether the initiative requires checking past onboardings
     */
    private Boolean checkPastOnboardingsSeries;

    private String pdfVoucherTemplate;

    private String pdfLogoURL;


    /**
     * Gets or Sets beneficiaryType
     */
    public enum BeneficiaryTypeEnum {

        PF("PF"), PG("PG"), NF("NF");

        private final String value;

        BeneficiaryTypeEnum(String value) {
            this.value = value;
        }

        @Override
        @JsonValue
        public String toString() {
            return String.valueOf(value);
        }

        @JsonCreator
        public static BeneficiaryTypeEnum fromValue(String text) {
            for (BeneficiaryTypeEnum b : BeneficiaryTypeEnum.values()) {
                if (String.valueOf(b.value).equals(text)) {
                    return b;
                }
            }
            return null;
        }
    }
}
