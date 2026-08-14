package com.mxchip.nordicscanner;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class UserScanCallbackWrapper extends ScanCallback {
    public final WeakReference<ScanCallback> weakScanCallback;

    public UserScanCallbackWrapper(@NonNull ScanCallback scanCallback) {
        this.weakScanCallback = new WeakReference<>(scanCallback);
    }

    public boolean isDead() {
        return this.weakScanCallback.get() == null;
    }

    @Nullable
    public ScanCallback get() {
        return this.weakScanCallback.get();
    }

    @Override // com.mxchip.nordicscanner.ScanCallback
    public void onScanResult(int i, @NonNull ScanResult scanResult) {
        ScanCallback scanCallback = this.weakScanCallback.get();
        if (scanCallback != null) {
            scanCallback.onScanResult(i, scanResult);
        }
    }

    @Override // com.mxchip.nordicscanner.ScanCallback
    public void onBatchScanResults(@NonNull List<ScanResult> list) {
        ScanCallback scanCallback = this.weakScanCallback.get();
        if (scanCallback != null) {
            scanCallback.onBatchScanResults(list);
        }
    }

    @Override // com.mxchip.nordicscanner.ScanCallback
    public void onScanFailed(int i) {
        ScanCallback scanCallback = this.weakScanCallback.get();
        if (scanCallback != null) {
            scanCallback.onScanFailed(i);
        }
    }
}
