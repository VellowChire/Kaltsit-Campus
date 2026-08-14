package com.mxchip.sdk.nordicmesh.transport;

/* JADX INFO: loaded from: classes6.dex */
public class ConfigCompositionDataGet extends ConfigMessage {
    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getOpCode() {
        return 32776;
    }

    public ConfigCompositionDataGet() {
        assembleMessageParameters();
    }

    public void assembleMessageParameters() {
        this.mParameters = new byte[]{-1};
    }
}
