package com.mxchip.scanner.util;

import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.mxchip.scanner.ScannerLogger;
import com.taobao.accs.common.Constants;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ScanMxDeviceUtil.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ5\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0007J-\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J%\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0007¨\u0006\u0017"}, m86443d2 = {"Lcom/mxchip/scanner/util/ScanMxDeviceUtil;", "", "", "scanRecordBytes", "", "", "parseScanRecordToDataMap", "([B)Ljava/util/Map;", "", "getADTypeIndexByScanRecordBytes", "([B)I", "manufactureData", "manufactureDataEndIndex", "parseFogPKDN", "([B[BI)Ljava/util/Map;", "fogStandard", "scanResponseData", "fogCustomDN", "([B[B)Ljava/util/Map;", "fogCustomPKDN", "fogDNMac", "<init>", "()V", "lib-scanner_release"}, m86444k = 1, m86445mv = {1, 8, 0})
public final class ScanMxDeviceUtil {

    @NotNull
    public static final ScanMxDeviceUtil INSTANCE = new ScanMxDeviceUtil();

    @Nullable
    public final Map<String, Object> parseScanRecordToDataMap(@NotNull byte[] scanRecordBytes) {
        Intrinsics.checkNotNullParameter(scanRecordBytes, "scanRecordBytes");
        int aDTypeIndexByScanRecordBytes = getADTypeIndexByScanRecordBytes(scanRecordBytes);
        if (aDTypeIndexByScanRecordBytes == -1) {
            return null;
        }
        int i = aDTypeIndexByScanRecordBytes - 1;
        int iUnsignedByteToInt = ByteUtil.INSTANCE.unsignedByteToInt(scanRecordBytes[i]) + i + 1;
        return parseFogPKDN(scanRecordBytes, ArraysKt___ArraysJvmKt.copyOfRange(scanRecordBytes, i, iUnsignedByteToInt), iUnsignedByteToInt);
    }

    public final int getADTypeIndexByScanRecordBytes(byte[] scanRecordBytes) {
        int i = 0;
        while (i + 4 < scanRecordBytes.length) {
            try {
                ByteUtil byteUtil = ByteUtil.INSTANCE;
                int iUnsignedByteToInt = byteUtil.unsignedByteToInt(scanRecordBytes[i]);
                int i2 = i + 1;
                int iUnsignedBytesToInt = byteUtil.unsignedBytesToInt(scanRecordBytes[i2], scanRecordBytes[i + 2]);
                if (iUnsignedByteToInt == 255 && iUnsignedBytesToInt == 2338) {
                    return i;
                }
                i = i2;
            } catch (Exception unused) {
                return -1;
            }
        }
        return -1;
    }

    public final Map<String, Object> parseFogPKDN(byte[] scanRecordBytes, byte[] manufactureData, int manufactureDataEndIndex) {
        ByteUtil byteUtil = ByteUtil.INSTANCE;
        int iUnsignedByteToInt = byteUtil.unsignedByteToInt(manufactureData[4]);
        ScannerLogger scannerLogger = ScannerLogger.INSTANCE;
        scannerLogger.info$lib_scanner_release("ScanMxDeviceUtil parseFogPKDN flag: " + iUnsignedByteToInt);
        if (iUnsignedByteToInt == 0) {
            return fogStandard(manufactureData);
        }
        if (iUnsignedByteToInt == 1) {
            if (scanRecordBytes.length > manufactureDataEndIndex) {
                return fogCustomDN(manufactureData, ArraysKt___ArraysJvmKt.copyOfRange(scanRecordBytes, manufactureDataEndIndex, byteUtil.unsignedByteToInt(scanRecordBytes[manufactureDataEndIndex]) + manufactureDataEndIndex + 1));
            }
            scannerLogger.warn$lib_scanner_release("ScanMxDeviceUtil fogCustomDN, not found scanResponseData");
            return null;
        }
        if (iUnsignedByteToInt == 2) {
            if (scanRecordBytes.length > manufactureDataEndIndex) {
                return fogCustomPKDN(manufactureData, ArraysKt___ArraysJvmKt.copyOfRange(scanRecordBytes, manufactureDataEndIndex, byteUtil.unsignedByteToInt(scanRecordBytes[manufactureDataEndIndex]) + manufactureDataEndIndex + 1));
            }
            scannerLogger.warn$lib_scanner_release("ScanMxDeviceUtil fogCustomPKDN, not found scanResponseData");
            return null;
        }
        if (iUnsignedByteToInt == 3) {
            return fogDNMac(manufactureData);
        }
        scannerLogger.warn$lib_scanner_release("ScanMxDeviceUtil flag is " + iUnsignedByteToInt + ", not support yet");
        return null;
    }

    public final Map<String, Object> fogStandard(byte[] manufactureData) {
        if (manufactureData.length < 16) {
            ScannerLogger.INSTANCE.error$lib_scanner_release("fogStandard: manufactureData size < 16");
            return null;
        }
        byte[] bArrCopyOfRange = ArraysKt___ArraysJvmKt.copyOfRange(manufactureData, 8, 12);
        byte[] bArrCopyOfRange2 = ArraysKt___ArraysJvmKt.copyOfRange(manufactureData, 12, 16);
        ByteUtil byteUtil = ByteUtil.INSTANCE;
        Pair pairM86450to = TuplesKt.m86450to(Constants.KEY_CONTROL, Integer.valueOf(byteUtil.unsignedByteToInt(manufactureData[5])));
        String strBytesToHex = byteUtil.bytesToHex(bArrCopyOfRange);
        Locale locale = Locale.ROOT;
        String lowerCase = strBytesToHex.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        Pair pairM86450to2 = TuplesKt.m86450to(PushConstants.URI_PACKAGE_NAME, lowerCase);
        String lowerCase2 = byteUtil.bytesToHex(bArrCopyOfRange2).toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return MapsKt__MapsKt.mapOf(pairM86450to, pairM86450to2, TuplesKt.m86450to("dn", lowerCase2));
    }

    public final Map<String, Object> fogCustomDN(byte[] manufactureData, byte[] scanResponseData) {
        if (manufactureData.length < 12) {
            ScannerLogger.INSTANCE.error$lib_scanner_release("fogCustomDN: manufactureData size < 12");
            return null;
        }
        byte[] bArrCopyOfRange = ArraysKt___ArraysJvmKt.copyOfRange(manufactureData, 8, 12);
        if (scanResponseData.length > 2) {
            byte[] bArrCopyOfRange2 = ArraysKt___ArraysJvmKt.copyOfRange(scanResponseData, 2, scanResponseData.length);
            ByteUtil byteUtil = ByteUtil.INSTANCE;
            Pair pairM86450to = TuplesKt.m86450to(Constants.KEY_CONTROL, Integer.valueOf(byteUtil.unsignedByteToInt(manufactureData[5])));
            String lowerCase = byteUtil.bytesToHex(bArrCopyOfRange).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            return MapsKt__MapsKt.mapOf(pairM86450to, TuplesKt.m86450to(PushConstants.URI_PACKAGE_NAME, lowerCase), TuplesKt.m86450to("dn", new String(bArrCopyOfRange2, Charsets.UTF_8)));
        }
        ScannerLogger.INSTANCE.error$lib_scanner_release("fogCustomDN: scanResponseData size < 3");
        return null;
    }

    public final Map<String, Object> fogCustomPKDN(byte[] manufactureData, byte[] scanResponseData) {
        if (manufactureData.length > 8) {
            byte[] bArrCopyOfRange = ArraysKt___ArraysJvmKt.copyOfRange(manufactureData, 8, manufactureData.length);
            if (scanResponseData.length > 2) {
                byte[] bArrCopyOfRange2 = ArraysKt___ArraysJvmKt.copyOfRange(scanResponseData, 2, scanResponseData.length);
                Pair pairM86450to = TuplesKt.m86450to(Constants.KEY_CONTROL, Integer.valueOf(ByteUtil.INSTANCE.unsignedByteToInt(manufactureData[5])));
                Charset charset = Charsets.UTF_8;
                return MapsKt__MapsKt.mapOf(pairM86450to, TuplesKt.m86450to(PushConstants.URI_PACKAGE_NAME, new String(bArrCopyOfRange, charset)), TuplesKt.m86450to("dn", new String(bArrCopyOfRange2, charset)));
            }
            ScannerLogger.INSTANCE.error$lib_scanner_release("fogCustomPKDN: scanResponseData size < 3");
            return null;
        }
        ScannerLogger.INSTANCE.error$lib_scanner_release("fogCustomPKDN: manufactureData size < 9");
        return null;
    }

    public final Map<String, Object> fogDNMac(byte[] manufactureData) {
        if (manufactureData.length < 18) {
            ScannerLogger.INSTANCE.error$lib_scanner_release("fogDNMac: manufactureData size < 18");
            return null;
        }
        byte[] bArrCopyOfRange = ArraysKt___ArraysJvmKt.copyOfRange(manufactureData, 8, 12);
        byte[] bArrReversedArray = ArraysKt___ArraysKt.reversedArray(ArraysKt___ArraysJvmKt.copyOfRange(manufactureData, 12, 18));
        ByteUtil byteUtil = ByteUtil.INSTANCE;
        Pair pairM86450to = TuplesKt.m86450to(Constants.KEY_CONTROL, Integer.valueOf(byteUtil.unsignedByteToInt(manufactureData[5])));
        String strBytesToHex = byteUtil.bytesToHex(bArrCopyOfRange);
        Locale locale = Locale.ROOT;
        String lowerCase = strBytesToHex.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        Pair pairM86450to2 = TuplesKt.m86450to(PushConstants.URI_PACKAGE_NAME, lowerCase);
        String lowerCase2 = byteUtil.bytesToHex(bArrReversedArray).toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return MapsKt__MapsKt.mapOf(pairM86450to, pairM86450to2, TuplesKt.m86450to("dn", lowerCase2));
    }
}
