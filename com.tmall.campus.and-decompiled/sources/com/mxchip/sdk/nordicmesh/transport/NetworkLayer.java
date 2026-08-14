package com.mxchip.sdk.nordicmesh.transport;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.mxchip.nordicscanner.ScanResult;
import com.mxchip.sdk.nordicmesh.NetworkKey;
import com.mxchip.sdk.nordicmesh.Provisioner;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.utils.ExtendedInvalidCipherTextException;
import com.mxchip.sdk.nordicmesh.utils.MeshAddress;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import com.mxchip.sdk.nordicmesh.utils.SecureUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class NetworkLayer extends LowerTransportLayer {
    public NetworkLayerCallbacks mNetworkLayerCallbacks;
    public SparseArray<byte[]> segmentedAccessMessagesMessages;
    public SparseArray<byte[]> segmentedControlMessagesMessages;

    @Override // com.mxchip.sdk.nordicmesh.transport.LowerTransportLayer, com.mxchip.sdk.nordicmesh.transport.UpperTransportLayer, com.mxchip.sdk.nordicmesh.transport.AccessLayer
    public final void createMeshMessage(@NonNull Message message) {
        super.createMeshMessage(message);
        createNetworkLayerPDU(message);
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.LowerTransportLayer, com.mxchip.sdk.nordicmesh.transport.UpperTransportLayer, com.mxchip.sdk.nordicmesh.transport.AccessLayer
    public final void createVendorMeshMessage(@NonNull Message message) {
        if (message instanceof AccessMessage) {
            super.createVendorMeshMessage(message);
        } else {
            super.createVendorMeshMessage(message);
        }
        createNetworkLayerPDU(message);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x01e5 A[LOOP:0: B:25:0x01df->B:27:0x01e5, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Message createNetworkLayerPDU(@NonNull Message message) {
        int i;
        byte[] bArr;
        byte b;
        ArrayList arrayList;
        SparseArray<byte[]> lowerTransportControlPdu;
        int i2;
        int i3;
        SecureUtils.K2Output k2Output = getK2Output(message);
        byte nid = k2Output.getNid();
        byte[] encryptionKey = k2Output.getEncryptionKey();
        StringBuilder sb = new StringBuilder();
        sb.append("Encryption key: ");
        int i4 = 0;
        sb.append(MeshParserUtils.bytesToHex(encryptionKey, false));
        MeshLogger.debug("NetworkLayer", sb.toString());
        byte[] privacyKey = k2Output.getPrivacyKey();
        MeshLogger.debug("NetworkLayer", "Privacy key: " + MeshParserUtils.bytesToHex(privacyKey, false));
        int ctl = message.getCtl();
        int ttl = message.getTtl();
        byte b2 = (byte) ((nid & ByteCompanionObject.MAX_VALUE) | ((message.getIvIndex()[3] & 1) << 7));
        byte b3 = (byte) ((ctl << 7) | (ttl & ScanResult.TX_POWER_NOT_PRESENT));
        int src = message.getSrc();
        SparseArray sparseArray = new SparseArray();
        ArrayList arrayList2 = new ArrayList();
        ProvisionedMeshNode node = this.mUpperTransportLayerCallbacks.getNode(message.getSrc());
        int pduType = message.getPduType();
        int pduType2 = message.getPduType();
        String str = "Encrypted Network payload: ";
        if (pduType2 == 0) {
            i = pduType;
            ProvisionedMeshNode provisionedMeshNode = node;
            bArr = privacyKey;
            b = b2;
            arrayList = arrayList2;
            if (message instanceof AccessMessage) {
                lowerTransportControlPdu = ((AccessMessage) message).getLowerTransportAccessPdu();
            } else {
                lowerTransportControlPdu = ((ControlMessage) message).getLowerTransportControlPdu();
            }
            SparseArray<byte[]> sparseArray2 = lowerTransportControlPdu;
            int i5 = 0;
            while (i5 < sparseArray2.size()) {
                byte[] bArr2 = sparseArray2.get(i5);
                if (i5 != 0) {
                    provisionedMeshNode.setSequenceNumber(MeshParserUtils.convert24BitsToInt(message.getSequenceNumber()));
                    message.setSequenceNumber(MeshParserUtils.getSequenceNumberBytes(provisionedMeshNode.incrementSequenceNumber()));
                }
                arrayList.add(message.getSequenceNumber());
                MeshLogger.info("NetworkLayer", "Sequence Number: " + MeshParserUtils.bytesToHex((byte[]) arrayList.get(i5), false));
                ProvisionedMeshNode provisionedMeshNode2 = provisionedMeshNode;
                int i6 = i5;
                byte[] bArrEncryptPdu = encryptPdu(bArr2, encryptionKey, createNetworkNonce(b3, (byte[]) arrayList.get(i5), src, message.getIvIndex()), message.getDst(), SecureUtils.getNetMicLength(message.getCtl()));
                sparseArray.put(i6, bArrEncryptPdu);
                MeshLogger.debug("NetworkLayer", "Encrypted Network payload: " + MeshParserUtils.bytesToHex(bArrEncryptPdu, false));
                i5 = i6 + 1;
                provisionedMeshNode = provisionedMeshNode2;
            }
        } else if (pduType2 == 2) {
            SparseArray<byte[]> lowerTransportControlPdu2 = ((ControlMessage) message).getLowerTransportControlPdu();
            while (i4 < lowerTransportControlPdu2.size()) {
                byte[] bArr3 = lowerTransportControlPdu2.get(i4);
                SparseArray<byte[]> sparseArray3 = lowerTransportControlPdu2;
                message.setSequenceNumber(MeshParserUtils.getSequenceNumberBytes(node.incrementSequenceNumber()));
                arrayList2.add(message.getSequenceNumber());
                String str2 = str;
                byte[] bArrEncryptPdu2 = encryptPdu(bArr3, encryptionKey, createProxyNonce(message.getSequenceNumber(), src, message.getIvIndex()), message.getDst(), SecureUtils.getNetMicLength(message.getCtl()));
                sparseArray.put(i4, bArrEncryptPdu2);
                MeshLogger.debug("NetworkLayer", str2 + MeshParserUtils.bytesToHex(bArrEncryptPdu2, false));
                i4++;
                node = node;
                arrayList2 = arrayList2;
                str = str2;
                privacyKey = privacyKey;
                lowerTransportControlPdu2 = sparseArray3;
                b2 = b2;
                pduType = pduType;
            }
            i = pduType;
            bArr = privacyKey;
            b = b2;
            arrayList = arrayList2;
        } else {
            i = pduType;
            i2 = 0;
            bArr = privacyKey;
            b = b2;
            arrayList = arrayList2;
            SparseArray<byte[]> sparseArray4 = new SparseArray<>();
            for (i3 = i2; i3 < sparseArray.size(); i3++) {
                byte[] bArr4 = (byte[]) sparseArray.get(i3);
                byte[] bArrObfuscateNetworkHeader = obfuscateNetworkHeader(b3, (byte[]) arrayList.get(i3), src, createPECB(message.getIvIndex(), createPrivacyRandom(bArr4), bArr));
                sparseArray4.put(i3, ByteBuffer.allocate(bArrObfuscateNetworkHeader.length + 2 + bArr4.length).order(ByteOrder.BIG_ENDIAN).put((byte) i).put(b).put(bArrObfuscateNetworkHeader).put(bArr4).array());
                message.setNetworkLayerPdu(sparseArray4);
            }
            return message;
        }
        i2 = 0;
        SparseArray<byte[]> sparseArray42 = new SparseArray<>();
        while (i3 < sparseArray.size()) {
        }
        return message;
    }

    @VisibleForTesting(otherwise = 4)
    public final Message createRetransmitNetworkLayerPDU(@NonNull Message message, int i) {
        SparseArray<byte[]> lowerTransportControlPdu;
        byte[] bArrEncryptPdu;
        SecureUtils.K2Output k2Output = getK2Output(message);
        byte nid = k2Output.getNid();
        byte[] encryptionKey = k2Output.getEncryptionKey();
        MeshLogger.debug("NetworkLayer", "Encryption key: " + MeshParserUtils.bytesToHex(encryptionKey, false));
        byte[] privacyKey = k2Output.getPrivacyKey();
        MeshLogger.debug("NetworkLayer", "Privacy key: " + MeshParserUtils.bytesToHex(privacyKey, false));
        int ctl = message.getCtl();
        int ttl = message.getTtl();
        byte b = (byte) ((nid & ByteCompanionObject.MAX_VALUE) | ((message.getIvIndex()[3] & 1) << 7));
        byte b2 = (byte) ((ctl << 7) | (ttl & ScanResult.TX_POWER_NOT_PRESENT));
        int src = message.getSrc();
        if (message instanceof AccessMessage) {
            lowerTransportControlPdu = ((AccessMessage) message).getLowerTransportAccessPdu();
        } else {
            lowerTransportControlPdu = ((ControlMessage) message).getLowerTransportControlPdu();
        }
        int pduType = message.getPduType();
        if (message.getPduType() == 0) {
            ProvisionedMeshNode node = this.mUpperTransportLayerCallbacks.getNode(message.getSrc());
            byte[] bArr = lowerTransportControlPdu.get(i);
            node.setSequenceNumber(MeshParserUtils.convert24BitsToInt(message.getSequenceNumber()));
            byte[] sequenceNumberBytes = MeshParserUtils.getSequenceNumberBytes(node.incrementSequenceNumber());
            message.setSequenceNumber(sequenceNumberBytes);
            MeshLogger.info("NetworkLayer", "Sequence Number: " + MeshParserUtils.bytesToHex(sequenceNumberBytes, false));
            bArrEncryptPdu = encryptPdu(bArr, encryptionKey, createNetworkNonce(b2, sequenceNumberBytes, src, message.getIvIndex()), message.getDst(), SecureUtils.getNetMicLength(message.getCtl()));
            if (bArrEncryptPdu == null) {
                return null;
            }
            MeshLogger.debug("NetworkLayer", "Encrypted Network payload: " + MeshParserUtils.bytesToHex(bArrEncryptPdu, false));
        } else {
            bArrEncryptPdu = null;
        }
        if (bArrEncryptPdu == null) {
            return null;
        }
        byte[] bArrObfuscateNetworkHeader = obfuscateNetworkHeader(b2, message.getSequenceNumber(), src, createPECB(message.getIvIndex(), createPrivacyRandom(bArrEncryptPdu), privacyKey));
        message.getNetworkLayerPdu().put(i, ByteBuffer.allocate(bArrObfuscateNetworkHeader.length + 2 + bArrEncryptPdu.length).order(ByteOrder.BIG_ENDIAN).put((byte) pduType).put(b).put(bArrObfuscateNetworkHeader).put(bArrEncryptPdu).array());
        return message;
    }

    public final Message parseMeshMessage(@NonNull NetworkKey networkKey, @NonNull ProvisionedMeshNode provisionedMeshNode, @NonNull byte[] bArr, @NonNull byte[] bArr2, @NonNull byte[] bArr3, int i, @NonNull byte[] bArr4) throws ExtendedInvalidCipherTextException {
        this.mMeshNode = provisionedMeshNode;
        Provisioner provisioner = this.mNetworkLayerCallbacks.getProvisioner();
        byte b = bArr2[0];
        int i2 = (b >> 7) & 1;
        MeshLogger.info("NetworkLayer", "TTL for received message: " + (b & ByteCompanionObject.MAX_VALUE));
        int iUnsignedBytesToInt = MeshParserUtils.unsignedBytesToInt(bArr2[5], bArr2[4]);
        if (i2 == 1) {
            return parseControlMessage(networkKey, provisioner.getProvisionerAddress(), bArr, bArr2, bArr3, iUnsignedBytesToInt, bArr4);
        }
        return parseAccessMessage(networkKey, bArr, bArr2, bArr3, iUnsignedBytesToInt, bArr4, i);
    }

    @VisibleForTesting
    public final AccessMessage parseAccessMessage(@NonNull NetworkKey networkKey, @NonNull byte[] bArr, @NonNull byte[] bArr2, @NonNull byte[] bArr3, int i, @NonNull byte[] bArr4, int i2) throws ExtendedInvalidCipherTextException {
        try {
            int i3 = bArr2[0] & ByteCompanionObject.MAX_VALUE;
            int iUnsignedBytesToInt = MeshParserUtils.unsignedBytesToInt(bArr3[1], bArr3[0]);
            MeshLogger.info("NetworkLayer", "Dst: " + MeshAddress.formatAddress(iUnsignedBytesToInt));
            if (isSegmentedMessage(bArr3[2])) {
                MeshLogger.info("NetworkLayer", "Received a segmented access message from: " + MeshAddress.formatAddress(i));
                if (!this.mMeshNode.hasUnicastAddress(i)) {
                    MeshLogger.warn("NetworkLayer", "Segment received is from a different src than the one we are processing, let's drop it");
                    return null;
                }
                SparseArray<byte[]> sparseArray = this.segmentedAccessMessagesMessages;
                if (sparseArray == null) {
                    SparseArray<byte[]> sparseArray2 = new SparseArray<>();
                    this.segmentedAccessMessagesMessages = sparseArray2;
                    sparseArray2.put(0, bArr);
                } else {
                    this.segmentedAccessMessagesMessages.put(sparseArray.size(), bArr);
                }
                AccessMessage segmentedAccessLowerTransportPDU = parseSegmentedAccessLowerTransportPDU(i3 == 0 ? i3 : this.mNetworkLayerCallbacks.getProvisioner().getGlobalTtl(), ByteBuffer.allocate(bArr2.length + 2 + bArr3.length).order(ByteOrder.BIG_ENDIAN).put(bArr, 0, 2).put(bArr2).put(bArr3).array(), i2, bArr4);
                if (segmentedAccessLowerTransportPDU != null) {
                    SparseArray<byte[]> sparseArrayClone = this.segmentedAccessMessagesMessages.clone();
                    this.segmentedAccessMessagesMessages = null;
                    segmentedAccessLowerTransportPDU.setNetworkKey(networkKey);
                    segmentedAccessLowerTransportPDU.setIvIndex(MeshParserUtils.intToBytes(i2));
                    segmentedAccessLowerTransportPDU.setNetworkLayerPdu(sparseArrayClone);
                    segmentedAccessLowerTransportPDU.setTtl(i3);
                    segmentedAccessLowerTransportPDU.setSrc(i);
                    segmentedAccessLowerTransportPDU.setDst(iUnsignedBytesToInt);
                    parseUpperTransportPDU(segmentedAccessLowerTransportPDU);
                    parseAccessLayerPDU(segmentedAccessLowerTransportPDU);
                }
                return segmentedAccessLowerTransportPDU;
            }
            AccessMessage unsegmentedAccessLowerTransportPDU = parseUnsegmentedAccessLowerTransportPDU(ByteBuffer.allocate(bArr2.length + 2 + bArr3.length).order(ByteOrder.BIG_ENDIAN).put(bArr, 0, 2).put(bArr2).put(bArr3).array(), i2, bArr4);
            if (unsegmentedAccessLowerTransportPDU == null) {
                return null;
            }
            unsegmentedAccessLowerTransportPDU.setNetworkKey(networkKey);
            unsegmentedAccessLowerTransportPDU.setIvIndex(MeshParserUtils.intToBytes(i2));
            SparseArray<byte[]> sparseArray3 = new SparseArray<>();
            sparseArray3.put(0, bArr);
            unsegmentedAccessLowerTransportPDU.setNetworkLayerPdu(sparseArray3);
            unsegmentedAccessLowerTransportPDU.setTtl(i3);
            unsegmentedAccessLowerTransportPDU.setSrc(i);
            unsegmentedAccessLowerTransportPDU.setDst(iUnsignedBytesToInt);
            unsegmentedAccessLowerTransportPDU.setSequenceNumber(bArr4);
            parseUpperTransportPDU(unsegmentedAccessLowerTransportPDU);
            parseAccessLayerPDU(unsegmentedAccessLowerTransportPDU);
            return unsegmentedAccessLowerTransportPDU;
        } catch (Exception e) {
            throw new ExtendedInvalidCipherTextException(e.getMessage(), e.getCause(), "NetworkLayer");
        }
    }

    public final ControlMessage parseControlMessage(@NonNull NetworkKey networkKey, @Nullable Integer num, @NonNull byte[] bArr, @NonNull byte[] bArr2, @NonNull byte[] bArr3, int i, @NonNull byte[] bArr4) throws ExtendedInvalidCipherTextException {
        try {
            int i2 = bArr2[0] & ByteCompanionObject.MAX_VALUE;
            int iUnsignedBytesToInt = MeshParserUtils.unsignedBytesToInt(bArr3[1], bArr3[0]);
            byte[] bArrArray = ByteBuffer.allocate(bArr2.length + 2 + bArr3.length).order(ByteOrder.BIG_ENDIAN).put(bArr, 0, 2).put(bArr2).put(bArr3).array();
            byte b = bArr[0];
            if (b != 0) {
                if (b != 2) {
                    return null;
                }
                return parseUnsegmentedControlMessage(networkKey, bArr, bArrArray, i2, i, iUnsignedBytesToInt, bArr4);
            }
            if (num == null) {
                return null;
            }
            if (num.intValue() != iUnsignedBytesToInt) {
                MeshLogger.warn("NetworkLayer", "Received a control message that was not directed to us, so we drop it");
                return null;
            }
            try {
                if (isSegmentedMessage(bArr3[2])) {
                    return parseSegmentedControlMessage(networkKey, bArr, bArrArray, i2, i, iUnsignedBytesToInt);
                }
                return parseUnsegmentedControlMessage(networkKey, bArr, bArrArray, i2, i, iUnsignedBytesToInt, bArr4);
            } catch (Exception e) {
                e = e;
                throw new ExtendedInvalidCipherTextException(e.getMessage(), e.getCause(), "NetworkLayer");
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final ControlMessage parseUnsegmentedControlMessage(@NonNull NetworkKey networkKey, @NonNull byte[] bArr, @NonNull byte[] bArr2, int i, int i2, int i3, @NonNull byte[] bArr3) throws ExtendedInvalidCipherTextException {
        ControlMessage controlMessage = new ControlMessage();
        controlMessage.setNetworkKey(networkKey);
        controlMessage.setIvIndex(this.mUpperTransportLayerCallbacks.getIvIndex());
        SparseArray<byte[]> sparseArray = new SparseArray<>();
        sparseArray.put(0, bArr);
        controlMessage.setNetworkLayerPdu(sparseArray);
        controlMessage.setTtl(i);
        controlMessage.setSrc(i2);
        controlMessage.setDst(i3);
        controlMessage.setSequenceNumber(bArr3);
        controlMessage.setSegmented(false);
        parseUnsegmentedControlLowerTransportPDU(controlMessage, bArr2);
        return controlMessage;
    }

    public final ControlMessage parseSegmentedControlMessage(@NonNull NetworkKey networkKey, @NonNull byte[] bArr, @NonNull byte[] bArr2, int i, int i2, int i3) {
        SparseArray<byte[]> sparseArray = this.segmentedControlMessagesMessages;
        if (sparseArray == null) {
            SparseArray<byte[]> sparseArray2 = new SparseArray<>();
            this.segmentedControlMessagesMessages = sparseArray2;
            sparseArray2.put(0, bArr);
        } else {
            this.segmentedAccessMessagesMessages.put(sparseArray.size(), bArr);
        }
        ControlMessage segmentedControlLowerTransportPDU = parseSegmentedControlLowerTransportPDU(bArr2);
        if (segmentedControlLowerTransportPDU != null) {
            SparseArray<byte[]> sparseArrayClone = this.segmentedControlMessagesMessages.clone();
            this.segmentedControlMessagesMessages = null;
            segmentedControlLowerTransportPDU.setNetworkKey(networkKey);
            segmentedControlLowerTransportPDU.setIvIndex(this.mUpperTransportLayerCallbacks.getIvIndex());
            segmentedControlLowerTransportPDU.setNetworkLayerPdu(sparseArrayClone);
            segmentedControlLowerTransportPDU.setTtl(i);
            segmentedControlLowerTransportPDU.setSrc(i2);
            segmentedControlLowerTransportPDU.setDst(i3);
        }
        return segmentedControlLowerTransportPDU;
    }

    public final SecureUtils.K2Output getK2Output(Message message) {
        NetworkKey networkKey;
        if (message.getAkf() == 0) {
            networkKey = this.mNetworkLayerCallbacks.getPrimaryNetworkKey();
        } else {
            networkKey = this.mNetworkLayerCallbacks.getNetworkKey(message.getApplicationKey().getBoundNetKeyIndex());
        }
        return networkKey.getTxDerivatives();
    }

    public final byte[] obfuscateNetworkHeader(byte b, @NonNull byte[] bArr, int i, @NonNull byte[] bArr2) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(bArr.length + 3).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.put(b);
        byteBufferOrder.put(bArr);
        byteBufferOrder.putShort((short) i);
        byte[] bArrArray = byteBufferOrder.array();
        ByteBuffer.allocate(6).put(bArr2, 0, 6);
        byte[] bArr3 = new byte[6];
        for (int i2 = 0; i2 < 6; i2++) {
            bArr3[i2] = (byte) (bArrArray[i2] ^ bArr2[i2]);
        }
        return bArr3;
    }

    public static byte[] deObfuscateNetworkHeader(@NonNull byte[] bArr, @NonNull byte[] bArr2, @NonNull byte[] bArr3) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(6);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        byteBufferAllocate.order(byteOrder);
        byteBufferAllocate.put(bArr, 2, 6);
        byte[] bArrArray = byteBufferAllocate.array();
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(7);
        byteBufferAllocate2.order(byteOrder);
        byteBufferAllocate2.put(bArr, 8, 7);
        byte[] bArrCreatePECB = createPECB(bArr2, createPrivacyRandom(byteBufferAllocate2.array()), bArr3);
        byte[] bArr4 = new byte[6];
        for (int i = 0; i < 6; i++) {
            bArr4[i] = (byte) (bArrArray[i] ^ bArrCreatePECB[i]);
        }
        return bArr4;
    }

    public static byte[] createPrivacyRandom(@NonNull byte[] bArr) {
        byte[] bArr2 = new byte[7];
        System.arraycopy(bArr, 0, bArr2, 0, 7);
        return bArr2;
    }

    public static byte[] createPECB(@NonNull byte[] bArr, @NonNull byte[] bArr2, @NonNull byte[] bArr3) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr2.length + 5 + bArr.length);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.put(new byte[]{0, 0, 0, 0, 0});
        byteBufferAllocate.put(bArr);
        byteBufferAllocate.put(bArr2);
        return SecureUtils.encryptWithAES(byteBufferAllocate.array(), bArr3);
    }

    public static byte[] createNetworkNonce(byte b, @NonNull byte[] bArr, int i, @NonNull byte[] bArr2) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(13);
        byteBufferAllocate.put((byte) 0);
        byteBufferAllocate.put(b);
        byteBufferAllocate.put(bArr);
        byteBufferAllocate.putShort((short) i);
        byteBufferAllocate.put(new byte[]{0, 0});
        byteBufferAllocate.put(bArr2);
        return byteBufferAllocate.array();
    }

    public static byte[] createProxyNonce(@NonNull byte[] bArr, int i, @NonNull byte[] bArr2) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(13);
        byteBufferAllocate.put((byte) 3);
        byteBufferAllocate.put((byte) 0);
        byteBufferAllocate.put(bArr);
        byteBufferAllocate.putShort((short) i);
        byteBufferAllocate.put(new byte[]{0, 0});
        byteBufferAllocate.put(bArr2);
        return byteBufferAllocate.array();
    }

    public final byte[] encryptPdu(@NonNull byte[] bArr, @NonNull byte[] bArr2, @NonNull byte[] bArr3, int i, int i2) {
        return SecureUtils.encryptCCM(ByteBuffer.allocate(bArr.length + 2).order(ByteOrder.BIG_ENDIAN).putShort((short) i).put(bArr).array(), bArr2, bArr3, i2);
    }
}
