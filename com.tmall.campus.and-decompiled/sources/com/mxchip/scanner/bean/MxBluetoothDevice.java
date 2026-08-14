package com.mxchip.scanner.bean;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import com.mxchip.nordicscanner.ScanRecord;
import com.mxchip.nordicscanner.ScanResult;
import com.mxchip.scanner.callback.MxScanType;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MxBluetoothDevice.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\n \b*\u0004\u0018\u00010\u00020\u0002H\u0007¢\u0006\u0004\b\t\u0010\u0004R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0004R%\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m86443d2 = {"Lcom/mxchip/scanner/bean/MxBluetoothDevice;", "", "", "getAddress", "()Ljava/lang/String;", "Landroid/bluetooth/BluetoothDevice;", "getDevice", "()Landroid/bluetooth/BluetoothDevice;", "kotlin.jvm.PlatformType", "getName", "Lcom/mxchip/scanner/callback/MxScanType;", "mxScanType", "Lcom/mxchip/scanner/callback/MxScanType;", "getMxScanType", "()Lcom/mxchip/scanner/callback/MxScanType;", "Lcom/mxchip/nordicscanner/ScanResult;", "scanResult", "Lcom/mxchip/nordicscanner/ScanResult;", "getScanResult", "()Lcom/mxchip/nordicscanner/ScanResult;", AlipayConstant.SSO_ALIPAY_UUID_KEY, "Ljava/lang/String;", "getUuid", "", "resultDataMap", "Ljava/util/Map;", "getResultDataMap", "()Ljava/util/Map;", "<init>", "(Lcom/mxchip/scanner/callback/MxScanType;Lcom/mxchip/nordicscanner/ScanResult;Ljava/lang/String;Ljava/util/Map;)V", "lib-scanner_release"}, m86444k = 1, m86445mv = {1, 8, 0})
public final class MxBluetoothDevice {

    @NotNull
    public final MxScanType mxScanType;

    @Nullable
    public final Map<String, Object> resultDataMap;

    @NotNull
    public final ScanResult scanResult;

    @Nullable
    public final String uuid;

    public MxBluetoothDevice(@NotNull MxScanType mxScanType, @NotNull ScanResult scanResult, @Nullable String str, @Nullable Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(mxScanType, "mxScanType");
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        this.mxScanType = mxScanType;
        this.scanResult = scanResult;
        this.uuid = str;
        this.resultDataMap = map;
    }

    public /* synthetic */ MxBluetoothDevice(MxScanType mxScanType, ScanResult scanResult, String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mxScanType, scanResult, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : map);
    }

    @Nullable
    public final String getUuid() {
        return this.uuid;
    }

    @NotNull
    public final String getAddress() {
        String address = this.scanResult.getDevice().getAddress();
        return address == null ? "" : address;
    }

    @NotNull
    public final BluetoothDevice getDevice() {
        BluetoothDevice device = this.scanResult.getDevice();
        Intrinsics.checkNotNullExpressionValue(device, "scanResult.device");
        return device;
    }

    @SuppressLint({"MissingPermission"})
    public final String getName() {
        String deviceName;
        ScanRecord scanRecord = this.scanResult.getScanRecord();
        return (scanRecord == null || (deviceName = scanRecord.getDeviceName()) == null) ? this.scanResult.getDevice().getName() : deviceName;
    }
}
