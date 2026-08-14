package com.mxchip.sdk.nordicmesh.transport;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.mxchip.nordicscanner.ScanResult;
import com.mxchip.sdk.nordicmesh.control.BlockAcknowledgementMessage;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.utils.ExtendedInvalidCipherTextException;
import com.mxchip.sdk.nordicmesh.utils.MeshAddress;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class LowerTransportLayer extends UpperTransportLayer {
    public boolean mBlockAckSent;
    public long mDuration;
    public boolean mIncompleteTimerStarted;
    public LowerTransportLayerCallbacks mLowerTransportLayerCallbacks;
    public boolean mSegmentedAccessAcknowledgementTimerStarted;
    public Integer mSegmentedAccessBlockAck;
    public boolean mSegmentedControlAcknowledgementTimerStarted;
    public Integer mSegmentedControlBlockAck;
    public final SparseArray<byte[]> segmentedAccessMessageMap = new SparseArray<>();
    public final SparseArray<byte[]> segmentedControlMessageMap = new SparseArray<>();
    public final Runnable mIncompleteTimerRunnable = new Runnable() { // from class: com.mxchip.sdk.nordicmesh.transport.LowerTransportLayer.1
        @Override // java.lang.Runnable
        public void run() {
            LowerTransportLayer.this.mLowerTransportLayerCallbacks.onIncompleteTimerExpired();
            LowerTransportLayer.this.mIncompleteTimerStarted = false;
        }
    };

    public final boolean isSegmentedMessage(byte b) {
        return ((b >> 7) & 1) == 1;
    }

    public final boolean isValidSeqAuth(int i, int i2) {
        return true;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.UpperTransportLayer, com.mxchip.sdk.nordicmesh.transport.AccessLayer
    public void createMeshMessage(@NonNull Message message) {
        super.createMeshMessage(message);
        if (message instanceof AccessMessage) {
            createLowerTransportAccessPDU((AccessMessage) message);
        } else {
            createLowerTransportControlPDU((ControlMessage) message);
        }
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.UpperTransportLayer, com.mxchip.sdk.nordicmesh.transport.AccessLayer
    public void createVendorMeshMessage(@NonNull Message message) {
        if (message instanceof AccessMessage) {
            super.createVendorMeshMessage(message);
            createLowerTransportAccessPDU((AccessMessage) message);
        } else {
            createLowerTransportControlPDU((ControlMessage) message);
        }
    }

    @VisibleForTesting(otherwise = 4)
    public final void createLowerTransportAccessPDU(@NonNull AccessMessage accessMessage) {
        SparseArray<byte[]> sparseArrayCreateSegmentedAccessMessage;
        if (accessMessage.getUpperTransportPdu().length > 15 || accessMessage.isRequiredSegmented()) {
            accessMessage.setSegmented(true);
            sparseArrayCreateSegmentedAccessMessage = createSegmentedAccessMessage(accessMessage);
        } else {
            accessMessage.setSegmented(false);
            byte[] bArrCreateUnsegmentedAccessMessage = createUnsegmentedAccessMessage(accessMessage);
            SparseArray<byte[]> sparseArray = new SparseArray<>();
            sparseArray.put(0, bArrCreateUnsegmentedAccessMessage);
            sparseArrayCreateSegmentedAccessMessage = sparseArray;
        }
        accessMessage.setLowerTransportAccessPdu(sparseArrayCreateSegmentedAccessMessage);
    }

    @VisibleForTesting(otherwise = 4)
    public final void createLowerTransportControlPDU(@NonNull ControlMessage controlMessage) {
        int pduType = controlMessage.getPduType();
        if (pduType != 0) {
            if (pduType != 2) {
                return;
            }
            SparseArray<byte[]> sparseArray = new SparseArray<>();
            sparseArray.put(0, controlMessage.getTransportControlPdu());
            controlMessage.setLowerTransportControlPdu(sparseArray);
            return;
        }
        if (controlMessage.getTransportControlPdu().length <= 11) {
            MeshLogger.debug("LowerTransportLayer", "Creating unsegmented transport control");
            createUnsegmentedControlMessage(controlMessage);
        } else {
            MeshLogger.debug("LowerTransportLayer", "Creating segmented transport control");
            createSegmentedControlMessage(controlMessage);
        }
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.UpperTransportLayer
    public final void reassembleLowerTransportAccessPDU(@NonNull AccessMessage accessMessage) {
        accessMessage.setUpperTransportPdu(MeshParserUtils.concatenateSegmentedMessages(removeLowerTransportAccessMessageHeader(accessMessage)));
    }

    public final void reassembleLowerTransportControlPDU(@NonNull ControlMessage controlMessage) {
        controlMessage.setTransportControlPdu(MeshParserUtils.concatenateSegmentedMessages(removeLowerTransportControlMessageHeader(controlMessage)));
    }

    public final SparseArray<byte[]> removeLowerTransportAccessMessageHeader(@NonNull AccessMessage accessMessage) {
        SparseArray<byte[]> lowerTransportAccessPdu = accessMessage.getLowerTransportAccessPdu();
        if (accessMessage.isSegmented()) {
            for (int i = 0; i < lowerTransportAccessPdu.size(); i++) {
                byte[] bArr = lowerTransportAccessPdu.get(i);
                lowerTransportAccessPdu.put(i, removeHeader(bArr, 4, bArr.length - 4));
            }
        } else {
            byte[] bArr2 = lowerTransportAccessPdu.get(0);
            lowerTransportAccessPdu.put(0, removeHeader(bArr2, 1, bArr2.length - 1));
        }
        return lowerTransportAccessPdu;
    }

    public final SparseArray<byte[]> removeLowerTransportControlMessageHeader(@NonNull ControlMessage controlMessage) {
        SparseArray<byte[]> lowerTransportControlPdu = controlMessage.getLowerTransportControlPdu();
        if (lowerTransportControlPdu.size() > 1) {
            for (int i = 0; i < lowerTransportControlPdu.size(); i++) {
                byte[] bArr = lowerTransportControlPdu.get(i);
                lowerTransportControlPdu.put(i, removeHeader(bArr, 4, bArr.length - 4));
            }
        } else if (controlMessage.getOpCode() == 0) {
            byte[] bArr2 = lowerTransportControlPdu.get(0);
            lowerTransportControlPdu.put(0, removeHeader(bArr2, 3, bArr2.length - 3));
        } else {
            byte[] bArr3 = lowerTransportControlPdu.get(0);
            lowerTransportControlPdu.put(0, removeHeader(bArr3, 1, bArr3.length - 1));
        }
        return lowerTransportControlPdu;
    }

    public final byte[] removeHeader(@NonNull byte[] bArr, int i, int i2) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i2).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.put(bArr, i, i2);
        return byteBufferOrder.array();
    }

    public final byte[] createUnsegmentedAccessMessage(@NonNull AccessMessage accessMessage) {
        byte[] upperTransportPdu = accessMessage.getUpperTransportPdu();
        byte aid = (byte) (accessMessage.getAid() | (accessMessage.getAkf() << 6) | ((accessMessage.isSegmented() ? 1 : 0) << 7));
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(upperTransportPdu.length + 1).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.put(aid);
        byteBufferOrder.put(upperTransportPdu);
        byte[] bArrArray = byteBufferOrder.array();
        MeshLogger.debug("LowerTransportLayer", "Unsegmented Lower transport access PDU " + MeshParserUtils.bytesToHex(bArrArray, false));
        return bArrArray;
    }

    public final SparseArray<byte[]> createSegmentedAccessMessage(@NonNull AccessMessage accessMessage) {
        byte[] upperTransportPdu = accessMessage.getUpperTransportPdu();
        int akf = (accessMessage.getAkf() << 6) | accessMessage.getAid();
        int aszmic = accessMessage.getAszmic();
        int iCalculateSeqZero = MeshParserUtils.calculateSeqZero(accessMessage.getSequenceNumber());
        int length = (upperTransportPdu.length + 11) / 12;
        int i = length - 1;
        SparseArray<byte[]> sparseArray = new SparseArray<>();
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            int iMin = Math.min(upperTransportPdu.length - i2, 12);
            ByteBuffer byteBufferOrder = ByteBuffer.allocate(iMin + 4).order(ByteOrder.BIG_ENDIAN);
            byteBufferOrder.put((byte) (akf | 128));
            byteBufferOrder.put((byte) ((aszmic << 7) | ((iCalculateSeqZero >> 6) & ScanResult.TX_POWER_NOT_PRESENT)));
            byteBufferOrder.put((byte) (((iCalculateSeqZero << 2) & MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF) | ((i3 >> 3) & 3)));
            byteBufferOrder.put((byte) (((i3 << 5) & 224) | (i & 31)));
            byteBufferOrder.put(upperTransportPdu, i2, iMin);
            i2 += iMin;
            byte[] bArrArray = byteBufferOrder.array();
            MeshLogger.debug("LowerTransportLayer", "Segmented Lower transport access PDU: " + MeshParserUtils.bytesToHex(bArrArray, false) + TextNode.PADDING_TEXT + i3 + " of " + length);
            sparseArray.put(i3, bArrArray);
        }
        return sparseArray;
    }

    @VisibleForTesting(otherwise = 4)
    public final void createUnsegmentedControlMessage(@NonNull ControlMessage controlMessage) {
        ByteBuffer byteBufferOrder;
        controlMessage.setSegmented(false);
        int opCode = controlMessage.getOpCode();
        byte[] parameters = controlMessage.getParameters();
        byte[] transportControlPdu = controlMessage.getTransportControlPdu();
        byte b = (byte) opCode;
        if (parameters != null) {
            byteBufferOrder = ByteBuffer.allocate(parameters.length + 1 + transportControlPdu.length).order(ByteOrder.BIG_ENDIAN);
            byteBufferOrder.put(b);
            byteBufferOrder.put(parameters);
        } else {
            byteBufferOrder = ByteBuffer.allocate(transportControlPdu.length + 1).order(ByteOrder.BIG_ENDIAN);
            byteBufferOrder.put(b);
        }
        byteBufferOrder.put(transportControlPdu);
        byte[] bArrArray = byteBufferOrder.array();
        MeshLogger.debug("LowerTransportLayer", "Unsegmented Lower transport control PDU " + MeshParserUtils.bytesToHex(bArrArray, false));
        SparseArray<byte[]> sparseArray = new SparseArray<>();
        sparseArray.put(0, bArrArray);
        controlMessage.setLowerTransportControlPdu(sparseArray);
    }

    public final void createSegmentedControlMessage(@NonNull ControlMessage controlMessage) {
        controlMessage.setSegmented(false);
        byte[] transportControlPdu = controlMessage.getTransportControlPdu();
        int opCode = controlMessage.getOpCode();
        int iCalculateSeqZero = MeshParserUtils.calculateSeqZero(controlMessage.getSequenceNumber());
        int length = (transportControlPdu.length + 7) / 8;
        int i = length - 1;
        SparseArray<byte[]> sparseArray = new SparseArray<>();
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            int iMin = Math.min(transportControlPdu.length - i2, 8);
            ByteBuffer byteBufferOrder = ByteBuffer.allocate(iMin + 4).order(ByteOrder.BIG_ENDIAN);
            byteBufferOrder.put((byte) (opCode | 128));
            byteBufferOrder.put((byte) ((iCalculateSeqZero >> 6) & ScanResult.TX_POWER_NOT_PRESENT));
            byteBufferOrder.put((byte) (((iCalculateSeqZero << 2) & MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF) | ((i3 >> 3) & 3)));
            byteBufferOrder.put((byte) (((i3 << 5) & 224) | (i & 31)));
            byteBufferOrder.put(transportControlPdu, i2, iMin);
            i2 += iMin;
            byte[] bArrArray = byteBufferOrder.array();
            MeshLogger.debug("LowerTransportLayer", "Segmented Lower transport access PDU: " + MeshParserUtils.bytesToHex(bArrArray, false) + TextNode.PADDING_TEXT + i3 + " of " + length);
            sparseArray.put(i3, bArrArray);
        }
        controlMessage.setLowerTransportControlPdu(sparseArray);
    }

    public final AccessMessage parseUnsegmentedAccessLowerTransportPDU(@NonNull byte[] bArr, int i, @NonNull byte[] bArr2) {
        byte b = bArr[10];
        int i2 = (b >> 7) & 1;
        int i3 = (b >> 6) & 1;
        int i4 = b & InterfaceC5106c.f17082c;
        AccessMessage accessMessage = null;
        if (i2 == 0) {
            MeshLogger.debug("LowerTransportLayer", "IV Index of received message: " + i);
            int iConvert24BitsToInt = (i << 24) | MeshParserUtils.convert24BitsToInt(bArr2);
            byte[] srcAddress = MeshParserUtils.getSrcAddress(bArr);
            int iUnsignedBytesToInt = MeshParserUtils.unsignedBytesToInt(srcAddress[1], srcAddress[0]);
            MeshLogger.debug("LowerTransportLayer", "SeqAuth: " + iConvert24BitsToInt);
            if (!isValidSeqAuth(iConvert24BitsToInt, iUnsignedBytesToInt)) {
                return null;
            }
            this.mMeshNode.setSeqAuth(iUnsignedBytesToInt, iConvert24BitsToInt);
            accessMessage = new AccessMessage();
            if (i3 == 0) {
                int length = bArr.length - 10;
                ByteBuffer byteBufferOrder = ByteBuffer.allocate(length).order(ByteOrder.BIG_ENDIAN);
                byteBufferOrder.put(bArr, 10, length);
                byte[] bArrArray = byteBufferOrder.array();
                SparseArray<byte[]> sparseArray = new SparseArray<>();
                sparseArray.put(0, bArrArray);
                accessMessage.setSegmented(false);
                accessMessage.setAszmic(0);
                accessMessage.setAkf(i3);
                accessMessage.setAid(i4);
                accessMessage.setLowerTransportAccessPdu(sparseArray);
            } else {
                int length2 = bArr.length - 10;
                ByteBuffer byteBufferOrder2 = ByteBuffer.allocate(length2).order(ByteOrder.BIG_ENDIAN);
                byteBufferOrder2.put(bArr, 10, length2);
                byte[] bArrArray2 = byteBufferOrder2.array();
                SparseArray<byte[]> sparseArray2 = new SparseArray<>();
                sparseArray2.put(0, bArrArray2);
                accessMessage.setSegmented(false);
                accessMessage.setAszmic(0);
                accessMessage.setAkf(i3);
                accessMessage.setAid(i4);
                accessMessage.setLowerTransportAccessPdu(sparseArray2);
            }
        }
        return accessMessage;
    }

    public final AccessMessage parseSegmentedAccessLowerTransportPDU(int i, @NonNull byte[] bArr, int i2, @NonNull byte[] bArr2) {
        int i3;
        int i4;
        byte b = bArr[10];
        int i5 = (b >> 6) & 1;
        int i6 = b & InterfaceC5106c.f17082c;
        byte b2 = bArr[11];
        int i7 = (b2 >> 7) & 1;
        int i8 = (b2 & ByteCompanionObject.MAX_VALUE) << 6;
        byte b3 = bArr[12];
        int i9 = i8 | ((b3 & 252) >> 2);
        byte b4 = bArr[13];
        int i10 = ((b3 & 3) << 3) | ((b4 & 224) >> 5);
        int i11 = b4 & 31;
        byte[] srcAddress = MeshParserUtils.getSrcAddress(bArr);
        byte[] dstAddress = MeshParserUtils.getDstAddress(bArr);
        int iUnsignedBytesToInt = MeshParserUtils.unsignedBytesToInt(dstAddress[1], dstAddress[0]);
        int iUnsignedBytesToInt2 = MeshParserUtils.unsignedBytesToInt(srcAddress[1], srcAddress[0]);
        MeshLogger.debug("LowerTransportLayer", "SEG O: " + i10);
        MeshLogger.debug("LowerTransportLayer", "SEG N: " + i11);
        int transportLayerSequenceNumber = getTransportLayerSequenceNumber(MeshParserUtils.convert24BitsToInt(bArr2), i9);
        int i12 = (i2 << 24) | transportLayerSequenceNumber;
        Integer seqAuth = this.mMeshNode.getSeqAuth(iUnsignedBytesToInt2);
        if (seqAuth != null) {
            StringBuilder sb = new StringBuilder();
            i3 = i6;
            sb.append("Last SeqAuth value ");
            sb.append(seqAuth);
            MeshLogger.debug("LowerTransportLayer", sb.toString());
        } else {
            i3 = i6;
        }
        MeshLogger.debug("LowerTransportLayer", "Current SeqAuth value " + i12);
        int length = bArr.length - 10;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.put(bArr, 10, length);
        if (seqAuth == null || seqAuth.intValue() < i12) {
            int i13 = i3;
            this.segmentedAccessMessageMap.clear();
            this.segmentedAccessMessageMap.put(i10, byteBufferAllocate.array());
            this.mMeshNode.setSeqAuth(iUnsignedBytesToInt2, i12);
            if (i11 == 0) {
                if (MeshAddress.isValidUnicastAddress(dstAddress)) {
                    this.mSegmentedAccessBlockAck = BlockAcknowledgementMessage.calculateBlockAcknowledgement(null, i10);
                    i4 = i13;
                    handleImmediateBlockAcks(i9, i, iUnsignedBytesToInt, iUnsignedBytesToInt2, i11);
                } else {
                    i4 = i13;
                    cancelIncompleteTimer();
                }
                AccessMessage accessMessage = new AccessMessage();
                accessMessage.setAszmic(i7);
                accessMessage.setSequenceNumber(MeshParserUtils.getSequenceNumberBytes(transportLayerSequenceNumber));
                accessMessage.setAkf(i5);
                accessMessage.setAid(i4);
                accessMessage.setSegmented(true);
                accessMessage.setLowerTransportAccessPdu(this.segmentedAccessMessageMap.clone());
                return accessMessage;
            }
            MeshLogger.debug("LowerTransportLayer", "Starting incomplete timer for src: " + MeshAddress.formatAddress(iUnsignedBytesToInt2));
            initIncompleteTimer();
            if (MeshAddress.isValidUnicastAddress(dstAddress)) {
                this.mSegmentedAccessBlockAck = BlockAcknowledgementMessage.calculateBlockAcknowledgement(null, i10);
                initSegmentedAccessAcknowledgementTimer(i9, i, iUnsignedBytesToInt, iUnsignedBytesToInt2, i11);
            }
        } else if (seqAuth.intValue() == i12) {
            if (this.mIncompleteTimerStarted) {
                if (this.segmentedAccessMessageMap.get(i10) == null) {
                    this.segmentedAccessMessageMap.put(i10, byteBufferAllocate.array());
                }
                int size = this.segmentedAccessMessageMap.size();
                MeshLogger.debug("LowerTransportLayer", "Received segment message count: " + size);
                if (size != i11 + 1) {
                    restartIncompleteTimer();
                    this.mSegmentedAccessBlockAck = BlockAcknowledgementMessage.calculateBlockAcknowledgement(this.mSegmentedAccessBlockAck, i10);
                    MeshLogger.debug("LowerTransportLayer", "Restarting incomplete timer for src: " + MeshAddress.formatAddress(iUnsignedBytesToInt2));
                    if (MeshAddress.isValidUnicastAddress(dstAddress) && !this.mSegmentedAccessAcknowledgementTimerStarted) {
                        MeshLogger.debug("LowerTransportLayer", "Restarting block acknowledgement timer for src: " + MeshAddress.formatAddress(iUnsignedBytesToInt2));
                        initSegmentedAccessAcknowledgementTimer(i9, i, iUnsignedBytesToInt, iUnsignedBytesToInt2, i11);
                    }
                } else {
                    if (MeshAddress.isValidUnicastAddress(dstAddress)) {
                        this.mSegmentedAccessBlockAck = BlockAcknowledgementMessage.calculateBlockAcknowledgement(this.mSegmentedAccessBlockAck, i10);
                        handleImmediateBlockAcks(i9, i, iUnsignedBytesToInt, iUnsignedBytesToInt2, i11);
                    } else {
                        cancelIncompleteTimer();
                    }
                    AccessMessage accessMessage2 = new AccessMessage();
                    accessMessage2.setAszmic(i7);
                    accessMessage2.setSequenceNumber(MeshParserUtils.getSequenceNumberBytes(transportLayerSequenceNumber));
                    accessMessage2.setAkf(i5);
                    accessMessage2.setAid(i3);
                    accessMessage2.setSegmented(true);
                    accessMessage2.setLowerTransportAccessPdu(this.segmentedAccessMessageMap.clone());
                    return accessMessage2;
                }
            } else {
                MeshLogger.debug("LowerTransportLayer", "Ignoring message since the incomplete timer has expired and all messages have been received");
            }
        }
        return null;
    }

    public final void handleImmediateBlockAcks(int i, int i2, int i3, int i4, int i5) {
        cancelIncompleteTimer();
        lambda$initSegmentedControlAcknowledgementTimer$1(i, i2, i3, i4, i5);
    }

    public final void parseUnsegmentedControlLowerTransportPDU(@NonNull ControlMessage controlMessage, @NonNull byte[] bArr) throws ExtendedInvalidCipherTextException {
        SparseArray<byte[]> sparseArray = new SparseArray<>();
        int length = bArr.length - 10;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(length).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.put(bArr, 10, length);
        sparseArray.put(0, byteBufferOrder.array());
        byte b = bArr[0];
        if (b != 0) {
            if (b != 2) {
                return;
            }
            controlMessage.setPduType(2);
            controlMessage.setLowerTransportControlPdu(sparseArray);
            parseUpperTransportPDU(controlMessage);
            return;
        }
        int i = bArr[10] & ByteCompanionObject.MAX_VALUE;
        controlMessage.setPduType(0);
        controlMessage.setAszmic(0);
        controlMessage.setOpCode(i);
        controlMessage.setLowerTransportControlPdu(sparseArray);
        parseLowerTransportLayerPDU(controlMessage);
    }

    public final ControlMessage parseSegmentedControlLowerTransportPDU(@NonNull byte[] bArr) {
        byte b = bArr[10];
        int i = (b >> 6) & 1;
        int i2 = b & InterfaceC5106c.f17082c;
        byte b2 = bArr[11];
        int i3 = (b2 >> 7) & 1;
        int i4 = (b2 & ByteCompanionObject.MAX_VALUE) << 6;
        byte b3 = bArr[12];
        int i5 = i4 | ((b3 & 252) >> 2);
        int i6 = (b3 & 3) << 3;
        byte b4 = bArr[13];
        int i7 = i6 | ((b4 & 224) >> 5);
        int i8 = b4 & 31;
        int i9 = bArr[2] & ByteCompanionObject.MAX_VALUE;
        byte[] srcAddress = MeshParserUtils.getSrcAddress(bArr);
        byte[] dstAddress = MeshParserUtils.getDstAddress(bArr);
        int iUnsignedBytesToInt = MeshParserUtils.unsignedBytesToInt(dstAddress[1], dstAddress[0]);
        int iUnsignedBytesToInt2 = MeshParserUtils.unsignedBytesToInt(srcAddress[1], srcAddress[0]);
        MeshLogger.debug("LowerTransportLayer", "SEG O: " + i7);
        MeshLogger.debug("LowerTransportLayer", "SEG N: " + i8);
        initSegmentedControlAcknowledgementTimer(i5, i9, iUnsignedBytesToInt2, iUnsignedBytesToInt, i8);
        this.mSegmentedControlBlockAck = BlockAcknowledgementMessage.calculateBlockAcknowledgement(this.mSegmentedControlBlockAck, i7);
        MeshLogger.debug("LowerTransportLayer", "Block acknowledgement value for " + this.mSegmentedControlBlockAck + " Seg O " + i7);
        int length = bArr.length - 10;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.put(bArr, 10, length);
        this.segmentedControlMessageMap.put(i7, byteBufferAllocate.array());
        if (i8 != this.segmentedControlMessageMap.size() - 1) {
            return null;
        }
        MeshLogger.debug("LowerTransportLayer", "All segments received");
        this.mHandler.removeCallbacks(this.mIncompleteTimerRunnable);
        MeshLogger.debug("LowerTransportLayer", "Block ack sent? " + this.mBlockAckSent);
        if (this.mDuration > System.currentTimeMillis() && !this.mBlockAckSent && MeshAddress.isValidUnicastAddress(dstAddress)) {
            this.mHandler.removeCallbacksAndMessages(null);
            MeshLogger.debug("LowerTransportLayer", "Cancelling Scheduled block ack and incomplete timer, sending an immediate block ack");
            lambda$initSegmentedControlAcknowledgementTimer$1(i5, i9, iUnsignedBytesToInt, iUnsignedBytesToInt2, i8);
        }
        byte[] sequenceNumberBytes = MeshParserUtils.getSequenceNumberBytes(getTransportLayerSequenceNumber(MeshParserUtils.getSequenceNumberFromPDU(bArr), i5));
        ControlMessage controlMessage = new ControlMessage();
        controlMessage.setAszmic(i3);
        controlMessage.setSequenceNumber(sequenceNumberBytes);
        controlMessage.setAkf(i);
        controlMessage.setAid(i2);
        controlMessage.setSegmented(true);
        SparseArray<byte[]> sparseArrayClone = this.segmentedControlMessageMap.clone();
        this.segmentedControlMessageMap.clear();
        controlMessage.setLowerTransportControlPdu(sparseArrayClone);
        return controlMessage;
    }

    public final void initIncompleteTimer() {
        this.mHandler.postDelayed(this.mIncompleteTimerRunnable, 10000L);
        this.mIncompleteTimerStarted = true;
    }

    public final void restartIncompleteTimer() {
        if (this.mIncompleteTimerStarted) {
            this.mHandler.removeCallbacks(this.mIncompleteTimerRunnable);
        }
        initIncompleteTimer();
    }

    public final void cancelIncompleteTimer() {
        this.mIncompleteTimerStarted = false;
        this.mHandler.removeCallbacks(this.mIncompleteTimerRunnable);
    }

    public final void initSegmentedAccessAcknowledgementTimer(final int i, final int i2, final int i3, final int i4, final int i5) {
        if (this.mSegmentedAccessAcknowledgementTimerStarted) {
            return;
        }
        this.mSegmentedAccessAcknowledgementTimerStarted = true;
        MeshLogger.debug("LowerTransportLayer", "TTL: " + i2);
        int i6 = (i2 * 50) + 150;
        MeshLogger.debug("LowerTransportLayer", "Duration: " + i6);
        long j = (long) i6;
        this.mDuration = System.currentTimeMillis() + j;
        this.mHandler.postDelayed(new Runnable() { // from class: com.mxchip.sdk.nordicmesh.transport.LowerTransportLayer$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$initSegmentedAccessAcknowledgementTimer$0(i, i2, i3, i4, i5);
            }
        }, j);
    }

    public final /* synthetic */ void lambda$initSegmentedAccessAcknowledgementTimer$0(int i, int i2, int i3, int i4, int i5) {
        MeshLogger.debug("LowerTransportLayer", "Acknowledgement timer expiring");
        lambda$initSegmentedControlAcknowledgementTimer$1(i, i2, i3, i4, i5);
    }

    public final void initSegmentedControlAcknowledgementTimer(final int i, final int i2, final int i3, final int i4, final int i5) {
        if (this.mSegmentedControlAcknowledgementTimerStarted) {
            return;
        }
        this.mSegmentedControlAcknowledgementTimerStarted = true;
        long j = (i2 * 50) + 150;
        this.mDuration = System.currentTimeMillis() + j;
        this.mHandler.postDelayed(new Runnable() { // from class: com.mxchip.sdk.nordicmesh.transport.LowerTransportLayer$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$initSegmentedControlAcknowledgementTimer$1(i, i2, i3, i4, i5);
            }
        }, j);
    }

    /* JADX INFO: renamed from: sendBlockAck, reason: merged with bridge method [inline-methods] */
    public final void lambda$initSegmentedControlAcknowledgementTimer$1(int i, int i2, int i3, int i4, int i5) {
        Integer num = this.mSegmentedAccessBlockAck;
        int iIntValue = num.intValue();
        if (BlockAcknowledgementMessage.hasAllSegmentsBeenReceived(num, i5)) {
            MeshLogger.debug("LowerTransportLayer", "All segments received cancelling incomplete timer");
            cancelIncompleteTimer();
        }
        byte[] bArrCreateAcknowledgementPayload = createAcknowledgementPayload(i, iIntValue);
        MeshLogger.debug("LowerTransportLayer", "Block acknowledgement payload: " + MeshParserUtils.bytesToHex(bArrCreateAcknowledgementPayload, false));
        ControlMessage controlMessage = new ControlMessage();
        controlMessage.setOpCode(0);
        controlMessage.setTransportControlPdu(bArrCreateAcknowledgementPayload);
        controlMessage.setTtl(i2);
        controlMessage.setPduType(0);
        controlMessage.setSrc(i3);
        controlMessage.setDst(i4);
        controlMessage.setIvIndex(this.mUpperTransportLayerCallbacks.getIvIndex());
        controlMessage.setSequenceNumber(MeshParserUtils.getSequenceNumberBytes(this.mUpperTransportLayerCallbacks.getNode(controlMessage.getSrc()).incrementSequenceNumber()));
        this.mBlockAckSent = true;
        this.mLowerTransportLayerCallbacks.sendSegmentAcknowledgementMessage(controlMessage);
        this.mSegmentedAccessAcknowledgementTimerStarted = false;
    }

    public final byte[] createAcknowledgementPayload(int i, int i2) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(6).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.put((byte) ((i >> 6) & ScanResult.TX_POWER_NOT_PRESENT));
        byteBufferOrder.put((byte) ((i << 2) & MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF));
        byteBufferOrder.putInt(i2);
        return byteBufferOrder.array();
    }

    public final void parseLowerTransportLayerPDU(@NonNull ControlMessage controlMessage) {
        reassembleLowerTransportControlPDU(controlMessage);
        byte[] transportControlPdu = controlMessage.getTransportControlPdu();
        if (controlMessage.getOpCode() == 0) {
            controlMessage.setTransportControlMessage(new BlockAcknowledgementMessage(transportControlPdu));
        }
    }
}
