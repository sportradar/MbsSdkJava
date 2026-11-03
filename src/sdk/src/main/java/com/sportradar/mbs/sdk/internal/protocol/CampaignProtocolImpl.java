package com.sportradar.mbs.sdk.internal.protocol;

import com.sportradar.mbs.sdk.entities.request.CampaignOptinRequest;
import com.sportradar.mbs.sdk.entities.request.CampaignOptoutRequest;
import com.sportradar.mbs.sdk.entities.response.CampaignOptinResponse;
import com.sportradar.mbs.sdk.entities.response.CampaignOptoutResponse;
import com.sportradar.mbs.sdk.protocol.CampaignProtocol;

import java.util.concurrent.CompletableFuture;

/**
 * Implementation of the {@link CampaignProtocol} interface. Handles communication with the protocol
 * engine to process campaign opt-in and opt-out requests asynchronously.
 */
public class CampaignProtocolImpl implements CampaignProtocol {

    /**
     * The operator identifier.
     */
    private final long operatorId;
    /**
     * The protocol engine responsible for executing requests.
     */
    private final ProtocolEngine engine;

    /**
     * Constructs an instance of {@code CampaignProtocolImpl} with the specified protocol engine.
     *
     * @param engine The protocol engine used for executing requests.
     */
    public CampaignProtocolImpl(final long operatorId, final ProtocolEngine engine) {
        this.operatorId = operatorId;
        this.engine = engine;
    }

    /**
     * Sends a campaign opt-in request asynchronously.
     *
     * @param request The request object containing campaign opt-in details.
     * @return A CompletableFuture representing the campaign opt-in response.
     */
    @Override
    public CompletableFuture<CampaignOptinResponse> sendCampaignOptinAsync(
            CampaignOptinRequest request) {
        return engine.execute(this.operatorId, "campaign-optin", request, CampaignOptinResponse.class);
    }

    /**
     * Sends a campaign opt-out request asynchronously.
     *
     * @param request The request object containing campaign opt-out details.
     * @return A CompletableFuture representing the campaign opt-out response.
     */
    @Override
    public CompletableFuture<CampaignOptoutResponse> sendCampaignOptoutAsync(
            CampaignOptoutRequest request) {
        return engine.execute(this.operatorId, "campaign-optout", request,
                CampaignOptoutResponse.class);
    }
}
