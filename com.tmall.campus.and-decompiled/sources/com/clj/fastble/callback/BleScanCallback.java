package com.clj.fastble.callback;

import com.clj.fastble.data.BleDevice;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BleScanCallback implements BleScanPresenterImp {
    public abstract void onScanFinished(List<BleDevice> list);
}
