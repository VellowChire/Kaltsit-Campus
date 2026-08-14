package com.mxchip.sdk.nordicmesh.transport;

import android.content.Context;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mxchip.sdk.nordicmesh.ApplicationKey;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.utils.MeshAddress;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public final class MeshTransport extends NetworkLayer {
    public MeshTransport(@NonNull Context context) {
        this.mContext = context;
        initHandler();
    }

    public final void initHandler() {
        this.mHandler = new Handler(this.mContext.getMainLooper());
    }

    public final void setLowerTransportLayerCallbacks(@NonNull LowerTransportLayerCallbacks lowerTransportLayerCallbacks) {
        this.mLowerTransportLayerCallbacks = lowerTransportLayerCallbacks;
    }

    public final void setNetworkLayerCallbacks(@NonNull NetworkLayerCallbacks networkLayerCallbacks) {
        this.mNetworkLayerCallbacks = networkLayerCallbacks;
    }

    public final void setUpperTransportLayerCallbacks(@NonNull UpperTransportLayerCallbacks upperTransportLayerCallbacks) {
        this.mUpperTransportLayerCallbacks = upperTransportLayerCallbacks;
    }

    public final ControlMessage createSegmentBlockAcknowledgementMessage(ControlMessage controlMessage) {
        createLowerTransportControlPDU(controlMessage);
        createNetworkLayerPDU(controlMessage);
        return controlMessage;
    }

    public final AccessMessage createMeshMessage(int i, int i2, @Nullable Integer num, byte[] bArr, int i3, int i4, int i5, int i6, byte[] bArr2) {
        ProvisionedMeshNode node = this.mUpperTransportLayerCallbacks.getNode(i);
        int iIncrementSequenceNumber = node.incrementSequenceNumber();
        byte[] sequenceNumberBytes = MeshParserUtils.getSequenceNumberBytes(iIncrementSequenceNumber);
        MeshLogger.info("MeshTransport", "Src address: " + MeshAddress.formatAddress(i));
        MeshLogger.info("MeshTransport", "Dst address: " + MeshAddress.formatAddress(i2));
        MeshLogger.debug("MeshTransport", "Key: " + MeshParserUtils.bytesToHex(bArr, false));
        MeshLogger.debug("MeshTransport", "akf: " + i3);
        MeshLogger.debug("MeshTransport", "aid: " + i4);
        MeshLogger.debug("MeshTransport", "aszmic: " + i5);
        MeshLogger.info("MeshTransport", "Sequence number: " + iIncrementSequenceNumber);
        MeshLogger.info("MeshTransport", "Access message opcode: " + Integer.toHexString(i6));
        MeshLogger.info("MeshTransport", "Access message parameters: " + MeshParserUtils.bytesToHex(bArr2, false));
        AccessMessage accessMessage = new AccessMessage();
        accessMessage.setSrc(i);
        accessMessage.setDst(i2);
        accessMessage.setTtl((num == null ? node.getTtl() : num).intValue());
        accessMessage.setIvIndex(this.mUpperTransportLayerCallbacks.getIvIndex());
        accessMessage.setSequenceNumber(sequenceNumberBytes);
        accessMessage.setDeviceKey(bArr);
        accessMessage.setAkf(i3);
        accessMessage.setAid(i4);
        accessMessage.setAszmic(i5);
        accessMessage.setOpCode(i6);
        accessMessage.setParameters(bArr2);
        accessMessage.setPduType(0);
        super.createMeshMessage(accessMessage);
        return accessMessage;
    }

    public AccessMessage createMeshMessage(int i, int i2, @Nullable UUID uuid, MeshMessage meshMessage) {
        ProvisionedMeshNode node = this.mUpperTransportLayerCallbacks.getNode(i);
        int iIncrementSequenceNumber = node.incrementSequenceNumber();
        byte[] sequenceNumberBytes = MeshParserUtils.getSequenceNumberBytes(iIncrementSequenceNumber);
        ApplicationMessage applicationMessage = (ApplicationMessage) meshMessage;
        ApplicationKey appKey = applicationMessage.getAppKey();
        int akf = applicationMessage.getAkf();
        int aid = applicationMessage.getAid();
        int aszmic = applicationMessage.getAszmic();
        int opCode = applicationMessage.getOpCode();
        byte[] parameters = applicationMessage.getParameters();
        int companyIdentifier = applicationMessage.getCompanyIdentifier();
        Integer messageTtl = applicationMessage.getMessageTtl();
        MeshLogger.info("MeshTransport", "Src address: " + MeshAddress.formatAddress(i));
        MeshLogger.info("MeshTransport", "Dst address: " + MeshAddress.formatAddress(i2));
        MeshLogger.debug("MeshTransport", "Key: " + MeshParserUtils.bytesToHex(appKey.getKey(), false));
        MeshLogger.debug("MeshTransport", "akf: " + akf);
        MeshLogger.debug("MeshTransport", "aid: " + aid);
        MeshLogger.debug("MeshTransport", "aszmic: " + aszmic);
        MeshLogger.info("MeshTransport", "Sequence number: " + iIncrementSequenceNumber);
        MeshLogger.info("MeshTransport", "Access message opcode: " + Integer.toHexString(opCode));
        MeshLogger.info("MeshTransport", "Access message parameters: " + MeshParserUtils.bytesToHex(parameters, false));
        AccessMessage accessMessage = new AccessMessage();
        accessMessage.setCompanyIdentifier(companyIdentifier);
        accessMessage.setSrc(i);
        accessMessage.setDst(i2);
        if (messageTtl == null) {
            messageTtl = node.getTtl();
        }
        accessMessage.setTtl(messageTtl.intValue());
        if (uuid != null) {
            accessMessage.setLabel(uuid);
        }
        accessMessage.setIvIndex(this.mUpperTransportLayerCallbacks.getIvIndex());
        accessMessage.setSequenceNumber(sequenceNumberBytes);
        accessMessage.setApplicationKey(appKey);
        accessMessage.setAkf(akf);
        accessMessage.setAid(aid);
        accessMessage.setAszmic(aszmic);
        accessMessage.setOpCode(opCode);
        accessMessage.setParameters(parameters);
        accessMessage.setPduType(0);
        if (meshMessage instanceof VendorModelMessageAcked) {
            accessMessage.setRequiredSegmented(true);
            super.createVendorMeshMessage(accessMessage);
        } else if (meshMessage instanceof VendorModelMessageUnacked) {
            super.createVendorMeshMessage(accessMessage);
        } else {
            super.createMeshMessage(accessMessage);
        }
        return accessMessage;
    }

    public final ControlMessage createProxyConfigurationMessage(int i, int i2, int i3, byte[] bArr) {
        ProvisionedMeshNode node = this.mUpperTransportLayerCallbacks.getNode(i);
        int iIncrementSequenceNumber = node.incrementSequenceNumber();
        byte[] sequenceNumberBytes = MeshParserUtils.getSequenceNumberBytes(iIncrementSequenceNumber);
        MeshLogger.info("MeshTransport", "Src address: " + MeshAddress.formatAddress(i));
        MeshLogger.info("MeshTransport", "Dst address: " + MeshAddress.formatAddress(i2));
        MeshLogger.info("MeshTransport", "Sequence number: " + iIncrementSequenceNumber);
        MeshLogger.info("MeshTransport", "Control message opcode: " + Integer.toHexString(i3));
        MeshLogger.info("MeshTransport", "Control message parameters: " + MeshParserUtils.bytesToHex(bArr, false));
        ControlMessage controlMessage = new ControlMessage();
        controlMessage.setSrc(i);
        controlMessage.setDst(i2);
        controlMessage.setTtl(node.getTtl().intValue());
        controlMessage.setTtl(0);
        controlMessage.setIvIndex(this.mUpperTransportLayerCallbacks.getIvIndex());
        controlMessage.setSequenceNumber(sequenceNumberBytes);
        controlMessage.setOpCode(i3);
        controlMessage.setParameters(bArr);
        controlMessage.setPduType(2);
        super.createMeshMessage(controlMessage);
        return controlMessage;
    }

    public final Message createRetransmitMeshMessage(Message message, int i) {
        return createRetransmitNetworkLayerPDU(message, i);
    }
}
