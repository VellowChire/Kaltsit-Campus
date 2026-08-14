package com.mxchip.sdk.nordicmesh.transport;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.mxchip.sdk.nordicmesh.ApplicationKey;
import com.mxchip.sdk.nordicmesh.Group;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.utils.ExtendedInvalidCipherTextException;
import com.mxchip.sdk.nordicmesh.utils.MeshAddress;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import com.mxchip.sdk.nordicmesh.utils.SecureUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class UpperTransportLayer extends AccessLayer {
    public UpperTransportLayerCallbacks mUpperTransportLayerCallbacks;

    public final int getTransportLayerSequenceNumber(int i, int i2) {
        int i3 = i & 8191;
        return i3 < i2 ? (i - (i3 - i2)) - 8192 : i - (i3 - i2);
    }

    public abstract void reassembleLowerTransportAccessPDU(@NonNull AccessMessage accessMessage);

    @Override // com.mxchip.sdk.nordicmesh.transport.AccessLayer
    public void createMeshMessage(@NonNull Message message) {
        if (message instanceof AccessMessage) {
            super.createMeshMessage(message);
            AccessMessage accessMessage = (AccessMessage) message;
            byte[] bArrEncryptUpperTransportPDU = encryptUpperTransportPDU(accessMessage);
            MeshLogger.debug("UpperTransportLayer", "Encrypted upper transport pdu: " + MeshParserUtils.bytesToHex(bArrEncryptUpperTransportPDU, false));
            accessMessage.setUpperTransportPdu(bArrEncryptUpperTransportPDU);
            return;
        }
        createUpperTransportPDU(message);
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.AccessLayer
    public void createVendorMeshMessage(@NonNull Message message) {
        super.createVendorMeshMessage(message);
        AccessMessage accessMessage = (AccessMessage) message;
        byte[] bArrEncryptUpperTransportPDU = encryptUpperTransportPDU(accessMessage);
        MeshLogger.debug("UpperTransportLayer", "Encrypted upper transport pdu: " + MeshParserUtils.bytesToHex(bArrEncryptUpperTransportPDU, false));
        accessMessage.setUpperTransportPdu(bArrEncryptUpperTransportPDU);
    }

    @VisibleForTesting(otherwise = 4)
    public void createUpperTransportPDU(@NonNull Message message) {
        ByteBuffer byteBufferPut;
        if (message instanceof AccessMessage) {
            AccessMessage accessMessage = (AccessMessage) message;
            byte[] bArrEncryptUpperTransportPDU = encryptUpperTransportPDU(accessMessage);
            MeshLogger.debug("UpperTransportLayer", "Encrypted upper transport pdu: " + MeshParserUtils.bytesToHex(bArrEncryptUpperTransportPDU, false));
            accessMessage.setUpperTransportPdu(bArrEncryptUpperTransportPDU);
            return;
        }
        ControlMessage controlMessage = (ControlMessage) message;
        int opCode = controlMessage.getOpCode();
        byte[] parameters = controlMessage.getParameters();
        if (parameters != null) {
            byteBufferPut = ByteBuffer.allocate(parameters.length + 1).order(ByteOrder.BIG_ENDIAN).put((byte) opCode).put(parameters);
        } else {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1);
            byteBufferAllocate.put((byte) opCode);
            byteBufferPut = byteBufferAllocate;
        }
        byte[] bArrArray = byteBufferPut.array();
        MeshLogger.debug("UpperTransportLayer", "Created Transport Control PDU " + MeshParserUtils.bytesToHex(bArrArray, false));
        controlMessage.setTransportControlPdu(bArrArray);
    }

    public final void parseUpperTransportPDU(@NonNull Message message) throws ExtendedInvalidCipherTextException {
        try {
            int pduType = message.getPduType();
            if (pduType == 0) {
                if (message instanceof AccessMessage) {
                    AccessMessage accessMessage = (AccessMessage) message;
                    reassembleLowerTransportAccessPDU(accessMessage);
                    accessMessage.setAccessPdu(decryptUpperTransportPDU(accessMessage));
                    return;
                }
                return;
            }
            if (pduType != 2) {
                return;
            }
            ControlMessage controlMessage = (ControlMessage) message;
            if (controlMessage.getLowerTransportControlPdu().size() == 1) {
                ByteBuffer byteBufferOrder = ByteBuffer.wrap(controlMessage.getLowerTransportControlPdu().get(0)).order(ByteOrder.BIG_ENDIAN);
                message.setOpCode(byteBufferOrder.get());
                byte[] bArr = new byte[byteBufferOrder.capacity() - 1];
                byteBufferOrder.get(bArr);
                message.setParameters(bArr);
            }
        } catch (Exception e) {
            throw new ExtendedInvalidCipherTextException(e.getMessage(), e.getCause(), "UpperTransportLayer");
        }
    }

    public final byte[] encryptUpperTransportPDU(@NonNull AccessMessage accessMessage) {
        byte[] key;
        byte[] bArrCreateApplicationNonce;
        int transMicLength;
        byte[] accessPdu = accessMessage.getAccessPdu();
        int akf = accessMessage.getAkf();
        int aszmic = accessMessage.getAszmic();
        byte[] sequenceNumber = accessMessage.getSequenceNumber();
        int src = accessMessage.getSrc();
        int dst = accessMessage.getDst();
        byte[] ivIndex = accessMessage.getIvIndex();
        if (akf == 0) {
            key = accessMessage.getDeviceKey();
            bArrCreateApplicationNonce = createDeviceNonce(aszmic, sequenceNumber, src, dst, ivIndex);
            MeshLogger.debug("UpperTransportLayer", "Device nonce: " + MeshParserUtils.bytesToHex(bArrCreateApplicationNonce, false));
        } else {
            key = accessMessage.getApplicationKey().getKey();
            bArrCreateApplicationNonce = createApplicationNonce(aszmic, sequenceNumber, src, dst, ivIndex);
            MeshLogger.debug("UpperTransportLayer", "Application nonce: " + MeshParserUtils.bytesToHex(bArrCreateApplicationNonce, false));
        }
        if (accessPdu.length + 4 <= 15) {
            transMicLength = SecureUtils.getTransMicLength(accessMessage.getCtl());
        } else {
            transMicLength = SecureUtils.getTransMicLength(accessMessage.getAszmic());
        }
        if (MeshAddress.isValidVirtualAddress(dst)) {
            return SecureUtils.encryptCCM(accessPdu, key, bArrCreateApplicationNonce, MeshParserUtils.uuidToBytes(accessMessage.getLabel()), transMicLength);
        }
        return SecureUtils.encryptCCM(accessPdu, key, bArrCreateApplicationNonce, transMicLength);
    }

    public final byte[] decryptUpperTransportPDU(@NonNull AccessMessage accessMessage) throws Exception {
        byte[] bArrDecrypt;
        int i = accessMessage.getAszmic() == 1 ? 8 : 4;
        if (accessMessage.getAkf() == 0) {
            bArrDecrypt = SecureUtils.decryptCCM(accessMessage.getUpperTransportPdu(), this.mMeshNode.getDeviceKey(), createDeviceNonce(accessMessage.getAszmic(), accessMessage.getSequenceNumber(), accessMessage.getSrc(), accessMessage.getDst(), accessMessage.getIvIndex()), i);
        } else {
            List<ApplicationKey> applicationKeys = this.mUpperTransportLayerCallbacks.getApplicationKeys(accessMessage.getNetworkKey().getKeyIndex());
            if (applicationKeys.isEmpty()) {
                throw new IllegalArgumentException("Unable to find the app key to decrypt the message");
            }
            byte[] bArrCreateApplicationNonce = createApplicationNonce(accessMessage.getAszmic(), accessMessage.getSequenceNumber(), accessMessage.getSrc(), accessMessage.getDst(), accessMessage.getIvIndex());
            if (MeshAddress.isValidVirtualAddress(accessMessage.getDst())) {
                bArrDecrypt = decrypt(accessMessage, this.mUpperTransportLayerCallbacks.gerVirtualGroups(), applicationKeys, bArrCreateApplicationNonce, i);
            } else {
                bArrDecrypt = decrypt(accessMessage, applicationKeys, bArrCreateApplicationNonce, i);
            }
        }
        if (bArrDecrypt == null) {
            throw new IllegalArgumentException("Unable to decrypt the message, invalid application key identifier!");
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[bArrDecrypt.length]);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferWrap.put(bArrDecrypt);
        return byteBufferWrap.array();
    }

    public final byte[] decrypt(@NonNull AccessMessage accessMessage, @NonNull List<Group> list, @NonNull List<ApplicationKey> list2, byte[] bArr, int i) {
        for (ApplicationKey applicationKey : list2) {
            for (Group group : list) {
                if (group.getAddressLabel() != null) {
                    if (applicationKey.getAid() == accessMessage.getAid()) {
                        try {
                            return SecureUtils.decryptCCM(accessMessage.getUpperTransportPdu(), applicationKey.getKey(), bArr, MeshParserUtils.uuidToBytes(group.getAddressLabel()), i);
                        } catch (Exception unused) {
                        }
                    }
                    if (applicationKey.getOldAid() == accessMessage.getAid()) {
                        try {
                            return SecureUtils.decryptCCM(accessMessage.getUpperTransportPdu(), applicationKey.getOldKey(), bArr, MeshParserUtils.uuidToBytes(group.getAddressLabel()), i);
                        } catch (Exception unused2) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    public final byte[] decrypt(@NonNull AccessMessage accessMessage, @NonNull List<ApplicationKey> list, byte[] bArr, int i) {
        for (ApplicationKey applicationKey : list) {
            if (applicationKey.getAid() == accessMessage.getAid()) {
                try {
                    return SecureUtils.decryptCCM(accessMessage.getUpperTransportPdu(), applicationKey.getKey(), bArr, i);
                } catch (Exception unused) {
                }
            }
            if (applicationKey.getOldAid() == accessMessage.getAid()) {
                try {
                    return SecureUtils.decryptCCM(accessMessage.getUpperTransportPdu(), applicationKey.getKey(), bArr, i);
                } catch (Exception unused2) {
                    continue;
                }
            }
        }
        return null;
    }

    public final byte[] createApplicationNonce(int i, @NonNull byte[] bArr, int i2, int i3, @NonNull byte[] bArr2) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(13);
        byteBufferAllocate.put((byte) 1);
        byteBufferAllocate.put((byte) (i << 7));
        byteBufferAllocate.put(bArr);
        byteBufferAllocate.putShort((short) i2);
        byteBufferAllocate.putShort((short) i3);
        byteBufferAllocate.put(bArr2);
        return byteBufferAllocate.array();
    }

    public final byte[] createDeviceNonce(int i, @NonNull byte[] bArr, int i2, int i3, @NonNull byte[] bArr2) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(13);
        byteBufferAllocate.put((byte) 2);
        byteBufferAllocate.put((byte) (i << 7));
        byteBufferAllocate.put(bArr);
        byteBufferAllocate.putShort((short) i2);
        byteBufferAllocate.putShort((short) i3);
        byteBufferAllocate.put(bArr2);
        return byteBufferAllocate.array();
    }
}
