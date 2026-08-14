package com.mxchip.sdk.nordicmesh.transport;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mxchip.sdk.nordicmesh.InternalTransportCallbacks;
import com.mxchip.sdk.nordicmesh.MeshStatusCallbacks;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class MeshMessageState implements LowerTransportLayerCallbacks {
    public int mDst;
    public InternalTransportCallbacks mInternalTransportCallbacks;
    public MeshMessage mMeshMessage;
    public MeshStatusCallbacks mMeshStatusCallbacks;
    public final MeshTransport mMeshTransport;
    public int mSrc;
    public final InternalMeshMsgHandlerCallbacks meshMessageHandlerCallbacks;
    public Message message;

    public MeshMessageState(@Nullable MeshMessage meshMessage, @NonNull MeshTransport meshTransport, @NonNull InternalMeshMsgHandlerCallbacks internalMeshMsgHandlerCallbacks, @NonNull InternalTransportCallbacks internalTransportCallbacks, @NonNull MeshStatusCallbacks meshStatusCallbacks) {
        this.mMeshMessage = meshMessage;
        if (meshMessage != null) {
            this.message = meshMessage.getMessage();
        }
        this.meshMessageHandlerCallbacks = internalMeshMsgHandlerCallbacks;
        this.mInternalTransportCallbacks = internalTransportCallbacks;
        this.mMeshStatusCallbacks = meshStatusCallbacks;
        this.mMeshTransport = meshTransport;
        meshTransport.setLowerTransportLayerCallbacks(this);
    }

    public MeshTransport getMeshTransport() {
        return this.mMeshTransport;
    }

    public MeshMessage getMeshMessage() {
        return this.mMeshMessage;
    }

    public void executeSend() {
        if (this.message.getNetworkLayerPdu().size() > 0) {
            for (int i = 0; i < this.message.getNetworkLayerPdu().size(); i++) {
                this.mInternalTransportCallbacks.onMeshPduCreated(this.mDst, this.message.getNetworkLayerPdu().get(i));
            }
        }
    }

    public final void executeResend(List<Integer> list) {
        if (this.message.getNetworkLayerPdu().size() <= 0 || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            int iIntValue = list.get(i).intValue();
            if (this.message.getNetworkLayerPdu().get(iIntValue) != null) {
                MeshLogger.debug("MeshMessageState", "Resending segment " + iIntValue + " : " + MeshParserUtils.bytesToHex(this.message.getNetworkLayerPdu().get(iIntValue), false));
                this.mInternalTransportCallbacks.onMeshPduCreated(this.mDst, this.mMeshTransport.createRetransmitMeshMessage(this.message, iIntValue).getNetworkLayerPdu().get(iIntValue));
            }
        }
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.LowerTransportLayerCallbacks
    public void onIncompleteTimerExpired() {
        MeshLogger.debug("MeshMessageState", "Incomplete timer has expired, all segments were not received!");
        InternalMeshMsgHandlerCallbacks internalMeshMsgHandlerCallbacks = this.meshMessageHandlerCallbacks;
        if (internalMeshMsgHandlerCallbacks != null) {
            internalMeshMsgHandlerCallbacks.onIncompleteTimerExpired(this.mDst);
        }
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.LowerTransportLayerCallbacks
    public void sendSegmentAcknowledgementMessage(ControlMessage controlMessage) {
        ControlMessage controlMessageCreateSegmentBlockAcknowledgementMessage = this.mMeshTransport.createSegmentBlockAcknowledgementMessage(controlMessage);
        MeshLogger.debug("MeshMessageState", "Sending acknowledgement: " + MeshParserUtils.bytesToHex(controlMessageCreateSegmentBlockAcknowledgementMessage.getNetworkLayerPdu().get(0), false));
        this.mInternalTransportCallbacks.onMeshPduCreated(controlMessageCreateSegmentBlockAcknowledgementMessage.getDst(), controlMessageCreateSegmentBlockAcknowledgementMessage.getNetworkLayerPdu().get(0));
    }

    public enum MessageState {
        PROXY_CONFIG_MESSAGE_STATE(500),
        CONFIG_MESSAGE_STATE(501),
        APPLICATION_MESSAGE_STATE(502),
        VENDOR_MODEL_ACKNOWLEDGED_STATE(1000),
        VENDOR_MODEL_UNACKNOWLEDGED_STATE(1001);

        private int state;

        MessageState(int i) {
            this.state = i;
        }

        public int getState() {
            return this.state;
        }
    }
}
