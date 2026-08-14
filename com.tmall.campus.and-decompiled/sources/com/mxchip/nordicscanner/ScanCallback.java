package com.mxchip.nordicscanner;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ScanCallback {
    public void onBatchScanResults(@NonNull List<ScanResult> list) {
    }

    public void onScanFailed(int i) {
    }

    public void onScanResult(int i, @NonNull ScanResult scanResult) {
    }
}
