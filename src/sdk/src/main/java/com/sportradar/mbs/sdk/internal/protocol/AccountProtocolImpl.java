package com.sportradar.mbs.sdk.internal.protocol;

import com.sportradar.mbs.sdk.entities.request.AccountDetailsInformRequest;
import com.sportradar.mbs.sdk.entities.request.AccountInterventionInformRequest;
import com.sportradar.mbs.sdk.entities.request.AccountLimitInformRequest;
import com.sportradar.mbs.sdk.entities.request.AccountLimitReachedInformRequest;
import com.sportradar.mbs.sdk.entities.request.AccountStatusInformRequest;
import com.sportradar.mbs.sdk.entities.request.LoginInformRequest;
import com.sportradar.mbs.sdk.entities.request.RegistrationInformRequest;
import com.sportradar.mbs.sdk.entities.response.AccountDetailsInformResponse;
import com.sportradar.mbs.sdk.entities.response.AccountInterventionInformResponse;
import com.sportradar.mbs.sdk.entities.response.AccountLimitInformResponse;
import com.sportradar.mbs.sdk.entities.response.AccountLimitReachedInformResponse;
import com.sportradar.mbs.sdk.entities.response.AccountStatusInformResponse;
import com.sportradar.mbs.sdk.entities.response.LoginInformResponse;
import com.sportradar.mbs.sdk.entities.response.RegistrationInformResponse;
import com.sportradar.mbs.sdk.protocol.AccountProtocol;

import java.util.concurrent.CompletableFuture;

/**
 * Implementation of the {@link AccountProtocol} interface. Handles communication with the protocol engine to process
 * various account-related requests asynchronously.
 */
public class AccountProtocolImpl implements AccountProtocol {

    /**
     * The operator identifier.
     */
    private final long operatorId;
    /**
     * The protocol engine responsible for executing requests.
     */
    private final ProtocolEngine engine;

    /**
     * Constructs an instance of {@code AccountProtocolImpl} with the specified protocol engine.
     *
     * @param engine The protocol engine used for executing requests.
     */
    public AccountProtocolImpl(final long operatorId, final ProtocolEngine engine) {
        this.operatorId = operatorId;
        this.engine = engine;
    }

    /**
     * Sends an account status inform request asynchronously.
     *
     * @param request The request object containing account details.
     * @return A CompletableFuture representing the account status response.
     */
    @Override
    public CompletableFuture<AccountStatusInformResponse> sendStatusInformAsync(
            AccountStatusInformRequest request) {
        return engine.execute(this.operatorId, "account-status-inform", request, AccountStatusInformResponse.class);
    }

    /**
     * Sends a limit inform request asynchronously.
     *
     * @param request The request object containing limit details.
     * @return A CompletableFuture representing the limit inform response.
     */
    @Override
    public CompletableFuture<AccountLimitInformResponse> sendLimitInformAsync(
            AccountLimitInformRequest request) {
        return engine.execute(this.operatorId, "account-limit-inform", request, AccountLimitInformResponse.class);
    }

    /**
     * Sends a limit reached inform request asynchronously.
     *
     * @param request The request object indicating a limit has been reached.
     * @return A CompletableFuture representing the limit reached inform response.
     */
    @Override
    public CompletableFuture<AccountLimitReachedInformResponse> sendLimitReachedInformAsync(
            AccountLimitReachedInformRequest request) {
        return engine.execute(this.operatorId, "account-limit-reached-inform", request, AccountLimitReachedInformResponse.class);
    }

    /**
     * Sends an intervention inform request asynchronously.
     *
     * @param request The request object containing intervention details.
     * @return A CompletableFuture representing the intervention inform response.
     */
    @Override
    public CompletableFuture<AccountInterventionInformResponse> sendInterventionInformAsync(
            AccountInterventionInformRequest request) {
        return engine.execute(this.operatorId, "account-intervention-inform", request, AccountInterventionInformResponse.class);
    }

    /**
     * Sends a login inform request asynchronously.
     *
     * @param request The request object containing login details.
     * @return A CompletableFuture representing the login inform response.
     */
    @Override
    public CompletableFuture<LoginInformResponse> sendLoginInformAsync(LoginInformRequest request) {
        return engine.execute(this.operatorId, "login-inform", request, LoginInformResponse.class);
    }

    /**
     * Sends an account details inform request asynchronously.
     *
     * @param request The request object containing account details.
     * @return A CompletableFuture representing the account details inform response.
     */
    @Override
    public CompletableFuture<AccountDetailsInformResponse> sendAccountDetailsInformAsync(
            AccountDetailsInformRequest request) {
        return engine.execute(this.operatorId, "account-details-inform", request,
                AccountDetailsInformResponse.class);
    }

    /**
     * Sends a registration inform request asynchronously.
     *
     * @param request The request object containing registration details.
     * @return A CompletableFuture representing the registration inform response.
     */
    @Override
    public CompletableFuture<RegistrationInformResponse> sendRegistrationInformAsync(
            RegistrationInformRequest request) {
        return engine.execute(this.operatorId, "registration-inform", request,
                RegistrationInformResponse.class);
    }
}
