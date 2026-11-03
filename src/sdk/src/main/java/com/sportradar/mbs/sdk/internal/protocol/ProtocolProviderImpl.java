package com.sportradar.mbs.sdk.internal.protocol;

import com.sportradar.mbs.sdk.protocol.AccountProtocol;
import com.sportradar.mbs.sdk.protocol.BalanceProtocol;
import com.sportradar.mbs.sdk.protocol.CampaignProtocol;
import com.sportradar.mbs.sdk.protocol.GamingProtocol;
import com.sportradar.mbs.sdk.protocol.ProtocolProvider;
import com.sportradar.mbs.sdk.protocol.TicketProtocol;

public class ProtocolProviderImpl implements ProtocolProvider {

    private final TicketProtocol ticketProtocol;
    private final AccountProtocol accountProtocol;
    private final BalanceProtocol balanceProtocol;
    private final GamingProtocol gamingProtocol;
    private final CampaignProtocol campaignProtocol;

    public ProtocolProviderImpl(final long operatorId, final ProtocolEngine engine) {
        this.ticketProtocol = new TicketProtocolImpl(operatorId, engine);
        this.accountProtocol = new AccountProtocolImpl(operatorId, engine);
        this.balanceProtocol = new BalanceProtocolImpl(operatorId, engine);
        this.gamingProtocol = new GamingProtocolImpl(operatorId, engine);
        this.campaignProtocol = new CampaignProtocolImpl(operatorId, engine);
    }

    @Override
    public TicketProtocol getTicketProtocol() {
        return ticketProtocol;
    }

    @Override
    public AccountProtocol getAccountProtocol() {
        return accountProtocol;
    }

    @Override
    public BalanceProtocol getBalanceProtocol() {
        return balanceProtocol;
    }

    @Override
    public GamingProtocol getGamingProtocol() {
        return gamingProtocol;
    }

    @Override
    public CampaignProtocol getCampaignProtocol() {
        return campaignProtocol;
    }
}
