package it.gov.pagopa.initiative.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class InitiativeResponse {
    private String initiativeId;
    private String initiativeName;
    private String organizationName;
    private String status;
    private LocalDate startDate;
    private LocalDate endDate;
    private String onboardStatus;
    private List<String> atecoCodes;
    private boolean merchantsBlacklist;
}