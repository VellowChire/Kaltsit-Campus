package com.mxchip.sdk.nordicmesh.utils;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.core.internal.view.SupportMenu;
import com.mxchip.sdk.nordicmesh.NodeKey;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class MeshParserUtils {
    public static final SimpleDateFormat SDF = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZZZZZ", Locale.US);
    public static final char[] HEX_ARRAY = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final byte[] ALPHANUMERIC = {48, DXNanoExpressionOPCode.OP_LOAD, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, DXNanoExpressionOPCode.MAX_COUNT, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90};
    public static final int[] M_NUMERIC_MAX = {0, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000};

    public static int getOpCodeLength(int i) {
        if (i < 128) {
            return 1;
        }
        return i <= 191 ? 2 : 3;
    }

    public static boolean isValidSequenceNumber(int i) {
        boolean z = i == (i & 16777215);
        if (i == 16777215) {
            return false;
        }
        return z;
    }

    public static boolean isValidTtl(int i) {
        return i >= 0 && i <= 127;
    }

    public static boolean isVendorModel(int i) {
        return (i & SupportMenu.CATEGORY_MASK) != 0;
    }

    public static int unsignedByteToInt(byte b) {
        return b & 255;
    }

    public static String bytesToHex(byte[] bArr, boolean z) {
        if (bArr == null) {
            return "";
        }
        return bytesToHex(bArr, 0, bArr.length, z);
    }

    public static String bytesToHex(byte[] bArr, int i, int i2, boolean z) {
        if (bArr == null || bArr.length <= i || i2 <= 0) {
            return "";
        }
        int iMin = Math.min(i2, bArr.length - i);
        char[] cArr = new char[iMin * 2];
        for (int i3 = 0; i3 < iMin; i3++) {
            byte b = bArr[i + i3];
            int i4 = i3 * 2;
            char[] cArr2 = HEX_ARRAY;
            cArr[i4] = cArr2[(b & 255) >>> 4];
            cArr[i4 + 1] = cArr2[b & 15];
        }
        if (!z) {
            return new String(cArr);
        }
        return "0x" + new String(cArr);
    }

    public static byte[] toByteArray(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Invalid hex: " + str);
        }
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
        }
        return bArr;
    }

    public static boolean isValidIvIndex(@NonNull Integer num) {
        return num.intValue() == 0 || num.intValue() > 0;
    }

    public static byte[] addKeyIndexPadding(Integer num) {
        return ByteBuffer.allocate(2).order(ByteOrder.BIG_ENDIAN).putShort((short) (num.intValue() & 4095)).array();
    }

    public static boolean validateIvIndexInput(Integer num) throws IllegalArgumentException {
        if (num == null) {
            throw new IllegalArgumentException("IV Index cannot be empty!");
        }
        if (isValidIvIndex(num)) {
            return true;
        }
        throw new IllegalArgumentException("IV Index must be 0 to 4294967295!");
    }

    public static byte[] getSequenceNumberBytes(int i) {
        if (isValidSequenceNumber(i)) {
            return new byte[]{(byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
        }
        return null;
    }

    public static int convert24BitsToInt(@NonNull byte[] bArr) {
        if (bArr.length != 3) {
            throw new IllegalArgumentException("Invalid length, byte array must be 3-bytes long.");
        }
        return (bArr[2] & 255) | ((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8);
    }

    public static int getSequenceNumberFromPDU(byte[] bArr) {
        return convert24BitsToInt(new byte[]{bArr[3], bArr[4], bArr[5]});
    }

    public static int calculateSeqZero(byte[] bArr) {
        return (bArr[2] & 255) | ((bArr[1] & 31) << 8);
    }

    public static byte[] getSrcAddress(byte[] bArr) {
        return ByteBuffer.allocate(2).put(bArr, 6, 2).array();
    }

    public static byte[] getDstAddress(byte[] bArr) {
        return ByteBuffer.allocate(2).put(bArr, 8, 2).array();
    }

    public static int getSegmentedMessageLength(SparseArray<byte[]> sparseArray) {
        int length = 0;
        for (int i = 0; i < sparseArray.size(); i++) {
            length += sparseArray.get(i).length;
        }
        return length;
    }

    public static byte[] concatenateSegmentedMessages(SparseArray<byte[]> sparseArray) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(getSegmentedMessageLength(sparseArray));
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        for (int i = 0; i < sparseArray.size(); i++) {
            byteBufferAllocate.put(sparseArray.get(i));
        }
        return byteBufferAllocate.array();
    }

    public static int getOpCode(byte[] bArr, int i) {
        if (i == 1) {
            return unsignedByteToInt(bArr[0]);
        }
        if (i == 2) {
            return unsignedBytesToInt(bArr[1], bArr[0]);
        }
        return unsignedByteToInt(bArr[0]) & 63;
    }

    public static byte[] getOpCode(int i) {
        if (i < 128) {
            return new byte[]{(byte) (i & 255)};
        }
        if (i < 16384 || (16776192 & i) == 32768) {
            return new byte[]{(byte) (128 | ((i >> 8) & 63)), (byte) (i & 255)};
        }
        return new byte[]{(byte) (((i >> 16) & 63) | 192), (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    public static byte[] createVendorOpCode(int i, int i2) {
        return new byte[]{(byte) (i | 192), (byte) (i2 & 255), (byte) ((i2 >> 8) & 255)};
    }

    public static int unsignedBytesToInt(byte b, byte b2) {
        return unsignedByteToInt(b) + (unsignedByteToInt(b2) << 8);
    }

    public static int bytesToInt(@NonNull byte[] bArr) {
        int length = bArr.length;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        return length == 4 ? byteBufferWrap.order(ByteOrder.BIG_ENDIAN).getInt() : byteBufferWrap.order(ByteOrder.BIG_ENDIAN).getShort();
    }

    public static byte[] intToBytes(int i) {
        return ByteBuffer.allocate(4).putInt(i).array();
    }

    public static byte[] generateOOBCount(int i) {
        byte bNextInt = (byte) (new Random().nextInt(((int) Math.pow(10.0d, i)) - 1) + 1);
        MeshLogger.debug("MeshParserUtils", "Random OOB count: " + ((int) bNextInt));
        return new byte[]{bNextInt};
    }

    public static byte[] generateOOBNumeric(int i) {
        int iNextInt = new Random().nextInt((int) Math.pow(10.0d, i));
        MeshLogger.debug("MeshParserUtils", "Random OOB numeric: " + iNextInt);
        return intToBytes(iNextInt);
    }

    public static byte[] generateOOBAlphaNumeric(int i) {
        Random random = new Random();
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            byte[] bArr2 = ALPHANUMERIC;
            bArr[i2] = bArr2[random.nextInt(bArr2.length)];
        }
        MeshLogger.debug("MeshParserUtils", "Random OOB alpha numeric: " + new String(bArr));
        return bArr;
    }

    public static byte[] uuidToBytes(@NonNull UUID uuid) {
        return toByteArray(uuid.toString().replace("-", ""));
    }

    public static boolean isNodeKeyExists(@NonNull List<NodeKey> list, int i) {
        Iterator<NodeKey> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().getIndex() == i) {
                return true;
            }
        }
        return false;
    }

    public static NodeKey getNodeKey(@NonNull List<NodeKey> list, int i) {
        for (NodeKey nodeKey : list) {
            if (nodeKey.getIndex() == i) {
                return nodeKey;
            }
        }
        return null;
    }
}
