package com.mxchip.nordicscanner;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mxchip.nordicscanner.ScanSettings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BluetoothLeScannerCompat {
    public static BluetoothLeScannerCompat instance;

    public abstract void startScanInternal(@NonNull List<ScanFilter> list, @NonNull ScanSettings scanSettings, @NonNull ScanCallback scanCallback, @NonNull Handler handler);

    public abstract void stopScanInternal(@NonNull ScanCallback scanCallback);

    @NonNull
    public static synchronized BluetoothLeScannerCompat getScanner() {
        BluetoothLeScannerCompat bluetoothLeScannerCompat = instance;
        if (bluetoothLeScannerCompat != null) {
            return bluetoothLeScannerCompat;
        }
        BluetoothLeScannerImplOreo bluetoothLeScannerImplOreo = new BluetoothLeScannerImplOreo();
        instance = bluetoothLeScannerImplOreo;
        return bluetoothLeScannerImplOreo;
    }

    public final void startScan(@Nullable List<ScanFilter> list, @Nullable ScanSettings scanSettings, @NonNull ScanCallback scanCallback) {
        if (scanCallback == null) {
            throw new IllegalArgumentException("callback is null");
        }
        Handler handler = new Handler(Looper.getMainLooper());
        if (list == null) {
            list = Collections.emptyList();
        }
        if (scanSettings == null) {
            scanSettings = new ScanSettings.Builder().build();
        }
        startScanInternal(list, scanSettings, scanCallback, handler);
    }

    public final void stopScan(@NonNull ScanCallback scanCallback) {
        if (scanCallback == null) {
            throw new IllegalArgumentException("callback is null");
        }
        stopScanInternal(scanCallback);
    }

    public static class ScanCallbackWrapper {
        public final boolean emulateBatching;
        public final boolean emulateFiltering;
        public final boolean emulateFoundOrLostCallbackType;

        @NonNull
        public final List<ScanFilter> filters;

        @NonNull
        public final Handler handler;

        @NonNull
        public final ScanCallback scanCallback;

        @NonNull
        public final ScanSettings scanSettings;

        @NonNull
        public final Object LOCK = new Object();

        @NonNull
        public final List<ScanResult> scanResults = new ArrayList();

        @NonNull
        public final Set<String> devicesInBatch = new HashSet();

        @NonNull
        public final Map<String, ScanResult> devicesInRange = new HashMap();

        @NonNull
        public final Runnable matchLostNotifierTask = new RunnableC169361();
        public boolean scanningStopped = false;

        /* JADX INFO: renamed from: com.mxchip.nordicscanner.BluetoothLeScannerCompat$ScanCallbackWrapper$1 */
        public class RunnableC169361 implements Runnable {
            public RunnableC169361() {
            }

            @Override // java.lang.Runnable
            public void run() {
                long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                synchronized (ScanCallbackWrapper.this.LOCK) {
                    try {
                        Iterator it = ScanCallbackWrapper.this.devicesInRange.values().iterator();
                        while (it.hasNext()) {
                            final ScanResult scanResult = (ScanResult) it.next();
                            if (scanResult.getTimestampNanos() < jElapsedRealtimeNanos - ScanCallbackWrapper.this.scanSettings.getMatchLostDeviceTimeout()) {
                                it.remove();
                                ScanCallbackWrapper.this.handler.post(new Runnable() { // from class: com.mxchip.nordicscanner.BluetoothLeScannerCompat$ScanCallbackWrapper$1$$ExternalSyntheticLambda0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f$0.lambda$run$0(scanResult);
                                    }
                                });
                            }
                        }
                        if (!ScanCallbackWrapper.this.devicesInRange.isEmpty()) {
                            ScanCallbackWrapper scanCallbackWrapper = ScanCallbackWrapper.this;
                            scanCallbackWrapper.handler.postDelayed(this, scanCallbackWrapper.scanSettings.getMatchLostTaskInterval());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            public final /* synthetic */ void lambda$run$0(ScanResult scanResult) {
                ScanCallbackWrapper.this.scanCallback.onScanResult(4, scanResult);
            }
        }

        public ScanCallbackWrapper(boolean z, boolean z2, @NonNull List<ScanFilter> list, @NonNull ScanSettings scanSettings, @NonNull ScanCallback scanCallback, @NonNull final Handler handler) {
            this.filters = Collections.unmodifiableList(list);
            this.scanSettings = scanSettings;
            this.scanCallback = scanCallback;
            this.handler = handler;
            boolean z3 = false;
            this.emulateFoundOrLostCallbackType = (scanSettings.getCallbackType() == 1 || scanSettings.getUseHardwareCallbackTypesIfSupported()) ? false : true;
            this.emulateFiltering = (list.isEmpty() || (z2 && scanSettings.getUseHardwareFilteringIfSupported())) ? false : true;
            long reportDelayMillis = scanSettings.getReportDelayMillis();
            if (reportDelayMillis > 0 && (!z || !scanSettings.getUseHardwareBatchingIfSupported())) {
                z3 = true;
            }
            this.emulateBatching = z3;
            if (z3) {
                handler.postDelayed(new Runnable() { // from class: com.mxchip.nordicscanner.BluetoothLeScannerCompat.ScanCallbackWrapper.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (ScanCallbackWrapper.this.scanningStopped) {
                            return;
                        }
                        ScanCallbackWrapper.this.flushPendingScanResults();
                        handler.postDelayed(this, ScanCallbackWrapper.this.scanSettings.getReportDelayMillis());
                    }
                }, reportDelayMillis);
            }
        }

        public void close() {
            this.scanningStopped = true;
            this.handler.removeCallbacksAndMessages(null);
            synchronized (this.LOCK) {
                this.devicesInRange.clear();
                this.devicesInBatch.clear();
                this.scanResults.clear();
            }
        }

        public void flushPendingScanResults() {
            if (!this.emulateBatching || this.scanningStopped) {
                return;
            }
            synchronized (this.LOCK) {
                this.scanCallback.onBatchScanResults(new ArrayList(this.scanResults));
                this.scanResults.clear();
                this.devicesInBatch.clear();
            }
        }

        public void handleScanResult(int i, @NonNull ScanResult scanResult) {
            boolean zIsEmpty;
            ScanResult scanResultPut;
            if (this.scanningStopped) {
                return;
            }
            if (this.filters.isEmpty() || matches(scanResult)) {
                String address = scanResult.getDevice().getAddress();
                if (this.emulateFoundOrLostCallbackType) {
                    synchronized (this.devicesInRange) {
                        zIsEmpty = this.devicesInRange.isEmpty();
                        scanResultPut = this.devicesInRange.put(address, scanResult);
                    }
                    if (scanResultPut == null && (this.scanSettings.getCallbackType() & 2) > 0) {
                        this.scanCallback.onScanResult(2, scanResult);
                    }
                    if (!zIsEmpty || (this.scanSettings.getCallbackType() & 4) <= 0) {
                        return;
                    }
                    this.handler.removeCallbacks(this.matchLostNotifierTask);
                    this.handler.postDelayed(this.matchLostNotifierTask, this.scanSettings.getMatchLostTaskInterval());
                    return;
                }
                if (this.emulateBatching) {
                    synchronized (this.LOCK) {
                        try {
                            if (!this.devicesInBatch.contains(address)) {
                                this.scanResults.add(scanResult);
                                this.devicesInBatch.add(address);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                }
                this.scanCallback.onScanResult(i, scanResult);
            }
        }

        public void handleScanResults(@NonNull List<ScanResult> list) {
            if (this.scanningStopped) {
                return;
            }
            if (this.emulateFiltering) {
                ArrayList arrayList = new ArrayList();
                for (ScanResult scanResult : list) {
                    if (matches(scanResult)) {
                        arrayList.add(scanResult);
                    }
                }
                list = arrayList;
            }
            this.scanCallback.onBatchScanResults(list);
        }

        public void handleScanError(int i) {
            this.scanCallback.onScanFailed(i);
        }

        public final boolean matches(@NonNull ScanResult scanResult) {
            Iterator<ScanFilter> it = this.filters.iterator();
            while (it.hasNext()) {
                if (it.next().matches(scanResult)) {
                    return true;
                }
            }
            return false;
        }
    }
}
