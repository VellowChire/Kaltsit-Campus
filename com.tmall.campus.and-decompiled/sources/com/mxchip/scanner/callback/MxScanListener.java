package com.mxchip.scanner.callback;

import com.mxchip.scanner.bean.MxBluetoothDevice;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MxScanListener.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m86443d2 = {"Lcom/mxchip/scanner/callback/MxScanListener;", "", "onScanResultReceived", "", "mxBluetoothDevice", "Lcom/mxchip/scanner/bean/MxBluetoothDevice;", "lib-scanner_release"}, m86444k = 1, m86445mv = {1, 8, 0}, m86447xi = 48)
public interface MxScanListener {
    void onScanResultReceived(@NotNull MxBluetoothDevice mxBluetoothDevice);
}
