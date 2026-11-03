package com.sportradar.mbs.sdk.entities.response;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = AccountDetailsInformResponse.class, name = "account-details-inform-reply"),
        @JsonSubTypes.Type(value = AccountInterventionInformResponse.class, name = "account-intervention-inform-reply"),
        @JsonSubTypes.Type(value = AccountLimitInformResponse.class, name = "account-limit-inform-reply"),
        @JsonSubTypes.Type(value = AccountLimitReachedInformResponse.class, name = "account-limit-reached-inform-reply"),
        @JsonSubTypes.Type(value = AccountStatusInformResponse.class, name = "account-status-inform-reply"),
        @JsonSubTypes.Type(value = AutoCashoutCancelResponse.class, name = "auto-cashout-cancel-reply"),
        @JsonSubTypes.Type(value = AutoCashoutResponse.class, name = "auto-cashout-reply"),
        @JsonSubTypes.Type(value = BalanceChangeInformResponse.class, name = "balance-change-inform-reply"),
        @JsonSubTypes.Type(value = CampaignOptinResponse.class, name = "campaign-optin-reply"),
        @JsonSubTypes.Type(value = CampaignOptoutResponse.class, name = "campaign-optout-reply"),
        @JsonSubTypes.Type(value = CancelAckResponse.class, name = "cancel-ack-reply"),
        @JsonSubTypes.Type(value = CancelResponse.class, name = "cancel-reply"),
        @JsonSubTypes.Type(value = CashoutAckResponse.class, name = "cashout-ack-reply"),
        @JsonSubTypes.Type(value = CashoutBuildResponse.class, name = "cashout-build-reply"),
        @JsonSubTypes.Type(value = CashoutBuildSubscriptionResponse.class, name = "cashout-build-subscription-reply"),
        @JsonSubTypes.Type(value = CashoutInformAckResponse.class, name = "cashout-inform-ack-reply"),
        @JsonSubTypes.Type(value = CashoutInformResponse.class, name = "cashout-inform-reply"),
        @JsonSubTypes.Type(value = CashoutPlacementAckResponse.class, name = "cashout-placement-ack-reply"),
        @JsonSubTypes.Type(value = CashoutPlacementResponse.class, name = "cashout-placement-reply"),
        @JsonSubTypes.Type(value = CashoutResponse.class, name = "cashout-reply"),
        @JsonSubTypes.Type(value = CashoutSuggestionResponse.class, name = "cashout-suggestion-reply"),
        @JsonSubTypes.Type(value = CasinoSessionsResponse.class, name = "casino-sessions-inform-reply"),
        @JsonSubTypes.Type(value = DepositInformResponse.class, name = "deposit-inform-reply"),
        @JsonSubTypes.Type(value = ErrorResponse.class, name = "error-reply"),
        @JsonSubTypes.Type(value = ExtSettlementAckResponse.class, name = "ext-settlement-ack-reply"),
        @JsonSubTypes.Type(value = ExtSettlementResponse.class, name = "ext-settlement-reply"),
        @JsonSubTypes.Type(value = LoginInformResponse.class, name = "login-inform-reply"),
        @JsonSubTypes.Type(value = ManualReviewResponse.class, name = "manual-review-reply"),
        @JsonSubTypes.Type(value = MaxStakeResponse.class, name = "max-stake-reply"),
        @JsonSubTypes.Type(value = PayoutModifierSettlementResponse.class, name = "payout-modifier-settlement-reply"),
        @JsonSubTypes.Type(value = RegistrationInformResponse.class, name = "registration-inform-reply"),
        @JsonSubTypes.Type(value = TicketAckResponse.class, name = "ticket-ack-reply"),
        @JsonSubTypes.Type(value = TicketBuildResponse.class, name = "ticket-build-reply"),
        @JsonSubTypes.Type(value = TicketInformResponse.class, name = "ticket-inform-reply"),
        @JsonSubTypes.Type(value = TicketResponse.class, name = "ticket-reply"),
        @JsonSubTypes.Type(value = WithdrawalInformResponse.class, name = "withdrawal-inform-reply")
})
public abstract class ContentResponse {

    public static AccountDetailsInformResponse.Builder newAccountDetailsInformResponseBuilder() {
        return AccountDetailsInformResponse.newBuilder();
    }

    public static AccountInterventionInformResponse.Builder newAccountInterventionInformResponseBuilder() {
        return AccountInterventionInformResponse.newBuilder();
    }

    public static AccountLimitInformResponse.Builder newAccountLimitInformResponseBuilder() {
        return AccountLimitInformResponse.newBuilder();
    }

    public static AccountLimitReachedInformResponse.Builder newAccountLimitReachedInformResponseBuilder() {
        return AccountLimitReachedInformResponse.newBuilder();
    }

    public static AccountStatusInformResponse.Builder newAccountStatusInformResponseBuilder() {
        return AccountStatusInformResponse.newBuilder();
    }

    public static AutoCashoutCancelResponse.Builder newAutoCashoutCancelResponseBuilder() {
        return AutoCashoutCancelResponse.newBuilder();
    }

    public static AutoCashoutResponse.Builder newAutoCashoutResponseBuilder() {
        return AutoCashoutResponse.newBuilder();
    }

    public static BalanceChangeInformResponse.Builder newBalanceChangeInformResponseBuilder() {
        return BalanceChangeInformResponse.newBuilder();
    }

    public static CampaignOptinResponse.Builder newCampaignOptinResponseBuilder() {
        return CampaignOptinResponse.newBuilder();
    }

    public static CampaignOptoutResponse.Builder newCampaignOptoutResponseBuilder() {
        return CampaignOptoutResponse.newBuilder();
    }

    public static CancelAckResponse.Builder newCancelAckResponseBuilder() {
        return CancelAckResponse.newBuilder();
    }

    public static CancelResponse.Builder newCancelResponseBuilder() {
        return CancelResponse.newBuilder();
    }

    public static CashoutAckResponse.Builder newCashoutAckResponseBuilder() {
        return CashoutAckResponse.newBuilder();
    }

    public static CashoutBuildResponse.Builder newCashoutBuildResponseBuilder() {
        return CashoutBuildResponse.newBuilder();
    }

    public static CashoutBuildSubscriptionResponse.Builder newCashoutBuildSubscriptionResponseBuilder() {
        return CashoutBuildSubscriptionResponse.newBuilder();
    }

    public static CashoutInformAckResponse.Builder newCashoutInformAckResponseBuilder() {
        return CashoutInformAckResponse.newBuilder();
    }

    public static CashoutInformResponse.Builder newCashoutInformResponseBuilder() {
        return CashoutInformResponse.newBuilder();
    }

    public static CashoutPlacementAckResponse.Builder newCashoutPlacementAckResponseBuilder() {
        return CashoutPlacementAckResponse.newBuilder();
    }

    public static CashoutPlacementResponse.Builder newCashoutPlacementResponseBuilder() {
        return CashoutPlacementResponse.newBuilder();
    }

    public static CashoutResponse.Builder newCashoutResponseBuilder() {
        return CashoutResponse.newBuilder();
    }

    public static CashoutSuggestionResponse.Builder newCashoutSuggestionResponseBuilder() {
        return CashoutSuggestionResponse.newBuilder();
    }

    public static CasinoSessionsResponse.Builder newCasinoSessionsResponseBuilder() {
        return CasinoSessionsResponse.newBuilder();
    }

    public static DepositInformResponse.Builder newDepositInformResponseBuilder() {
        return DepositInformResponse.newBuilder();
    }

    public static ErrorResponse.Builder newErrorResponseBuilder() {
        return ErrorResponse.newBuilder();
    }

    public static ExtSettlementAckResponse.Builder newExtSettlementAckResponseBuilder() {
        return ExtSettlementAckResponse.newBuilder();
    }

    public static ExtSettlementResponse.Builder newExtSettlementResponseBuilder() {
        return ExtSettlementResponse.newBuilder();
    }

    public static LoginInformResponse.Builder newLoginInformResponseBuilder() {
        return LoginInformResponse.newBuilder();
    }

    public static ManualReviewResponse.Builder newManualReviewResponseBuilder() {
        return ManualReviewResponse.newBuilder();
    }

    public static MaxStakeResponse.Builder newMaxStakeResponseBuilder() {
        return MaxStakeResponse.newBuilder();
    }

    public static PayoutModifierSettlementResponse.Builder newPayoutModifierSettlementResponseBuilder() {
        return PayoutModifierSettlementResponse.newBuilder();
    }

    public static RegistrationInformResponse.Builder newRegistrationInformResponseBuilder() {
        return RegistrationInformResponse.newBuilder();
    }

    public static TicketAckResponse.Builder newTicketAckResponseBuilder() {
        return TicketAckResponse.newBuilder();
    }

    public static TicketBuildResponse.Builder newTicketBuildResponseBuilder() {
        return TicketBuildResponse.newBuilder();
    }

    public static TicketInformResponse.Builder newTicketInformResponseBuilder() {
        return TicketInformResponse.newBuilder();
    }

    public static TicketResponse.Builder newTicketResponseBuilder() {
        return TicketResponse.newBuilder();
    }

    public static WithdrawalInformResponse.Builder newWithdrawalInformResponseBuilder() {
        return WithdrawalInformResponse.newBuilder();
    }

}
