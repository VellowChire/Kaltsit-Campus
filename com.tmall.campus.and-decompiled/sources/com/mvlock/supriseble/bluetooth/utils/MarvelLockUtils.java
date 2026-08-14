package com.mvlock.supriseble.bluetooth.utils;

import android.bluetooth.BluetoothGatt;
import com.clj.fastble.BleManager;
import com.clj.fastble.callback.BleGattCallback;
import com.clj.fastble.callback.BleWriteCallback;
import com.clj.fastble.data.BleDevice;
import com.clj.fastble.data.BleScanState;
import com.clj.fastble.exception.BleException;
import com.mvlock.supriseble.bluetooth.interfaces.MvLockCallBack$ConnectCallBack;
import com.mvlock.supriseble.bluetooth.interfaces.MvLockCallBack$HandlerCallBack;
import com.mvlock.supriseble.bluetooth.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MarvelLockUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001a\u0010\bJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m86443d2 = {"Lcom/mvlock/supriseble/bluetooth/utils/MarvelLockUtils;", "", "Lcom/clj/fastble/data/BleDevice;", "ble", "", "disConnectBle", "(Lcom/clj/fastble/data/BleDevice;)V", "cancelScanBle", "()V", "", "macString", "Lcom/mvlock/supriseble/bluetooth/interfaces/MvLockCallBack$ConnectCallBack;", "connectBleCallBack", "connectBle", "(Ljava/lang/String;Lcom/mvlock/supriseble/bluetooth/interfaces/MvLockCallBack$ConnectCallBack;)V", "dataStr", "Lcom/mvlock/supriseble/bluetooth/interfaces/MvLockCallBack$HandlerCallBack;", "openBleCallBack", "openLock", "(Lcom/clj/fastble/data/BleDevice;Ljava/lang/String;Lcom/mvlock/supriseble/bluetooth/interfaces/MvLockCallBack$HandlerCallBack;)V", "", "ifSupportBle", "Z", "", "ble_do_type", "I", "<init>", "open_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class MarvelLockUtils {
    public boolean ifSupportBle = true;
    public int ble_do_type = 1;

    public final void disConnectBle(@NotNull BleDevice ble) {
        Intrinsics.checkNotNullParameter(ble, "ble");
        BleManager.getInstance().disconnect(ble);
    }

    public final void cancelScanBle() {
        if (BleManager.getInstance().getScanSate() == BleScanState.STATE_SCANNING) {
            BleManager.getInstance().cancelScan();
        }
    }

    public final void connectBle(@NotNull String macString, @NotNull final MvLockCallBack$ConnectCallBack connectBleCallBack) {
        Intrinsics.checkNotNullParameter(macString, "macString");
        Intrinsics.checkNotNullParameter(connectBleCallBack, "connectBleCallBack");
        BleManager.getInstance().connect(macString, new BleGattCallback() { // from class: com.mvlock.supriseble.bluetooth.utils.MarvelLockUtils.connectBle.1
            @Override // com.clj.fastble.callback.BleGattCallback
            public void onStartConnect() {
                connectBleCallBack.onStartConnect();
            }

            @Override // com.clj.fastble.callback.BleGattCallback
            public void onDisConnected(boolean isActiveDisConnected, @Nullable BleDevice device, @Nullable BluetoothGatt gatt, int status) {
                connectBleCallBack.onDisConnected(isActiveDisConnected, device, gatt, status);
            }

            @Override // com.clj.fastble.callback.BleGattCallback
            public void onConnectSuccess(@Nullable BleDevice bleDevice, @Nullable BluetoothGatt gatt, int status) {
                connectBleCallBack.onConnectSuccess(bleDevice, gatt, status);
            }

            @Override // com.clj.fastble.callback.BleGattCallback
            public void onConnectFail(@Nullable BleDevice bleDevice, @Nullable BleException exception) {
                connectBleCallBack.onConnectFail(bleDevice, exception);
            }
        });
    }

    public final void openLock(@NotNull BleDevice ble, @NotNull String dataStr, @NotNull final MvLockCallBack$HandlerCallBack openBleCallBack) {
        Intrinsics.checkNotNullParameter(ble, "ble");
        Intrinsics.checkNotNullParameter(dataStr, "dataStr");
        Intrinsics.checkNotNullParameter(openBleCallBack, "openBleCallBack");
        try {
            byte[] bArrHexStringToBytes = ByteToolUtils.INSTANCE.hexStringToBytes(dataStr);
            BleManager bleManager = BleManager.getInstance();
            Constants.Companion companion = Constants.INSTANCE;
            bleManager.write(ble, companion.getUUID_SERVICE(), companion.getUUID_WRITE(), bArrHexStringToBytes, new BleWriteCallback() { // from class: com.mvlock.supriseble.bluetooth.utils.MarvelLockUtils.openLock.1
                @Override // com.clj.fastble.callback.BleWriteCallback
                public void onWriteSuccess(int current, int total, @NotNull byte[] justWrite) {
                    Intrinsics.checkNotNullParameter(justWrite, "justWrite");
                    openBleCallBack.onWriteSuccess(current, total, justWrite);
                }

                @Override // com.clj.fastble.callback.BleWriteCallback
                public void onWriteFailure(@Nullable BleException exception) {
                    openBleCallBack.onWriteFailure(exception);
                }
            });
        } catch (Exception e) {
            e.getStackTrace();
        }
    }
}
