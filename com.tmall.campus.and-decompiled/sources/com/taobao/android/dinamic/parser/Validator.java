package com.taobao.android.dinamic.parser;

import androidx.annotation.NonNull;
import com.taobao.android.dinamic.model.DinamicInfo;
import com.taobao.android.dinamic.model.DinamicTailer;
import com.taobao.android.dinamic.view.ViewResult;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class Validator {
    public static final int CEHCKSUMLEN = 16;
    public static final String MAIGIC = "444E4D58";
    public static final int MINLEN = 56;
    public static final int TAILERLEN = 40;

    public static boolean isLitter() {
        return false;
    }

    public static byte[] validate(byte[] bArr, ViewResult viewResult) {
        DinamicInfo info;
        byte[] option1;
        DinamicTailer tailer = getTailer(bArr);
        if (tailer == null || (info = getInfo(bArr, tailer.getOffset())) == null || (option1 = info.getOption1()) == null || option1.length <= 0) {
            return bArr;
        }
        int i = option1[option1.length - 1] & 3;
        setMask(bArr);
        byte[] checkSum = ValidateAlgorithm.getCheckSum(bArr, i);
        if (checkSum == null) {
            return bArr;
        }
        if (Arrays.equals(checkSum, tailer.getChecksum())) {
            return copyContent(bArr, tailer.getOffset());
        }
        return null;
    }

    private static byte[] copyContent(byte[] bArr, long j) {
        if (j >= 2147483647L) {
            return bArr;
        }
        int i = (int) j;
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        return bArr2;
    }

    public static DinamicInfo getInfo(byte[] bArr, long j) {
        int length = bArr.length;
        DinamicInfo dinamicInfo = new DinamicInfo();
        if (length <= 56 || j <= 0) {
            return null;
        }
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[8];
        if (j < 2147483647L) {
            int i = (int) j;
            System.arraycopy(bArr, i, bArr2, 0, 4);
            System.arraycopy(bArr, i + 8, bArr3, 0, 8);
        }
        dinamicInfo.setInterpreterVersion(byteArrayToStr(bArr2));
        dinamicInfo.setOption1(bArr3);
        return dinamicInfo;
    }

    public static DinamicTailer getTailer(@NonNull byte[] bArr) {
        long jByteArrayToLongBE;
        int length = bArr.length;
        DinamicTailer dinamicTailer = new DinamicTailer();
        if (length <= 56) {
            return null;
        }
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        byte[] bArr4 = new byte[8];
        byte[] bArr5 = new byte[16];
        System.arraycopy(bArr, length - 40, bArr2, 0, 4);
        String strByteArrayToHexString = byteArrayToHexString(bArr2);
        if (!MAIGIC.equals(strByteArrayToHexString)) {
            return null;
        }
        System.arraycopy(bArr, length - 36, bArr3, 0, 4);
        System.arraycopy(bArr, length - 32, bArr4, 0, 8);
        System.arraycopy(bArr, length - 16, bArr5, 0, 16);
        dinamicTailer.setMagicWord(strByteArrayToHexString);
        dinamicTailer.setComplierVersion(byteArrayToStr(bArr3));
        if (isLitter()) {
            jByteArrayToLongBE = byteArrayToLongLE(bArr4);
        } else {
            jByteArrayToLongBE = byteArrayToLongBE(bArr4);
        }
        dinamicTailer.setOffset(jByteArrayToLongBE);
        dinamicTailer.setChecksum(bArr5);
        return dinamicTailer;
    }

    public static String byteArrayToHexString(byte[] bArr) {
        String str = "";
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                hexString = '0' + hexString;
            }
            str = str + hexString.toUpperCase();
        }
        return str;
    }

    public static String byteArrayToStr(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return new String(bArr);
    }

    public static long byteArrayToLongLE(byte[] bArr) {
        if (bArr.length < 8) {
            return -1L;
        }
        return ((long) ((bArr[1] & 255) << 8)) | ((long) (bArr[0] & 255)) | ((long) ((bArr[2] & 255) << 16)) | ((long) ((bArr[3] & 255) << 24)) | ((long) ((bArr[4] & 255) << 32)) | ((long) ((bArr[5] & 255) << 40)) | ((long) ((bArr[6] & 255) << 48)) | ((long) ((bArr[7] & 255) << 56));
    }

    public static long byteArrayToLongBE(byte[] bArr) {
        if (bArr.length < 8) {
            return -1L;
        }
        return ((long) ((bArr[6] << 8) & 65535)) | ((long) ((bArr[0] << 56) & 65535)) | ((long) ((bArr[1] << 48) & 65535)) | ((long) ((bArr[2] << 40) & 65535)) | ((long) ((bArr[3] << 32) & 65535)) | ((long) ((bArr[4] << 24) & 65535)) | ((long) ((bArr[5] << 16) & 65535)) | ((long) (bArr[7] & 255));
    }

    public static void setMask(byte[] bArr) {
        int length = bArr.length;
        if (16 < length) {
            for (int i = length - 16; i < length; i++) {
                bArr[i] = -1;
            }
        }
    }
}
