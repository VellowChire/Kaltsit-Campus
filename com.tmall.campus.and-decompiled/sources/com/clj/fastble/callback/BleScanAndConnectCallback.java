package com.clj.fastble.callback;

import com.clj.fastble.data.BleDevice;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BleScanAndConnectCallback extends BleGattCallback implements BleScanPresenterImp {
    public abstract void onScanFinished(BleDevice bleDevice);
}
