package com.mxchip.scanner.util;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ScanMeshProvisioningUtil.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\n"}, m86443d2 = {"Lcom/mxchip/scanner/util/ScanMeshProvisioningUtil;", "", "()V", "isValidDevice", "", "scanRecordBytes", "", "parseScanRecordToDataMap", "", "", "lib-scanner_release"}, m86444k = 1, m86445mv = {1, 8, 0}, m86447xi = 48)
public final class ScanMeshProvisioningUtil {

    @NotNull
    public static final ScanMeshProvisioningUtil INSTANCE = new ScanMeshProvisioningUtil();

    public final boolean isValidDevice(@NotNull byte[] scanRecordBytes) {
        Intrinsics.checkNotNullParameter(scanRecordBytes, "scanRecordBytes");
        return ByteUtil.INSTANCE.unsignedBytesToInt(scanRecordBytes[1], scanRecordBytes[2]) == 2338;
    }

    @NotNull
    public final Map<String, Object> parseScanRecordToDataMap(@NotNull byte[] scanRecordBytes) {
        Intrinsics.checkNotNullParameter(scanRecordBytes, "scanRecordBytes");
        byte[] bArr = new byte[4];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(scanRecordBytes);
        byteBufferWrap.position(4);
        byteBufferWrap.get(bArr, 0, 4);
        ByteUtil byteUtil = ByteUtil.INSTANCE;
        ByteOrder LITTLE_ENDIAN = ByteOrder.LITTLE_ENDIAN;
        Intrinsics.checkNotNullExpressionValue(LITTLE_ENDIAN, "LITTLE_ENDIAN");
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to("productId", Integer.valueOf(byteUtil.bytesToInt(bArr, LITTLE_ENDIAN))));
    }
}
