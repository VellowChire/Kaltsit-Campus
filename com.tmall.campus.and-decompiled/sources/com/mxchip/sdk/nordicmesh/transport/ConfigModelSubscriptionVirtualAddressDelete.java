package com.mxchip.sdk.nordicmesh.transport;

import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public final class ConfigModelSubscriptionVirtualAddressDelete extends ConfigMessage {
    public final UUID labelUuid;

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getOpCode() {
        return 32801;
    }

    public UUID getLabelUuid() {
        return this.labelUuid;
    }
}
