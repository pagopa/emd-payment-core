package it.gov.pagopa.emd.payment.dto;


import it.gov.pagopa.emd.payment.enums.AuthenticationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.HashMap;

/**
 * Data Transfer Object representing a TPP entity.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TppDTO {
    private String tppId;
    private String entityId;
    private String businessName;
    private String messageUrl;
    private String authenticationUrl;
    private AuthenticationType authenticationType;
    private Boolean state;
    private LocalDateTime creationDate;
    private LocalDateTime lastUpdateDate;
    private String pspDenomination;
    private HashMap<String, AgentLink> agentLinks;
    private Boolean isPaymentEnabled;
}

