package com.mxchip.scanner.util;

import com.mxchip.scanner.MxScan;
import com.mxchip.scanner.ScannerLogger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MeshUtil.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u001b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\f\u0010\bJ\u001b\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\r\u0010\b¨\u0006\u0010"}, m86443d2 = {"Lcom/mxchip/scanner/util/MeshUtil;", "", "", "advertisementData", "", "isMeshBeacon", "([B)Z", "getMeshBeaconData", "([B)[B", "serviceData", "isAdvertisingWithNetworkIdentity", "networkIdMatches", "parseFromBytes", "getAdvertisedNetworkId", "<init>", "()V", "lib-scanner_release"}, m86444k = 1, m86445mv = {1, 8, 0})
public final class MeshUtil {

    @NotNull
    public static final MeshUtil INSTANCE = new MeshUtil();

    public final boolean isMeshBeacon(@NotNull byte[] advertisementData) {
        ByteUtil byteUtil;
        int iUnsignedByteToInt;
        Intrinsics.checkNotNullParameter(advertisementData, "advertisementData");
        int i = 0;
        while (i < advertisementData.length && (iUnsignedByteToInt = (byteUtil = ByteUtil.INSTANCE).unsignedByteToInt(advertisementData[i])) != 0) {
            if (byteUtil.unsignedByteToInt(advertisementData[i + 1]) == 43) {
                return true;
            }
            i = i + iUnsignedByteToInt + 1;
        }
        return false;
    }

    @Nullable
    public final byte[] getMeshBeaconData(@NotNull byte[] advertisementData) {
        Intrinsics.checkNotNullParameter(advertisementData, "advertisementData");
        if (isMeshBeacon(advertisementData)) {
            int i = 0;
            while (i < advertisementData.length) {
                ByteUtil byteUtil = ByteUtil.INSTANCE;
                int iUnsignedByteToInt = byteUtil.unsignedByteToInt(advertisementData[i]);
                if (byteUtil.unsignedByteToInt(advertisementData[i + 1]) == 43) {
                    int i2 = iUnsignedByteToInt - 1;
                    byte[] bArr = new byte[i2];
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(advertisementData);
                    byteBufferWrap.position(i + 2);
                    byteBufferWrap.get(bArr, 0, i2);
                    return bArr;
                }
                i = i + iUnsignedByteToInt + 1;
            }
        }
        return parseFromBytes(advertisementData);
    }

    public final byte[] parseFromBytes(byte[] advertisementData) {
        if (advertisementData == null) {
            return null;
        }
        int i = 0;
        while (i < advertisementData.length) {
            try {
                int i2 = i + 1;
                int i3 = advertisementData[i] & 255;
                if (i3 == 0) {
                    break;
                }
                int i4 = i3 - 1;
                int i5 = i + 2;
                if ((advertisementData[i2] & 255) == 22) {
                    byte[] bArr = new byte[i3 - 2];
                    bArr[0] = 0;
                    System.arraycopy(advertisementData, i + 4, bArr, 1, i3 - 4);
                    return bArr;
                }
                i = i5 + i4;
            } catch (Exception e) {
                e.printStackTrace();
                ScannerLogger.INSTANCE.error$lib_scanner_release("unable to parse scan record: " + ByteUtil.INSTANCE.bytesToHex(advertisementData));
            }
        }
        return null;
    }

    public final boolean isAdvertisingWithNetworkIdentity(@Nullable byte[] serviceData) {
        return serviceData != null && serviceData.length == 9 && serviceData[0] == 0;
    }

    public final boolean networkIdMatches(@Nullable byte[] serviceData) {
        byte[] advertisedNetworkId = getAdvertisedNetworkId(serviceData);
        byte[] useNetworkKeyId$lib_scanner_release = MxScan.INSTANCE.getUseNetworkKeyId$lib_scanner_release();
        return (advertisedNetworkId == null || useNetworkKeyId$lib_scanner_release == null || !Arrays.equals(useNetworkKeyId$lib_scanner_release, advertisedNetworkId)) ? false : true;
    }

    public final byte[] getAdvertisedNetworkId(byte[] serviceData) {
        if (serviceData == null) {
            return null;
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(8).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.put(serviceData, 1, 8);
        return byteBufferOrder.array();
    }
}
