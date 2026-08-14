package com.mxchip.nordicscanner;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import com.mxchip.nordicscanner.BluetoothLeScannerCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class BluetoothLeScannerImplMarshmallow extends BluetoothLeScannerCompat {

    @NonNull
    public final ScanCallbackWrapperSet<ScanCallbackWrapperLollipop> wrappers = new ScanCallbackWrapperSet<>();

    @NonNull
    public android.bluetooth.le.ScanSettings toNativeScanSettings(@NonNull BluetoothAdapter bluetoothAdapter, @NonNull ScanSettings scanSettings, boolean z) {
        ScanSettings.Builder builder = new ScanSettings.Builder();
        if (z || (bluetoothAdapter.isOffloadedScanBatchingSupported() && scanSettings.getUseHardwareBatchingIfSupported())) {
            builder.setReportDelay(scanSettings.getReportDelayMillis());
        }
        if (z || scanSettings.getUseHardwareCallbackTypesIfSupported()) {
            builder.setCallbackType(scanSettings.getCallbackType()).setMatchMode(scanSettings.getMatchMode()).setNumOfMatches(scanSettings.getNumOfMatches());
        }
        builder.setScanMode(scanSettings.getScanMode());
        return builder.build();
    }

    @Override // com.mxchip.nordicscanner.BluetoothLeScannerCompat
    @SuppressLint({"MissingPermission"})
    public void startScanInternal(@NonNull List<ScanFilter> list, @NonNull ScanSettings scanSettings, @NonNull ScanCallback scanCallback, @NonNull Handler handler) {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        BluetoothLeScanner bluetoothLeScanner = defaultAdapter.getBluetoothLeScanner();
        if (bluetoothLeScanner == null) {
            Log.e("BluetoothLeScanner", "BT le scanner not available");
            return;
        }
        boolean zIsOffloadedScanBatchingSupported = defaultAdapter.isOffloadedScanBatchingSupported();
        boolean zIsOffloadedFilteringSupported = defaultAdapter.isOffloadedFilteringSupported();
        synchronized (this.wrappers) {
            try {
                if (this.wrappers.contains(scanCallback)) {
                    Log.e("BluetoothLeScanner", "scanner already started with given callback");
                    return;
                }
                ScanCallbackWrapperLollipop scanCallbackWrapperLollipop = new ScanCallbackWrapperLollipop(zIsOffloadedScanBatchingSupported, zIsOffloadedFilteringSupported, list, scanSettings, new UserScanCallbackWrapper(scanCallback), handler);
                this.wrappers.add(scanCallbackWrapperLollipop);
                bluetoothLeScanner.startScan((!list.isEmpty() && zIsOffloadedFilteringSupported && scanSettings.getUseHardwareFilteringIfSupported()) ? toNativeScanFilters(list) : null, toNativeScanSettings(defaultAdapter, scanSettings, false), scanCallbackWrapperLollipop.nativeCallback);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.mxchip.nordicscanner.BluetoothLeScannerCompat
    @SuppressLint({"MissingPermission"})
    public void stopScanInternal(@NonNull ScanCallback scanCallback) {
        ScanCallbackWrapperLollipop scanCallbackWrapperLollipop;
        BluetoothLeScanner bluetoothLeScanner;
        synchronized (this.wrappers) {
            scanCallbackWrapperLollipop = (ScanCallbackWrapperLollipop) this.wrappers.remove(scanCallback);
        }
        if (scanCallbackWrapperLollipop == null) {
            return;
        }
        scanCallbackWrapperLollipop.close();
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter == null || (bluetoothLeScanner = defaultAdapter.getBluetoothLeScanner()) == null) {
            return;
        }
        bluetoothLeScanner.stopScan(scanCallbackWrapperLollipop.nativeCallback);
    }

    @NonNull
    public ArrayList<android.bluetooth.le.ScanFilter> toNativeScanFilters(@NonNull List<ScanFilter> list) {
        ArrayList<android.bluetooth.le.ScanFilter> arrayList = new ArrayList<>();
        Iterator<ScanFilter> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(toNativeScanFilter(it.next()));
        }
        return arrayList;
    }

    @NonNull
    public android.bluetooth.le.ScanFilter toNativeScanFilter(@NonNull ScanFilter scanFilter) {
        ScanFilter.Builder builder = new ScanFilter.Builder();
        builder.setServiceUuid(scanFilter.getServiceUuid(), scanFilter.getServiceUuidMask()).setManufacturerData(scanFilter.getManufacturerId(), scanFilter.getManufacturerData(), scanFilter.getManufacturerDataMask());
        if (scanFilter.getDeviceAddress() != null) {
            builder.setDeviceAddress(scanFilter.getDeviceAddress());
        }
        if (scanFilter.getDeviceName() != null) {
            builder.setDeviceName(scanFilter.getDeviceName());
        }
        if (scanFilter.getServiceDataUuid() != null) {
            builder.setServiceData(scanFilter.getServiceDataUuid(), scanFilter.getServiceData(), scanFilter.getServiceDataMask());
        }
        return builder.build();
    }

    @NonNull
    public ScanResult fromNativeScanResult(@NonNull android.bluetooth.le.ScanResult scanResult) {
        return new ScanResult(scanResult.getDevice(), 17, 1, 0, 255, ScanResult.TX_POWER_NOT_PRESENT, scanResult.getRssi(), 0, ScanRecord.parseFromBytes(scanResult.getScanRecord() != null ? scanResult.getScanRecord().getBytes() : null), scanResult.getTimestampNanos());
    }

    @NonNull
    public ArrayList<ScanResult> fromNativeScanResults(@NonNull List<android.bluetooth.le.ScanResult> list) {
        ArrayList<ScanResult> arrayList = new ArrayList<>();
        Iterator<android.bluetooth.le.ScanResult> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(fromNativeScanResult(it.next()));
        }
        return arrayList;
    }

    public static class ScanCallbackWrapperLollipop extends BluetoothLeScannerCompat.ScanCallbackWrapper {

        @NonNull
        public final android.bluetooth.le.ScanCallback nativeCallback;

        public ScanCallbackWrapperLollipop(boolean z, boolean z2, @NonNull List<ScanFilter> list, @NonNull ScanSettings scanSettings, @NonNull ScanCallback scanCallback, @NonNull Handler handler) {
            super(z, z2, list, scanSettings, scanCallback, handler);
            this.nativeCallback = new C169391();
        }

        /* JADX INFO: renamed from: com.mxchip.nordicscanner.BluetoothLeScannerImplMarshmallow$ScanCallbackWrapperLollipop$1 */
        public class C169391 extends android.bluetooth.le.ScanCallback {
            public long lastBatchTimestamp;

            public C169391() {
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onScanResult(final int i, final android.bluetooth.le.ScanResult scanResult) {
                ScanCallbackWrapperLollipop.this.handler.post(new Runnable() { // from class: com.mxchip.nordicscanner.BluetoothLeScannerImplMarshmallow$ScanCallbackWrapperLollipop$1$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$onScanResult$0(scanResult, i);
                    }
                });
            }

            public final /* synthetic */ void lambda$onScanResult$0(android.bluetooth.le.ScanResult scanResult, int i) {
                ScanCallbackWrapperLollipop.this.handleScanResult(i, ((BluetoothLeScannerImplMarshmallow) BluetoothLeScannerCompat.getScanner()).fromNativeScanResult(scanResult));
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onBatchScanResults(final List<android.bluetooth.le.ScanResult> list) {
                ScanCallbackWrapperLollipop.this.handler.post(new Runnable() { // from class: com.mxchip.nordicscanner.BluetoothLeScannerImplMarshmallow$ScanCallbackWrapperLollipop$1$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$onBatchScanResults$1(list);
                    }
                });
            }

            public final /* synthetic */ void lambda$onBatchScanResults$1(List list) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (this.lastBatchTimestamp > (jElapsedRealtime - ScanCallbackWrapperLollipop.this.scanSettings.getReportDelayMillis()) + 5) {
                    return;
                }
                this.lastBatchTimestamp = jElapsedRealtime;
                ScanCallbackWrapperLollipop.this.handleScanResults(((BluetoothLeScannerImplMarshmallow) BluetoothLeScannerCompat.getScanner()).fromNativeScanResults(list));
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onScanFailed(final int i) {
                ScanCallbackWrapperLollipop.this.handler.post(new Runnable() { // from class: com.mxchip.nordicscanner.BluetoothLeScannerImplMarshmallow$ScanCallbackWrapperLollipop$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$onScanFailed$2(i);
                    }
                });
            }

            public final /* synthetic */ void lambda$onScanFailed$2(int i) {
                if (ScanCallbackWrapperLollipop.this.scanSettings.getUseHardwareCallbackTypesIfSupported() && ScanCallbackWrapperLollipop.this.scanSettings.getCallbackType() != 1) {
                    ScanCallbackWrapperLollipop.this.scanSettings.disableUseHardwareCallbackTypes();
                    BluetoothLeScannerCompat scanner = BluetoothLeScannerCompat.getScanner();
                    try {
                        scanner.stopScan(ScanCallbackWrapperLollipop.this.scanCallback);
                    } catch (Exception unused) {
                    }
                    try {
                        ScanCallbackWrapperLollipop scanCallbackWrapperLollipop = ScanCallbackWrapperLollipop.this;
                        scanner.startScanInternal(scanCallbackWrapperLollipop.filters, scanCallbackWrapperLollipop.scanSettings, scanCallbackWrapperLollipop.scanCallback, scanCallbackWrapperLollipop.handler);
                        return;
                    } catch (Exception unused2) {
                        return;
                    }
                }
                ScanCallbackWrapperLollipop.this.handleScanError(i);
            }
        }
    }
}
