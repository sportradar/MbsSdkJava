package com.sportradar.mbs.sdk.entities.request;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = AccountDetailsInformRequest.class, name = "account-details-inform"),
        @JsonSubTypes.Type(value = AccountInterventionInformRequest.class, name = "account-intervention-inform"),
        @JsonSubTypes.Type(value = AccountLimitInformRequest.class, name = "account-limit-inform"),
        @JsonSubTypes.Type(value = AccountLimitReachedInformRequest.class, name = "account-limit-reached-inform"),
        @JsonSubTypes.Type(value = AccountStatusInformRequest.class, name = "account-status-inform"),
        @JsonSubTypes.Type(value = AutoCashoutRequest.class, name = "auto-cashout"),
        @JsonSubTypes.Type(value = AutoCashoutCancelRequest.class, name = "auto-cashout-cancel"),
        @JsonSubTypes.Type(value = BalanceChangeInformRequest.class, name = "balance-change-inform"),
        @JsonSubTypes.Type(value = CampaignOptinRequest.class, name = "campaign-optin"),
        @JsonSubTypes.Type(value = CampaignOptoutRequest.class, name = "campaign-optout"),
        @JsonSubTypes.Type(value = CancelRequest.class, name = "cancel"),
        @JsonSubTypes.Type(value = CancelAckRequest.class, name = "cancel-ack"),
        @JsonSubTypes.Type(value = CashoutRequest.class, name = "cashout"),
        @JsonSubTypes.Type(value = CashoutAckRequest.class, name = "cashout-ack"),
        @JsonSubTypes.Type(value = CashoutBuildRequest.class, name = "cashout-build"),
        @JsonSubTypes.Type(value = CashoutBuildSubscriptionRequest.class, name = "cashout-build-subscription"),
        @JsonSubTypes.Type(value = CashoutInformRequest.class, name = "cashout-inform"),
        @JsonSubTypes.Type(value = CashoutInformAckRequest.class, name = "cashout-inform-ack"),
        @JsonSubTypes.Type(value = CashoutPlacementRequest.class, name = "cashout-placement"),
        @JsonSubTypes.Type(value = CashoutPlacementAckRequest.class, name = "cashout-placement-ack"),
        @JsonSubTypes.Type(value = CashoutSuggestionRequest.class, name = "cashout-suggestion"),
        @JsonSubTypes.Type(value = CasinoSessionsRequest.class, name = "casino-sessions-inform"),
        @JsonSubTypes.Type(value = DepositInformRequest.class, name = "deposit-inform"),
        @JsonSubTypes.Type(value = ExtSettlementRequest.class, name = "ext-settlement"),
        @JsonSubTypes.Type(value = ExtSettlementAckRequest.class, name = "ext-settlement-ack"),
        @JsonSubTypes.Type(value = LoginInformRequest.class, name = "login-inform"),
        @JsonSubTypes.Type(value = ManualReviewRequest.class, name = "manual-review"),
        @JsonSubTypes.Type(value = MaxStakeRequest.class, name = "max-stake"),
        @JsonSubTypes.Type(value = PayoutModifierSettlementRequest.class, name = "payout-modifier-settlement"),
        @JsonSubTypes.Type(value = RegistrationInformRequest.class, name = "registration-inform"),
        @JsonSubTypes.Type(value = TicketRequest.class, name = "ticket"),
        @JsonSubTypes.Type(value = TicketAckRequest.class, name = "ticket-ack"),
        @JsonSubTypes.Type(value = TicketBuildRequest.class, name = "ticket-build"),
        @JsonSubTypes.Type(value = TicketInformRequest.class, name = "ticket-inform"),
        @JsonSubTypes.Type(value = WithdrawalInformRequest.class, name = "withdrawal-inform")
})
public abstract class ContentRequest {

    public static AccountDetailsInformRequest.Builder newAccountDetailsInformRequestBuilder() {
        return AccountDetailsInformRequest.newBuilder();
    }

    public static AccountInterventionInformRequest.Builder newAccountInterventionInformRequestBuilder() {
        return AccountInterventionInformRequest.newBuilder();
    }

    public static AccountLimitInformRequest.Builder newAccountLimitInformRequestBuilder() {
        return AccountLimitInformRequest.newBuilder();
    }

    public static AccountLimitReachedInformRequest.Builder newAccountLimitReachedInformRequestBuilder() {
        return AccountLimitReachedInformRequest.newBuilder();
    }

    public static AccountStatusInformRequest.Builder newAccountStatusInformRequestBuilder() {
        return AccountStatusInformRequest.newBuilder();
    }

    public static AutoCashoutRequest.Builder newAutoCashoutRequestBuilder() {
        return AutoCashoutRequest.newBuilder();
    }

    public static AutoCashoutCancelRequest.Builder newAutoCashoutCancelRequestBuilder() {
        return AutoCashoutCancelRequest.newBuilder();
    }

    public static BalanceChangeInformRequest.Builder newBalanceChangeInformRequestBuilder() {
        return BalanceChangeInformRequest.newBuilder();
    }

    public static CampaignOptinRequest.Builder newCampaignOptinRequestBuilder() {
        return CampaignOptinRequest.newBuilder();
    }

    public static CampaignOptoutRequest.Builder newCampaignOptoutRequestBuilder() {
        return CampaignOptoutRequest.newBuilder();
    }

    public static CancelRequest.Builder newCancelRequestBuilder() {
        return CancelRequest.newBuilder();
    }

    public static CancelAckRequest.Builder newCancelAckRequestBuilder() {
        return CancelAckRequest.newBuilder();
    }

    public static CashoutRequest.Builder newCashoutRequestBuilder() {
        return CashoutRequest.newBuilder();
    }

    public static CashoutAckRequest.Builder newCashoutAckRequestBuilder() {
        return CashoutAckRequest.newBuilder();
    }

    public static CashoutBuildRequest.Builder newCashoutBuildRequestBuilder() {
        return CashoutBuildRequest.newBuilder();
    }

    public static CashoutBuildSubscriptionRequest.Builder newCashoutBuildSubscriptionRequestBuilder() {
        return CashoutBuildSubscriptionRequest.newBuilder();
    }

    public static CashoutInformRequest.Builder newCashoutInformRequestBuilder() {
        return CashoutInformRequest.newBuilder();
    }

    public static CashoutInformAckRequest.Builder newCashoutInformAckRequestBuilder() {
        return CashoutInformAckRequest.newBuilder();
    }

    public static CashoutPlacementRequest.Builder newCashoutPlacementRequestBuilder() {
        return CashoutPlacementRequest.newBuilder();
    }

    public static CashoutPlacementAckRequest.Builder newCashoutPlacementAckRequestBuilder() {
        return CashoutPlacementAckRequest.newBuilder();
    }

    public static CashoutSuggestionRequest.Builder newCashoutSuggestionRequestBuilder() {
        return CashoutSuggestionRequest.newBuilder();
    }

    public static CasinoSessionsRequest.Builder newCasinoSessionsRequestBuilder() {
        return CasinoSessionsRequest.newBuilder();
    }

    public static DepositInformRequest.Builder newDepositInformRequestBuilder() {
        return DepositInformRequest.newBuilder();
    }

    public static ExtSettlementRequest.Builder newExtSettlementRequestBuilder() {
        return ExtSettlementRequest.newBuilder();
    }

    public static ExtSettlementAckRequest.Builder newExtSettlementAckRequestBuilder() {
        return ExtSettlementAckRequest.newBuilder();
    }

    public static LoginInformRequest.Builder newLoginInformRequestBuilder() {
        return LoginInformRequest.newBuilder();
    }

    public static ManualReviewRequest.Builder newManualReviewRequestBuilder() {
        return ManualReviewRequest.newBuilder();
    }

    public static MaxStakeRequest.Builder newMaxStakeRequestBuilder() {
        return MaxStakeRequest.newBuilder();
    }

    public static PayoutModifierSettlementRequest.Builder newPayoutModifierSettlementRequestBuilder() {
        return PayoutModifierSettlementRequest.newBuilder();
    }

    public static RegistrationInformRequest.Builder newRegistrationInformRequestBuilder() {
        return RegistrationInformRequest.newBuilder();
    }

    public static TicketRequest.Builder newTicketRequestBuilder() {
        return TicketRequest.newBuilder();
    }

    public static TicketAckRequest.Builder newTicketAckRequestBuilder() {
        return TicketAckRequest.newBuilder();
    }

    public static TicketBuildRequest.Builder newTicketBuildRequestBuilder() {
        return TicketBuildRequest.newBuilder();
    }

    public static TicketInformRequest.Builder newTicketInformRequestBuilder() {
        return TicketInformRequest.newBuilder();
    }

    public static WithdrawalInformRequest.Builder newWithdrawalInformRequestBuilder() {
        return WithdrawalInformRequest.newBuilder();
    }

}
