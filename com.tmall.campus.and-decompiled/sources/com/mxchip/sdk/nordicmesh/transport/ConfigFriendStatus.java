package com.mxchip.sdk.nordicmesh.transport;

import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;

/* JADX INFO: loaded from: classes6.dex */
public class ConfigFriendStatus extends ConfigStatusMessage {
    public static final String TAG = "ConfigFriendStatus";
    public boolean enable;

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getOpCode() {
        return 32785;
    }

    public ConfigFriendStatus(@NonNull AccessMessage accessMessage) {
        super(accessMessage);
        this.mParameters = accessMessage.getParameters();
        parseStatusParameters();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ConfigStatusMessage
    public void parseStatusParameters() {
        this.enable = MeshParserUtils.unsignedByteToInt(this.mParameters[0]) == 1;
        MeshLogger.debug(TAG, "Friend status: " + this.enable);
    }

    public boolean isEnable() {
        return this.enable;
    }
}
