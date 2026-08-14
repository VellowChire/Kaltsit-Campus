package com.taobao.pexode.mimetype;

import androidx.core.view.MotionEventCompat;
import com.taobao.tcommon.log.FLog;
import java.io.ByteArrayInputStream;

/* JADX INFO: loaded from: classes6.dex */
public class MimeTypeCheckUtil {
    public static final byte[] PNG_HEADER = {-119, 80, 78, 71, 13, 10, 26, 10};
    public static final byte[] APNG_ACTL_BYTES = {97, 99, 84, 76};
    public static final byte[] WEBP_RIFF_BYTES = asciiBytes("RIFF");
    public static final byte[] WEBP_NAME_BYTES = asciiBytes("WEBP");
    public static final byte[] WEBP_VP8X_BYTES = asciiBytes("VP8X");
    public static final byte[] GIF_HEADER_87A = asciiBytes("GIF87a");
    public static final byte[] GIF_HEADER_89A = asciiBytes("GIF89a");
    public static final byte[] BMP_HEADER = asciiBytes("BM");
    public static final byte[] HEIF_HEADER = asciiBytes("heic");
    public static final byte[] AVIF_HEADER = asciiBytes("avif");

    public static boolean isJpegHeader(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return false;
        }
        return ((bArr[1] & 255) | ((bArr[0] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) == 65496;
    }

    public static boolean isWebPSimpleHeader(byte[] bArr) {
        return bArr.length >= 21 && matchBytePattern(bArr, 0, WEBP_RIFF_BYTES) && matchBytePattern(bArr, 8, WEBP_NAME_BYTES);
    }

    public static boolean isWebPAlphaHeader(byte[] bArr) {
        return bArr.length >= 21 && matchBytePattern(bArr, 12, WEBP_VP8X_BYTES) && (bArr[20] & 16) == 16;
    }

    public static boolean isWebPHeader(byte[] bArr) {
        return (bArr == null || !isWebPSimpleHeader(bArr) || isWebPAlphaHeader(bArr)) ? false : true;
    }

    public static boolean isWebPAHeader(byte[] bArr) {
        return bArr != null && isWebPSimpleHeader(bArr) && isWebPAlphaHeader(bArr);
    }

    public static boolean isGifHeader(byte[] bArr) {
        if (bArr == null || bArr.length < 6) {
            return false;
        }
        return matchBytePattern(bArr, 0, GIF_HEADER_87A) || matchBytePattern(bArr, 0, GIF_HEADER_89A);
    }

    public static boolean isPngHeader(byte[] bArr) {
        return bArr != null && bArr.length >= 41 && matchBytePattern(bArr, 0, PNG_HEADER) && !containActlChunk(bArr) && bArr[25] < 3;
    }

    public static boolean isPngAHeader(byte[] bArr) {
        return bArr != null && bArr.length >= 41 && matchBytePattern(bArr, 0, PNG_HEADER) && !containActlChunk(bArr) && bArr[25] >= 3;
    }

    public static boolean isBmpHeader(byte[] bArr) {
        return bArr != null && bArr.length >= 2 && matchBytePattern(bArr, 0, BMP_HEADER);
    }

    public static boolean isHeifHeader(byte[] bArr) {
        return bArr != null && bArr.length >= 4 && matchBytePattern(bArr, 20, HEIF_HEADER);
    }

    public static boolean isAvifHeader(byte[] bArr) {
        return bArr != null && bArr.length >= 4 && matchBytePattern(bArr, 8, AVIF_HEADER);
    }

    public static boolean matchBytePattern(byte[] bArr, int i, byte[] bArr2) {
        if (bArr == null || bArr2 == null || i < 0 || bArr2.length + i > bArr.length) {
            return false;
        }
        for (int i2 = 0; i2 < bArr2.length; i2++) {
            if (bArr[i2 + i] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    public static byte[] asciiBytes(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (Exception e) {
            FLog.m78599e("Pexode", "check image format asciiBytes error=%s", e);
            return null;
        }
    }

    public static boolean containActlChunk(byte[] bArr) {
        long j;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        if (byteArrayInputStream.skip(33L) != 33) {
            return false;
        }
        do {
            try {
                byte[] apngChunk = readApngChunk(byteArrayInputStream);
                if (apngChunk == null) {
                    break;
                }
                StringBuilder sb = new StringBuilder();
                for (byte b : apngChunk) {
                    sb.append(String.format("%02X", Byte.valueOf(b)));
                }
                int i = Integer.parseInt(sb.toString(), 16);
                byte[] apngChunk2 = readApngChunk(byteArrayInputStream);
                if (apngChunk2 == null) {
                    break;
                }
                String str = new String(apngChunk2);
                if ("acTL".equals(str)) {
                    return true;
                }
                if ("fcTL".equals(str) || "IDAT".equals(str) || "fdAT".equals(str)) {
                    break;
                }
                j = i + 4;
            } catch (Throwable unused) {
            }
        } while (byteArrayInputStream.skip(j) == j);
        return false;
    }

    public static byte[] readApngChunk(ByteArrayInputStream byteArrayInputStream) {
        byte[] bArr = new byte[4];
        if (byteArrayInputStream.read(bArr, 0, 4) != 4) {
            return null;
        }
        return bArr;
    }
}
