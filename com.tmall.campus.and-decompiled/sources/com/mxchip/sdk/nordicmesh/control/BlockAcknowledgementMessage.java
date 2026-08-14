package com.mxchip.sdk.nordicmesh.control;

import com.mxchip.sdk.nordicmesh.control.TransportControlMessage;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class BlockAcknowledgementMessage extends TransportControlMessage {
    public BlockAcknowledgementMessage(byte[] bArr) {
    }

    public static Integer calculateBlockAcknowledgement(Integer num, int i) {
        if (num == null) {
            int i2 = 1 << i;
            MeshLogger.debug("BlockAcknowledgementMessage", "Block ack value: " + Integer.toString(i2, 16));
            return Integer.valueOf(i2);
        }
        int iIntValue = num.intValue() | (1 << i);
        MeshLogger.debug("BlockAcknowledgementMessage", "Block ack value: " + Integer.toString(iIntValue, 16));
        return Integer.valueOf(iIntValue);
    }

    @Override // com.mxchip.sdk.nordicmesh.control.TransportControlMessage
    public TransportControlMessage.TransportControlMessageState getState() {
        return TransportControlMessage.TransportControlMessageState.LOWER_TRANSPORT_BLOCK_ACKNOWLEDGEMENT;
    }

    public static ArrayList<Integer> getSegmentsToBeRetransmitted(byte[] bArr, int i) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i2 = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).getInt();
        for (int i3 = 0; i3 < i; i3++) {
            if (((i2 >> i3) & 1) == 1) {
                StringBuilder sb = new StringBuilder();
                sb.append("Segment ");
                sb.append(i3);
                sb.append(" of ");
                sb.append(i - 1);
                sb.append(" received by peer");
                MeshLogger.info("BlockAcknowledgementMessage", sb.toString());
            } else {
                arrayList.add(Integer.valueOf(i3));
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Segment ");
                sb2.append(i3);
                sb2.append(" of ");
                sb2.append(i - 1);
                sb2.append(" not received by peer");
                MeshLogger.info("BlockAcknowledgementMessage", sb2.toString());
            }
        }
        return arrayList;
    }

    public static boolean hasAllSegmentsBeenReceived(Integer num, int i) {
        if (num == null) {
            return false;
        }
        MeshLogger.debug("BlockAcknowledgementMessage", "Block ack: " + num);
        int iIntValue = num.intValue();
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (((iIntValue >> i3) & 1) == 1) {
                i2++;
            }
        }
        MeshLogger.debug("BlockAcknowledgementMessage", "bit count: " + i2);
        return i2 == i + 1;
    }
}
