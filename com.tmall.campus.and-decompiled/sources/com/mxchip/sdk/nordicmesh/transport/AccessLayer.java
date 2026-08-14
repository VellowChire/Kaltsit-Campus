package com.mxchip.sdk.nordicmesh.transport;

import android.content.Context;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AccessLayer {
    public Context mContext;
    public Handler mHandler;
    public ProvisionedMeshNode mMeshNode;

    public void createMeshMessage(@NonNull Message message) {
        createAccessMessage((AccessMessage) message);
    }

    public void createVendorMeshMessage(@NonNull Message message) {
        createCustomAccessMessage((AccessMessage) message);
    }

    @VisibleForTesting(otherwise = 4)
    public final void createAccessMessage(@NonNull AccessMessage accessMessage) {
        ByteBuffer byteBufferAllocate;
        byte[] opCode = MeshParserUtils.getOpCode(accessMessage.getOpCode());
        byte[] parameters = accessMessage.getParameters();
        if (parameters != null) {
            byteBufferAllocate = ByteBuffer.allocate(opCode.length + parameters.length);
            byteBufferAllocate.put(opCode).put(parameters);
        } else {
            byteBufferAllocate = ByteBuffer.allocate(opCode.length);
            byteBufferAllocate.put(opCode);
        }
        MeshLogger.debug("AccessLayer", "Created Access PDU " + MeshParserUtils.bytesToHex(byteBufferAllocate.array(), false));
        accessMessage.setAccessPdu(byteBufferAllocate.array());
    }

    @VisibleForTesting(otherwise = 4)
    public final void createCustomAccessMessage(@NonNull AccessMessage accessMessage) {
        ByteBuffer byteBufferAllocate;
        byte[] parameters = accessMessage.getParameters();
        byte[] bArrCreateVendorOpCode = MeshParserUtils.createVendorOpCode(accessMessage.getOpCode(), accessMessage.getCompanyIdentifier());
        if (parameters != null) {
            byteBufferAllocate = ByteBuffer.allocate(bArrCreateVendorOpCode.length + parameters.length);
            byteBufferAllocate.put(bArrCreateVendorOpCode);
            byteBufferAllocate.put(parameters);
        } else {
            byteBufferAllocate = ByteBuffer.allocate(bArrCreateVendorOpCode.length);
            byteBufferAllocate.put(bArrCreateVendorOpCode);
        }
        byte[] bArrArray = byteBufferAllocate.array();
        MeshLogger.debug("AccessLayer", "Created Access PDU " + MeshParserUtils.bytesToHex(bArrArray, false));
        accessMessage.setAccessPdu(bArrArray);
    }

    public final void parseAccessLayerPDU(@NonNull AccessMessage accessMessage) {
        byte[] accessPdu = accessMessage.getAccessPdu();
        int opCodeLength = MeshParserUtils.getOpCodeLength(accessPdu[0] & 255);
        accessMessage.setOpCode(MeshParserUtils.getOpCode(accessPdu, opCodeLength));
        if (opCodeLength == 3) {
            accessMessage.setCompanyIdentifier((MeshParserUtils.unsignedByteToInt(accessPdu[2]) << 8) | MeshParserUtils.unsignedByteToInt(accessPdu[1]));
        }
        int length = accessPdu.length - opCodeLength;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(length).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.put(accessPdu, opCodeLength, length);
        accessMessage.setParameters(byteBufferOrder.array());
        MeshLogger.info("AccessLayer", "Received Access PDU " + MeshParserUtils.bytesToHex(accessPdu, false));
    }
}
