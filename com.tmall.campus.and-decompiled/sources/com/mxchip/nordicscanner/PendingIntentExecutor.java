package com.mxchip.nordicscanner;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class PendingIntentExecutor extends ScanCallback {

    @NonNull
    public final PendingIntent callbackIntent;

    @Nullable
    public Context context;
    public long lastBatchTimestamp;
    public final long reportDelay;

    @Nullable
    public Context service;

    public PendingIntentExecutor(@NonNull PendingIntent pendingIntent, @NonNull ScanSettings scanSettings) {
        this.callbackIntent = pendingIntent;
        this.reportDelay = scanSettings.getReportDelayMillis();
    }

    public PendingIntentExecutor(@NonNull PendingIntent pendingIntent, @NonNull ScanSettings scanSettings, @NonNull Service service) {
        this.callbackIntent = pendingIntent;
        this.reportDelay = scanSettings.getReportDelayMillis();
        this.service = service;
    }

    public void setTemporaryContext(@Nullable Context context) {
        this.context = context;
    }

    @Override // com.mxchip.nordicscanner.ScanCallback
    public void onScanResult(int i, @NonNull ScanResult scanResult) {
        Context context = this.context;
        if (context == null) {
            context = this.service;
        }
        if (context == null) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.putExtra("android.bluetooth.le.extra.CALLBACK_TYPE", i);
            intent.putParcelableArrayListExtra("android.bluetooth.le.extra.LIST_SCAN_RESULT", new ArrayList<>(Collections.singletonList(scanResult)));
            this.callbackIntent.send(context, 0, intent);
        } catch (PendingIntent.CanceledException unused) {
        }
    }

    @Override // com.mxchip.nordicscanner.ScanCallback
    public void onBatchScanResults(@NonNull List<ScanResult> list) {
        Context context = this.context;
        if (context == null) {
            context = this.service;
        }
        if (context == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.lastBatchTimestamp > (jElapsedRealtime - this.reportDelay) + 5) {
            return;
        }
        this.lastBatchTimestamp = jElapsedRealtime;
        try {
            Intent intent = new Intent();
            intent.putExtra("android.bluetooth.le.extra.CALLBACK_TYPE", 1);
            intent.putParcelableArrayListExtra("android.bluetooth.le.extra.LIST_SCAN_RESULT", new ArrayList<>(list));
            intent.setExtrasClassLoader(ScanResult.class.getClassLoader());
            this.callbackIntent.send(context, 0, intent);
        } catch (PendingIntent.CanceledException unused) {
        }
    }

    @Override // com.mxchip.nordicscanner.ScanCallback
    public void onScanFailed(int i) {
        Context context = this.context;
        if (context == null) {
            context = this.service;
        }
        if (context == null) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.putExtra("android.bluetooth.le.extra.ERROR_CODE", i);
            this.callbackIntent.send(context, 0, intent);
        } catch (PendingIntent.CanceledException unused) {
        }
    }
}
