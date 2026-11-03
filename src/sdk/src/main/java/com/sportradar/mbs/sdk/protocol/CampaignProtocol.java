package com.sportradar.mbs.sdk.protocol;

import com.sportradar.mbs.sdk.entities.request.CampaignOptinRequest;
import com.sportradar.mbs.sdk.entities.request.CampaignOptoutRequest;
import com.sportradar.mbs.sdk.entities.response.CampaignOptinResponse;
import com.sportradar.mbs.sdk.entities.response.CampaignOptoutResponse;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

/**
 * Interface defining the campaign-related communication protocol. Provides synchronous and
 * asynchronous methods for campaign opt-in and opt-out requests.
 */
public interface CampaignProtocol {

    /**
     * Sends a campaign opt-in request synchronously.
     *
     * @param request The request object containing campaign opt-in details.
     * @return The campaign opt-in response.
     * @throws ExecutionException   If the computation threw an exception.
     * @throws InterruptedException If the current thread was interrupted while waiting.
     */
    default CampaignOptinResponse sendCampaignOptin(CampaignOptinRequest request)
            throws ExecutionException, InterruptedException {
        return this.sendCampaignOptinAsync(request).get();
    }

    /**
     * Sends a campaign opt-out request synchronously.
     *
     * @param request The request object containing campaign opt-out details.
     * @return The campaign opt-out response.
     * @throws ExecutionException   If the computation threw an exception.
     * @throws InterruptedException If the current thread was interrupted while waiting.
     */
    default CampaignOptoutResponse sendCampaignOptout(CampaignOptoutRequest request)
            throws ExecutionException, InterruptedException {
        return this.sendCampaignOptoutAsync(request).get();
    }

    /**
     * Sends a campaign opt-in request asynchronously.
     *
     * @param request The request object containing campaign opt-in details.
     * @return A CompletableFuture representing the campaign opt-in response.
     */
    CompletableFuture<CampaignOptinResponse> sendCampaignOptinAsync(CampaignOptinRequest request);

    /**
     * Sends a campaign opt-out request asynchronously.
     *
     * @param request The request object containing campaign opt-out details.
     * @return A CompletableFuture representing the campaign opt-out response.
     */
    CompletableFuture<CampaignOptoutResponse> sendCampaignOptoutAsync(CampaignOptoutRequest request);
}
