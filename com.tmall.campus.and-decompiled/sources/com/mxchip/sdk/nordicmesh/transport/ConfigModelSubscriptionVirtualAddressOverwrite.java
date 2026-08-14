package com.mxchip.sdk.nordicmesh.transport;

import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public final class ConfigModelSubscriptionVirtualAddressOverwrite extends ConfigMessage {
    public final UUID labelUuid;

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getOpCode() {
        return 32802;
    }

    public UUID getLabelUuid() {
        return this.labelUuid;
    }
}
